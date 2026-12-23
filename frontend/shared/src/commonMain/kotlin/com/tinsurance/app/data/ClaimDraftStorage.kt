package com.tinsurance.app.data

import com.tinsurance.app.client.ClaimForm
import kotlinx.serialization.json.*

internal data class StoredClaimDraft(
    val clientRequestId: String,
    val claimId: Long? = null,
    val form: ClaimForm = ClaimForm(),
    val eventStep: Boolean = false,
    val pending: Boolean = false,
)

internal class ClaimDraftStorage(private val store: KeyValueStore) {
    fun read(userId: Long): List<StoredClaimDraft> {
        val raw = store.get(key(userId)) ?: return emptyList()
        return runCatching { Json.parseToJsonElement(raw).jsonArray }.getOrNull()
            ?.mapNotNull { runCatching { decode(it.jsonObject) }.getOrNull() }.orEmpty()
    }

    fun put(userId: Long, draft: StoredClaimDraft) {
        write(userId, read(userId).filterNot { it.clientRequestId == draft.clientRequestId } + draft)
    }

    fun remove(userId: Long, requestId: String) {
        write(userId, read(userId).filterNot { it.clientRequestId == requestId })
    }

    private fun write(userId: Long, drafts: List<StoredClaimDraft>) {
        store.set(key(userId), drafts.takeIf { it.isNotEmpty() }?.let { JsonArray(it.map(::encode)).toString() })
    }

    private fun key(userId: Long) = "tinsurance.mobile.claimDrafts.v1.$userId"

    private fun encode(draft: StoredClaimDraft) = buildJsonObject {
        put("clientRequestId", draft.clientRequestId)
        draft.claimId?.let { put("claimId", it) }
        put("eventStep", draft.eventStep)
        put("pending", draft.pending)
        putJsonObject("form") {
            val form = draft.form
            form.policyId?.let { put("policyId", it) }
            form.eventType?.let { put("eventType", it) }
            put("date", form.date)
            put("time", form.time)
            put("text", Json.encodeToJsonElement(form.text))
            put("flags", Json.encodeToJsonElement(form.flags))
            put("otherDriver", form.otherDriver)
            put("otherPhone", form.otherPhone)
        }
    }

    private fun decode(draft: JsonObject): StoredClaimDraft {
        val form = draft.getValue("form").jsonObject
        return StoredClaimDraft(
            clientRequestId = draft.getValue("clientRequestId").jsonPrimitive.content,
            claimId = draft["claimId"]?.jsonPrimitive?.longOrNull,
            eventStep = draft["eventStep"]?.jsonPrimitive?.booleanOrNull == true,
            pending = draft["pending"]?.jsonPrimitive?.booleanOrNull == true,
            form = ClaimForm(
                policyId = form["policyId"]?.jsonPrimitive?.longOrNull,
                eventType = form["eventType"]?.jsonPrimitive?.contentOrNull,
                date = form["date"]?.jsonPrimitive?.content.orEmpty(),
                time = form["time"]?.jsonPrimitive?.content.orEmpty(),
                text = form["text"]?.let { Json.decodeFromJsonElement<Map<String, String>>(it) }.orEmpty(),
                flags = form["flags"]?.let { Json.decodeFromJsonElement<Map<String, Boolean>>(it) }.orEmpty(),
                otherDriver = form["otherDriver"]?.jsonPrimitive?.content.orEmpty(),
                otherPhone = form["otherPhone"]?.jsonPrimitive?.content.orEmpty(),
            ),
        )
    }
}
