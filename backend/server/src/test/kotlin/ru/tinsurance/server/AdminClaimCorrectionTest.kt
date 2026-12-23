package ru.tinsurance.server

import io.ktor.client.call.*
import io.ktor.client.request.*
import io.ktor.http.*
import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope
import ru.tinsurance.api.*
import ru.tinsurance.api.operator.*
import ru.tinsurance.server.demo.DemoData
import kotlin.test.*

class AdminClaimCorrectionTest {
    private fun correctionTest(block: suspend ClaimFlow.(Long, AuthResponse, AuthResponse) -> Unit) = claimFlowTest {
        val id = glassDraft().id
        val operator = http.loginOperator(DemoData.OPERATOR_1)
        val admin = http.loginOperator(DemoData.ADMIN)
        sql("""
            update claims set status = 'SUBMITTED', submitted_at = now() where id = $id;
            update claims set status = 'IN_ANALYSIS' where id = $id;
            update claims set status = 'QUEUED' where id = $id;
            update claims set status = 'ASSIGNED', assigned_operator_id = ${operator.user.id} where id = $id;
            update claims set status = 'IN_REVIEW' where id = $id;
        """.trimIndent())
        try {
            block(id, operator, admin)
        } finally {
            sql("update claims set status = 'CANCELLED', closed_at = now() where id = $id and status not in ('CANCELLED', 'COMPLETED')")
        }
    }

    private suspend fun ClaimFlow.action(auth: String, id: Long, suffix: String) =
        http.post("/api/operator/claims/$id/$suffix") { bearerAuth(auth) }

    private suspend inline fun <reified T : Any> ClaimFlow.action(
        auth: String, id: Long, suffix: String, body: T, put: Boolean = false,
    ) = http.request("/api/operator/claims/$id/$suffix") {
        method = if (put) HttpMethod.Put else HttpMethod.Post
        bearerAuth(auth)
        contentType(ContentType.Application.Json)
        setBody(body)
    }

    private suspend fun ClaimFlow.reopen(auth: String, id: Long, reason: String, operatorId: Long? = null) =
        action(auth, id, "reopen", ReopenClaimRequest(reason, operatorId))

    private suspend fun ClaimFlow.complete(id: Long, operator: AuthResponse): ClaimCard {
        val saved = action(operator.accessToken, id, "review-result", ReviewResultRequest("Исходный итог", "Готово"), put = true)
        assertEquals(HttpStatusCode.OK, saved.status)
        val completed = action(operator.accessToken, id, "complete")
        assertEquals(HttpStatusCode.OK, completed.status)
        return completed.body()
    }

    @Test
    fun reopenRequiresAdminAndKeepsTheOriginalDecision() = correctionTest { id, operator, admin ->
        val completed = complete(id, operator)
        val reason = "Повторная проверка"
        assertEquals(HttpStatusCode.Unauthorized, reopen(token, id, reason).status)
        assertEquals(HttpStatusCode.Forbidden, reopen(operator.accessToken, id, reason).status)
        assertEquals(HttpStatusCode.BadRequest, reopen(admin.accessToken, id, " ").status)

        val response = reopen(admin.accessToken, id, " $reason ")
        assertEquals(HttpStatusCode.OK, response.status)
        val reopened = response.body<ClaimCard>()
        assertEquals(ClaimStatus.IN_REVIEW, reopened.status)
        assertEquals(operator.user.id, reopened.assignedOperator?.id)
        assertEquals(completed.decisions, reopened.decisions)
        assertNull(query("select closed_at from claims where id = $id"))
        assertEquals(HttpStatusCode.Conflict, action(operator.accessToken, id, "complete").status)
        val transition = reopened.history.last()
        assertEquals(ClaimStatus.COMPLETED, transition.fromStatus)
        assertEquals(ClaimStatus.IN_REVIEW, transition.toStatus)
        assertEquals(ActorType.ADMIN, transition.actorType)
        assertEquals(reason, transition.reason)
        assertEquals(reason, query(
            "select comment from audit_log where claim_id = $id and action = 'STATUS_CHANGE' and actor_id = ${admin.user.id}"
        ))
    }

    @Test
    fun reopenRequiresActiveOperatorAndOnlyOneConcurrentRequestSucceeds() = correctionTest { id, operator, admin ->
        complete(id, operator)
        val inactive = assertNotNull(query("""
            insert into users (role, full_name, email, password_hash, is_active, availability)
            select 'OPERATOR', full_name, 'correction-${id}@tstrah.test', password_hash, false, 'OFFLINE'
              from users where id = ${operator.user.id}
            returning id
        """.trimIndent())).toLong()
        sql("update claims set assigned_operator_id = $inactive where id = $id")
        val reason = "Исправление назначения"
        assertEquals(HttpStatusCode.Conflict, reopen(admin.accessToken, id, reason).status)
        assertEquals(HttpStatusCode.BadRequest, reopen(admin.accessToken, id, reason, inactive).status)
        assertEquals(HttpStatusCode.BadRequest, reopen(admin.accessToken, id, reason, admin.user.id).status)
        assertEquals(ClaimStatus.COMPLETED.name, status(id))

        val responses = coroutineScope {
            val first = async { reopen(admin.accessToken, id, reason, operator.user.id) }
            val second = async { reopen(admin.accessToken, id, reason, operator.user.id) }
            listOf(first.await(), second.await())
        }
        assertEquals(listOf(HttpStatusCode.OK, HttpStatusCode.Conflict), responses.map { it.status }.sortedBy { it.value })
        val reopened = responses.single { it.status == HttpStatusCode.OK }.body<ClaimCard>()
        assertEquals(operator.user.id, reopened.assignedOperator?.id)
        assertEquals("1", query("""
            select count(*) from audit_log where claim_id = $id and action = 'REASSIGN'
              and actor_type = 'ADMIN' and comment = '$reason'
              and old_value->>'operatorId' = '$inactive' and new_value->>'operatorId' = '${operator.user.id}'
        """.trimIndent()))
        assertEquals("1", query("""
            select count(*) from claim_status_history
             where claim_id = $id and from_status = 'COMPLETED' and to_status = 'IN_REVIEW'
        """.trimIndent()))
    }

    @Test
    fun returnToQueueClosesTheRequestAndClearsTheAssignee() = correctionTest { id, operator, admin ->
        val reason = "Материалы не нужны"
        val release = ReleaseClaimRequest(reason)
        assertEquals(HttpStatusCode.Conflict, action(admin.accessToken, id, "return-to-queue", release).status)
        val requested = action(operator.accessToken, id, "request-materials", RequestMaterialsRequest(
            "Уточните описание", listOf(RequestedMaterial(fieldName = "description", comment = "Опишите событие")),
        )).body<ClaimCard>()
        assertEquals(InfoRequestStatus.OPEN, requested.infoRequests.single().status)
        assertEquals(HttpStatusCode.Forbidden, action(operator.accessToken, id, "return-to-queue", release).status)
        val blank = action(admin.accessToken, id, "return-to-queue", ReleaseClaimRequest(" "))
        assertEquals(HttpStatusCode.BadRequest, blank.status)

        val response = action(admin.accessToken, id, "return-to-queue", release)
        assertEquals(HttpStatusCode.OK, response.status)
        val queued = response.body<ClaimCard>()
        assertEquals(ClaimStatus.QUEUED, queued.status)
        assertNull(queued.assignedOperator)
        assertEquals(requested.submittedAt, queued.submittedAt)
        assertEquals(InfoRequestStatus.CANCELLED, queued.infoRequests.single().status)
        assertNotNull(query("select closed_at from info_requests where claim_id = $id"))
        assertEquals(ClaimStatus.NEEDS_INFO, queued.history.last().fromStatus)
        assertEquals(ActorType.ADMIN, queued.history.last().actorType)
        assertEquals(reason, queued.history.last().reason)
        assertFalse(queued.history.last().visibleToClient)
        assertEquals(operator.user.id.toString(), query("""
            select old_value->>'operatorId' from audit_log where claim_id = $id and action = 'RELEASE'
              and actor_type = 'ADMIN' and comment = '$reason'
        """.trimIndent()))
        assertEquals(HttpStatusCode.Conflict, action(admin.accessToken, id, "return-to-queue", release).status)
    }

    @Test
    fun returnToQueueClearsTheCancelledClaimsClosedAt() = correctionTest { id, operator, admin ->
        val cancelled = action(operator.accessToken, id, "cancel", CancelClaimRequest("Ошибка", "Обращение закрыто"))
        assertEquals(HttpStatusCode.OK, cancelled.status)
        assertNotNull(query("select closed_at from claims where id = $id"))

        val response = action(admin.accessToken, id, "return-to-queue", ReleaseClaimRequest("Закрыто по ошибке"))
        assertEquals(HttpStatusCode.OK, response.status)
        val queued = response.body<ClaimCard>()
        assertEquals(ClaimStatus.QUEUED, queued.status)
        assertNull(queued.assignedOperator)
        assertEquals(ClaimStatus.CANCELLED, queued.history.last().fromStatus)
        assertNull(query("select closed_at from claims where id = $id"))
    }
}
