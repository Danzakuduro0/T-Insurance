package com.tinsurance.app

import com.tinsurance.app.client.ClaimForm
import com.tinsurance.app.client.ClientScreen
import com.tinsurance.app.client.ClientViewModel
import com.tinsurance.app.data.ApiException
import com.tinsurance.app.data.MemoryStore
import com.tinsurance.app.data.MobileApiClient
import com.tinsurance.app.data.SessionStorage
import io.ktor.client.HttpClient
import io.ktor.client.engine.mock.MockEngine
import io.ktor.client.engine.mock.respond
import io.ktor.client.engine.mock.toByteArray
import io.ktor.http.HttpHeaders
import io.ktor.http.HttpMethod
import io.ktor.http.headersOf
import kotlin.test.*
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.TestScope
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runCurrent
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonObject
import ru.tinsurance.api.AuthResponse
import ru.tinsurance.api.ClaimStatus
import ru.tinsurance.api.Role
import ru.tinsurance.api.UserDto
import ru.tinsurance.api.mobile.ClaimDetails
import ru.tinsurance.api.mobile.CreateClaimRequest
import ru.tinsurance.api.mobile.EventTypeDto
import ru.tinsurance.api.mobile.UpdateClaimRequest

@OptIn(ExperimentalCoroutinesApi::class)
class OfflineClaimDraftTest {
    @Test
    fun reloadRestoresOnlyTheSignedInClientsForm() = draftTest {
        val server = Server()
        val store = MemoryStore()
        val first = client(store, server)
        first.login("89000000002", "pw")
        advanceUntilIdle()
        first.onBrowserConnectivityChanged(false)
        first.startNewClaim()
        first.chooseContract()
        first.saveContract {}
        first.updateForm { it.copy(date = "16.10.2026", time = "1", otherDriver = "Пётр") }

        val reloaded = client(store, server)
        advanceUntilIdle()
        assertEquals(ClientScreen.Event, reloaded.recoveredDraftScreen)
        assertEquals("1", reloaded.draft.form.time)
        assertEquals("Пётр", reloaded.draft.form.otherDriver)
        assertTrue(server.creates.isEmpty())

        reloaded.logout()
        advanceUntilIdle()
        server.userId = 3
        reloaded.login("89000000003", "pw")
        advanceUntilIdle()
        assertNull(reloaded.recoveredDraftScreen)
        assertEquals(ClaimForm(), reloaded.draft.form)
    }

    @Test
    fun reconnectRecoversLostCreateAndPatchResponsesWithoutDuplicatingWrites() = draftTest {
        val server = Server()
        val store = MemoryStore()
        val first = client(store, server)
        first.login("89000000002", "pw")
        advanceUntilIdle()
        first.startNewClaim()
        first.chooseContract()
        server.loseCreateResponse = true
        first.saveContract { fail("The server response was lost") }
        advanceUntilIdle()

        val reloaded = client(store, server, initialOnline = false)
        assertNull(reloaded.user)
        reloaded.updateForm { it.copy(policyId = 99) }
        reloaded.onBrowserConnectivityChanged(true)
        advanceUntilIdle()
        assertEquals(2, server.creates.size)
        val requestId = assertNotNull(server.creates.first().clientRequestId)
        assertEquals(requestId, server.creates.last().clientRequestId)
        assertEquals(7L, reloaded.claim.id)
        assertTrue(server.patches.isEmpty())

        reloaded.saveContract {}
        advanceUntilIdle()
        reloaded.onBrowserConnectivityChanged(false)
        reloaded.updateForm { it.copy(text = it.text + ("description" to "Новое описание")) }
        server.losePatchResponse = true
        reloaded.onBrowserConnectivityChanged(true)
        advanceUntilIdle()
        assertEquals("Новое описание", server.patches.single().description)

        val afterPatch = client(store, server, initialOnline = true)
        advanceUntilIdle()
        afterPatch.onBrowserConnectivityChanged(true)
        advanceUntilIdle()
        assertEquals(2, server.creates.size)
        assertEquals(1, server.patches.size)
        assertEquals(0, server.submits)
    }

    @Test
    fun continueUsesTheDraftCreatedByReconnect() = draftTest {
        val server = Server()
        val vm = client(MemoryStore(), server)
        vm.login("89000000002", "pw")
        advanceUntilIdle()
        vm.onBrowserConnectivityChanged(false)
        vm.startNewClaim()
        vm.chooseContract()
        val response = CompletableDeferred<Unit>()
        server.createGate = response
        vm.onBrowserConnectivityChanged(true)
        runCurrent()
        assertEquals(1, server.creates.size)

        var continued = 0
        vm.saveContract { continued++ }
        runCurrent()
        assertEquals(0, continued)
        response.complete(Unit)
        advanceUntilIdle()
        assertEquals(1, continued)
        assertEquals(7L, vm.claim.id)
        assertEquals(1, server.creates.size)
        assertTrue(server.patches.isEmpty())
    }

    @Test
    fun completedDraftIsNeverPatchedOnReconnect() = draftTest {
        val server = Server()
        val vm = client(MemoryStore(), server)
        vm.login("89000000002", "pw")
        advanceUntilIdle()
        vm.startNewClaim()
        vm.chooseContract()
        vm.saveContract {}
        advanceUntilIdle()

        vm.onBrowserConnectivityChanged(false)
        vm.updateForm { it.copy(text = it.text + ("description" to "Локальный текст")) }
        server.claim = server.claim?.copy(status = ClaimStatus.NEEDS_INFO, submittedAt = Server.At)
        vm.onBrowserConnectivityChanged(true)
        advanceUntilIdle()
        assertEquals(ClaimStatus.NEEDS_INFO, vm.claim.details?.status)
        assertTrue(server.patches.isEmpty())
        assertEquals(0, server.submits)
    }

    @Test
    fun logoutCancelsSyncBeforeItCanUpdateTheNextSession() = draftTest {
        val server = Server()
        val store = MemoryStore()
        val vm = client(store, server)
        vm.login("89000000002", "pw")
        advanceUntilIdle()
        vm.onBrowserConnectivityChanged(false)
        vm.startNewClaim()
        vm.chooseContract()
        val response = CompletableDeferred<Unit>()
        server.createGate = response
        vm.onBrowserConnectivityChanged(true)
        runCurrent()
        assertEquals(1, server.creates.size)

        vm.logout()
        advanceUntilIdle()
        server.userId = 3
        vm.login("89000000003", "pw")
        advanceUntilIdle()
        response.complete(Unit)
        advanceUntilIdle()
        assertEquals(3L, vm.user?.id)
        assertNull(vm.claim.id)
        assertEquals(ClaimForm(), vm.draft.form)
        assertTrue(server.patches.isEmpty())

        vm.logout()
        advanceUntilIdle()
        assertEquals(1L, SessionStorage(store).claimDrafts.read(2).single().form.policyId)
        server.userId = 2
        vm.onBrowserConnectivityChanged(true)
        vm.login("89000000002", "pw")
        advanceUntilIdle()
        assertEquals(1L, vm.draft.form.policyId)
        assertEquals(ClientScreen.Contract, vm.recoveredDraftScreen)
    }

    private fun ClientViewModel.chooseContract() =
        updateForm { it.copy(policyId = 1, eventType = "CAR_ACCIDENT") }

    private fun draftTest(body: suspend TestScope.() -> Unit) = runTest {
        Dispatchers.setMain(StandardTestDispatcher(testScheduler))
        try {
            body()
        } finally {
            Dispatchers.resetMain()
        }
    }

    private fun TestScope.client(store: MemoryStore, server: Server, initialOnline: Boolean? = null): ClientViewModel {
        val storage = SessionStorage(store)
        val dispatcher = StandardTestDispatcher(testScheduler)
        val api = MobileApiClient("http://test", storage) { config ->
            HttpClient(MockEngine) {
                config()
                engine {
                    this.dispatcher = dispatcher
                    addHandler { request ->
                        val path = request.url.encodedPath
                        val body = when {
                            path.endsWith("/auth/login") || path.endsWith("/auth/refresh") -> server.auth()
                            path.endsWith("/auth/logout") -> "{}"
                            path.endsWith("/event-types") -> Json.encodeToString(
                                listOf(EventTypeDto("CAR_ACCIDENT", "ДТП", emptyList(), emptyList()))
                            )
                            path.endsWith("/claims") && request.method == HttpMethod.Post ->
                                Json.encodeToString(server.create(Json.decodeFromString(request.body.toByteArray().decodeToString())))
                            path.endsWith("/claims/7") && request.method == HttpMethod.Patch -> {
                                assertEquals("true", request.url.parameters["draftOnly"])
                                Json.encodeToString(server.patch(Json.decodeFromString(request.body.toByteArray().decodeToString())))
                            }
                            path.endsWith("/claims/7") -> Json.encodeToString(checkNotNull(server.claim))
                            path.endsWith("/submit") -> {
                                server.submits++
                                error("Offline sync must never submit a claim")
                            }
                            else -> error("Unexpected request: ${request.method} $path")
                        }
                        respond(body, headers = headersOf(HttpHeaders.ContentType, "application/json"))
                    }
                }
            }
        }
        return ClientViewModel(api, initialOnline)
    }

    private class Server {
        var userId = 2L
        var claim: ClaimDetails? = null
        var createGate: CompletableDeferred<Unit>? = null
        var loseCreateResponse = false
        var losePatchResponse = false
        val creates = mutableListOf<CreateClaimRequest>()
        val patches = mutableListOf<UpdateClaimRequest>()
        var submits = 0

        fun auth() = Json.encodeToString(
            AuthResponse("a", 900, "r", UserDto(userId, Role.CLIENT, "Анна", "+79000000002", null))
        )

        suspend fun create(request: CreateClaimRequest): ClaimDetails {
            creates += request
            if (claim == null) {
                claim = ClaimDetails(
                    7, "TS-7", ClaimStatus.DRAFT, "Черновик", false, request.policyId, "K-1",
                    request.eventType, "ДТП", request.eventAt, request.eventLocation, request.description,
                    request.contactPhone, emptyList(), request.details ?: JsonObject(emptyMap()),
                    At, At, null, null, emptyList(),
                )
            }
            createGate?.await()
            if (loseCreateResponse) {
                loseCreateResponse = false
                throw ApiException(0, "Нет связи")
            }
            return checkNotNull(claim)
        }

        fun patch(request: UpdateClaimRequest): ClaimDetails {
            patches += request
            val previous = checkNotNull(claim)
            val updated = previous.copy(
                policyId = request.policyId ?: previous.policyId,
                eventType = request.eventType ?: previous.eventType,
                description = request.description ?: previous.description,
            )
            claim = updated
            if (losePatchResponse) {
                losePatchResponse = false
                throw ApiException(0, "Нет связи")
            }
            return updated
        }

        companion object {
            const val At = "2026-10-17T10:00:00Z"
        }
    }
}
