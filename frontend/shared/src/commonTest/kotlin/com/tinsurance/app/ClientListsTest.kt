package com.tinsurance.app

import com.tinsurance.app.client.ClaimsState
import com.tinsurance.app.client.ClientViewModel
import com.tinsurance.app.client.PoliciesState
import com.tinsurance.app.data.ApiException
import com.tinsurance.app.data.MemoryStore
import com.tinsurance.app.data.MobileApiClient
import com.tinsurance.app.data.SessionStorage
import io.ktor.client.HttpClient
import io.ktor.client.engine.mock.MockEngine
import io.ktor.client.engine.mock.respond
import io.ktor.http.HttpHeaders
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
import ru.tinsurance.api.MobileApi
import ru.tinsurance.api.PolicyDto
import ru.tinsurance.api.Role
import ru.tinsurance.api.UserDto
import ru.tinsurance.api.mobile.ClaimListItem

@OptIn(ExperimentalCoroutinesApi::class)
class ClientListsTest {
    private val user = UserDto(2, Role.CLIENT, "Анна", "+79000000002", null)
    private val policy = PolicyDto(7, "К-7", "KASKO", JsonObject(emptyMap()), "2026-01-01", "2026-12-31")
    private val claim = ClaimListItem(
        3, "ТС-3", ClaimStatus.DRAFT, "Черновик", false, null, null,
        "2026-10-17T10:00:00Z", "2026-10-17T10:00:00Z", false, null,
    )
    private val claims = CompletableDeferred<List<ClaimListItem>>()
    private val policies = CompletableDeferred<List<PolicyDto>>()
    private val requests = mutableListOf<String>()

    @Test
    fun policyNetworkErrorKeepsLoadedClaimsAndMarksClientOffline() = listsTest { vm ->
        claims.complete(listOf(claim))
        runCurrent()
        assertEquals(ClaimsState(claims = listOf(claim)), vm.claims)
        assertTrue(vm.policies.loading)
        assertFalse(vm.offline)

        policies.completeExceptionally(ApiException(0, "Нет связи"))
        advanceUntilIdle()
        assertEquals("Нет связи", vm.policies.error)
        assertFalse(vm.policies.loading)
        assertTrue(vm.offline)
        assertEquals(listOf(claim), vm.claims.claims)
    }

    @Test
    fun singlePolicyPrefillsDraftEvenIfClaimsFail() = listsTest { vm ->
        policies.complete(listOf(policy))
        runCurrent()
        assertTrue(vm.claims.loading)
        assertEquals(PoliciesState(items = listOf(policy), loading = false), vm.policies)

        claims.completeExceptionally(ApiException(503, "Сервис недоступен"))
        advanceUntilIdle()
        assertEquals("Сервис недоступен", vm.claims.error)
        assertFalse(vm.claims.loading)
        assertFalse(vm.offline)
        assertEquals(listOf(policy), vm.policies.items)
        vm.startNewClaim()
        advanceUntilIdle()
        assertEquals(policy.id, vm.draft.form.policyId)
    }

    @Test
    fun lateResponsesCannotRepopulateListsAfterLogout() = listsTest { vm ->
        vm.logout()
        runCurrent()
        claims.complete(listOf(claim))
        policies.complete(listOf(policy))
        advanceUntilIdle()
        assertNull(vm.user)
        assertEquals(ClaimsState(), vm.claims)
        assertEquals(PoliciesState(), vm.policies)
    }

    private fun listsTest(body: TestScope.(ClientViewModel) -> Unit) = runTest {
        val main = StandardTestDispatcher(testScheduler)
        Dispatchers.setMain(main)
        try {
            val storage = SessionStorage(MemoryStore()).apply { refreshToken = "saved" }
            val api = MobileApiClient("http://test", storage) { config ->
                HttpClient(MockEngine) {
                    config()
                    engine {
                        dispatcher = main
                        addHandler { request ->
                            val path = request.url.encodedPath
                            requests += path
                            val response = when (path) {
                                MobileApi.REFRESH -> Json.encodeToString(AuthResponse("a", 900, "r", user))
                                MobileApi.EVENT_TYPES -> "[]"
                                MobileApi.LOGOUT -> "{}"
                                MobileApi.CLAIMS -> Json.encodeToString(claims.await())
                                MobileApi.POLICIES -> Json.encodeToString(policies.await())
                                else -> error("Unexpected request: $path")
                            }
                            respond(response, headers = headersOf(HttpHeaders.ContentType, "application/json"))
                        }
                    }
                }
            }
            val vm = ClientViewModel(api)
            advanceUntilIdle()
            assertEquals(user, vm.user)
            repeat(2) {
                vm.loadClaims()
                vm.loadPolicies()
            }
            runCurrent()
            assertEquals(1, requests.count { it == MobileApi.CLAIMS })
            assertEquals(1, requests.count { it == MobileApi.POLICIES })
            body(vm)
        } finally {
            Dispatchers.resetMain()
        }
    }
}
