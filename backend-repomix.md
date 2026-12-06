This file is a merged representation of a subset of the codebase, containing specifically included files and files not matching ignore patterns, combined into a single document by Repomix.
The content has been processed where line numbers have been added.

# File Summary

## Purpose
This file contains a packed representation of a subset of the repository's contents that is considered the most important context.
It is designed to be easily consumable by AI systems for analysis, code review,
or other automated processes.

## File Format
The content is organized as follows:
1. This summary section
2. Repository information
3. Directory structure
4. Repository files (if enabled)
5. Multiple file entries, each consisting of:
  a. A header with the file path (## File: path/to/file)
  b. The full contents of the file in a code block

## Usage Guidelines
- This file should be treated as read-only. Any changes should be made to the
  original repository files, not this packed version.
- When processing this file, use the file path to distinguish
  between different files in the repository.
- Be aware that this file may contain sensitive information. Handle it with
  the same level of security as you would the original repository.

## Notes
- Some files may have been excluded based on .gitignore rules and Repomix's configuration
- Binary files are not included in this packed representation. Please refer to the Repository Structure section for a complete list of file paths, including binary files
- Only files matching these patterns are included: core/src/**, server/src/**, server/build.gradle.kts, core/build.gradle.kts, build.gradle.kts, settings.gradle.kts, gradle/libs.versions.toml, docker-compose.yml, Dockerfile, .env.example, README.md, docs/**
- Files matching these patterns are excluded: **/build/**, **/.gradle/**, **/.kotlin/**, **/*.jar
- Files matching patterns in .gitignore are excluded
- Files matching default ignore patterns are excluded
- Line numbers have been added to the beginning of each line
- Files are sorted by Git change count (files with more changes are at the bottom)

# Directory Structure
````
core/
  src/
    commonMain/
      kotlin/
        ru/
          tinsurance/
            api/
              mobile/
                MobileClaims.kt
                Notifications.kt
              operator/
                Dashboard.kt
                OperatorActions.kt
                OperatorClaims.kt
                OperatorRequests.kt
              ApiPaths.kt
              Auth.kt
              Claims.kt
              Common.kt
              Enums.kt
  build.gradle.kts
docs/
  ADMIN_DASHBOARD.md
  BACKEND_STRUCTURE.md
  DOC_CHANGES.md
  ML_CONTRACT.md
  NOTIFICATIONS.md
  OPEN_QUESTIONS.md
  OPENAPI.md
  openapi.yaml
  OPERATOR_ACTIONS.md
  S3_STORAGE.md
gradle/
  libs.versions.toml
server/
  src/
    main/
      kotlin/
        ru/
          tinsurance/
            server/
              analysis/
                AnalysisConfig.kt
                AnalyzeImageHandler.kt
                HttpImageAnalyzer.kt
                ImageAnalysisRepository.kt
                ImageAnalyzer.kt
                LocalImageAnalyzer.kt
                MlResponse.kt
                QualityHints.kt
              assignment/
                AssignmentConfig.kt
                AssignmentRoutes.kt
                AssignmentService.kt
                AutoAssigner.kt
                ClaimAssigner.kt
                OperatorRepository.kt
              auth/
                AuthRoutes.kt
                AuthService.kt
                DeviceRepository.kt
                LoginThrottle.kt
                Security.kt
                SessionRepository.kt
                Tokens.kt
              claims/
                Actor.kt
                AuditWriter.kt
                ClaimDecisionWriter.kt
                ClaimInput.kt
                ClaimInputValidator.kt
                ClaimIntake.kt
                ClaimRepository.kt
                ClaimRules.kt
                ClaimsConfig.kt
                ClaimStatusService.kt
                ClaimSubmission.kt
                ClaimTransitions.kt
                ClaimUpdater.kt
                CompletenessChecker.kt
                CompletenessResult.kt
                DirectionRepository.kt
                InfoRequestRepository.kt
                ManualMaterialsChecker.kt
                ManualMaterialsRepository.kt
                ParticipantRepository.kt
                PolicyRepository.kt
              common/
                AppMode.kt
                Config.kt
                Errors.kt
                Formats.kt
                Routing.kt
                Transactions.kt
              dashboard/
                DashboardConfig.kt
                DashboardQueries.kt
                DashboardRoutes.kt
                DashboardRules.kt
                DashboardService.kt
              db/
                ClaimTables.kt
                Columns.kt
                DashboardViews.kt
                Database.kt
                FileTables.kt
                JobTables.kt
                NotificationTables.kt
                ReferenceTables.kt
                UserTables.kt
                Views.kt
              demo/
                DemoData.kt
                DemoSettings.kt
              files/
                storage/
                  FileStorageFactory.kt
                  S3ClientFactory.kt
                  S3Config.kt
                  S3FileStorage.kt
                DuplicateFinder.kt
                FileAccessService.kt
                FileInspector.kt
                FileRepository.kt
                FilesConfig.kt
                FileStorage.kt
                ImageMetadata.kt
                LocalFileStorage.kt
                MultipartUpload.kt
                Rejections.kt
                UploadModels.kt
                UploadRecorder.kt
                UploadRules.kt
                UploadService.kt
              jobs/
                JobQueue.kt
                JobWorker.kt
              mobile/
                MobileClaimQueries.kt
                MobileClaimService.kt
                MobileRoutes.kt
              notifications/
                NotificationPolicy.kt
                NotificationRepository.kt
                NotificationRoutes.kt
                NotificationSender.kt
                NotificationService.kt
                SendNotificationHandler.kt
                StatusNotifications.kt
              openapi/
                ApiDocument.kt
                AuthOperations.kt
                MobileOperations.kt
                OpenApiRoutes.kt
                OperatorOperations.kt
                SchemaRegistry.kt
              operator/
                actions/
                  MaterialsRequestValidator.kt
                  OperatorActionRoutes.kt
                  OperatorActionsService.kt
                ClaimCardQueries.kt
                ClaimWorkAccess.kt
                DecisionOverride.kt
                DecisionReviewService.kt
                OperatorClaimService.kt
                OperatorRoutes.kt
                QueueFilter.kt
                QueueRepository.kt
              plugins/
                Http.kt
                Routing.kt
              routing/
                RouteClaimHandler.kt
                RoutingConfig.kt
                RoutingDecisionWriter.kt
                RoutingRules.kt
              users/
                UserRepository.kt
              AppContainer.kt
              Application.kt
      resources/
        db/
          migration/
            V1__init_schema.sql
            V2__reference_data.sql
            V3__mobile_client_web_operator.sql
            V4__align_with_answers.sql
            V5__client_comment.sql
            V6__drop_unused_views.sql
            V7__review_fixes.sql
        openapi/
          index.html
        application.yaml
        logback.xml
    test/
      kotlin/
        ru/
          tinsurance/
            server/
              files/
                StubS3Bucket.kt
              AnalysisTest.kt
              AnswersAlignmentTest.kt
              ApiTestSupport.kt
              ApplicationTest.kt
              AssignmentTest.kt
              AuthTest.kt
              ClaimFlowSupport.kt
              ClaimTransitionsTest.kt
              DashboardTest.kt
              FilesTest.kt
              JobWorkerTest.kt
              MobileApiTest.kt
              NotificationsTest.kt
              OpenApiTest.kt
              OperatorActionsTest.kt
              OperatorApiTest.kt
              OperatorDecisionsTest.kt
              SchemaTest.kt
              SecurityTest.kt
              SubmitTest.kt
              TestDatabase.kt
  build.gradle.kts
.env.example
build.gradle.kts
docker-compose.yml
Dockerfile
README.md
settings.gradle.kts
````

# Files

## File: core/src/commonMain/kotlin/ru/tinsurance/api/mobile/MobileClaims.kt
````kotlin
  1: package ru.tinsurance.api.mobile
  2: 
  3: import kotlinx.serialization.Serializable
  4: import kotlinx.serialization.json.JsonObject
  5: import ru.tinsurance.api.*
  6: 
  7: /** Поле формы по типу события: приложение строит форму по этим правилам. */
  8: @Serializable
  9: data class FormFieldDto(
 10:     val code: String,
 11:     val title: String,
 12:     /** CORE — поле обращения (eventLocation, participants…), DETAIL — ключ в details. */
 13:     val kind: FieldKind,
 14:     val valueType: FieldValueType,
 15:     val required: Boolean,
 16: )
 17: 
 18: @Serializable
 19: data class FormDocumentDto(
 20:     val documentType: String,
 21:     val name: String,
 22:     val minCount: Int,
 23:     val allowedMimeTypes: List<String>,
 24:     val maxSizeBytes: Long,
 25: )
 26: 
 27: @Serializable
 28: data class EventTypeDto(
 29:     val code: String,
 30:     val name: String,
 31:     val fields: List<FormFieldDto>,
 32:     val documents: List<FormDocumentDto>,
 33: )
 34: 
 35: /** Создание черновика: все поля можно заполнить позже. */
 36: @Serializable
 37: data class CreateClaimRequest(
 38:     val policyId: Long? = null,
 39:     val eventType: String? = null,
 40:     val eventAt: String? = null,
 41:     val eventLocation: String? = null,
 42:     val description: String? = null,
 43:     /** Телефон для уведомлений; по умолчанию — телефон клиента. */
 44:     val contactPhone: String? = null,
 45:     val participants: List<ParticipantInput>? = null,
 46:     /** Ключи из GET /event-types. */
 47:     val details: JsonObject? = null,
 48:     /** UUID от приложения: повтор запроса не создаст дубль. */
 49:     val clientRequestId: String? = null,
 50: )
 51: 
 52: /** null — поле не меняется. После запроса уточнений можно менять только запрошенные поля. */
 53: @Serializable
 54: data class UpdateClaimRequest(
 55:     val policyId: Long? = null,
 56:     val eventType: String? = null,
 57:     val eventAt: String? = null,
 58:     val eventLocation: String? = null,
 59:     val description: String? = null,
 60:     val contactPhone: String? = null,
 61:     /** Заменяет список участников целиком. */
 62:     val participants: List<ParticipantInput>? = null,
 63:     /** Переданные ключи заменяются, остальные сохраняются. */
 64:     val details: JsonObject? = null,
 65: )
 66: 
 67: @Serializable
 68: data class ClaimListItem(
 69:     val id: Long,
 70:     val claimNumber: String,
 71:     val status: ClaimStatus,
 72:     val statusTitle: String,
 73:     val isFinal: Boolean,
 74:     val eventTypeName: String?,
 75:     val eventAt: String?,
 76:     val createdAt: String,
 77:     val updatedAt: String,
 78:     /** Клиенту нужно дозагрузить материалы. */
 79:     val actionRequired: Boolean,
 80:     val actionMessage: String?,
 81: )
 82: 
 83: @Serializable
 84: data class ClaimDetails(
 85:     val id: Long,
 86:     val claimNumber: String,
 87:     val status: ClaimStatus,
 88:     val statusTitle: String,
 89:     val isFinal: Boolean,
 90:     val policyId: Long?,
 91:     val policyNumber: String?,
 92:     val eventType: String?,
 93:     val eventTypeName: String?,
 94:     val eventAt: String?,
 95:     val eventLocation: String?,
 96:     val description: String?,
 97:     val contactPhone: String?,
 98:     val participants: List<ParticipantDto>,
 99:     val details: JsonObject,
100:     val createdAt: String,
101:     val updatedAt: String,
102:     val submittedAt: String?,
103:     val openInfoRequest: InfoRequestDto?,
104:     val files: List<ClaimFileDto>,
105: )
106: 
107: /** Событие временной шкалы клиента; внутренние события сюда не попадают. */
108: @Serializable
109: data class TimelineEvent(
110:     val status: ClaimStatus,
111:     val title: String,
112:     val comment: String?,
113:     val at: String,
114: )
115: 
116: @Serializable
117: data class MissingFieldDto(val field: String, val title: String)
118: 
119: @Serializable
120: data class MissingDocumentDto(
121:     val documentType: String,
122:     val documentTypeName: String,
123:     val required: Int,
124:     val uploaded: Int,
125: )
126: 
127: @Serializable
128: data class ProblemFileDto(
129:     val fileId: Long,
130:     val documentType: String,
131:     val issue: MaterialIssue,
132:     val reason: RejectionReason?,
133: )
134: 
135: /** Чего не хватает для отправки — тот же расчёт, что при отправке. */
136: @Serializable
137: data class CompletenessDto(
138:     val complete: Boolean,
139:     val missingFields: List<MissingFieldDto>,
140:     val missingDocuments: List<MissingDocumentDto>,
141:     val problemFiles: List<ProblemFileDto>,
142: )
````

## File: core/src/commonMain/kotlin/ru/tinsurance/api/mobile/Notifications.kt
````kotlin
1: package ru.tinsurance.api.mobile
2: 
3: import kotlinx.serialization.Serializable
4: 
5: @Serializable
6: data class NotificationDto(val id: Long, val claimId: Long?, val type: String, val title: String, val body: String, val createdAt: String, val readAt: String?)
7: 
8: @Serializable
9: data class NotificationsPage(val items: List<NotificationDto>, val nextBeforeId: Long?)
````

## File: core/src/commonMain/kotlin/ru/tinsurance/api/operator/Dashboard.kt
````kotlin
 1: package ru.tinsurance.api.operator
 2: 
 3: import kotlinx.serialization.Serializable
 4: 
 5: @Serializable
 6: data class DashboardDto(
 7:     val generatedAt: String,
 8:     val queues: List<QueueLoadDto>,
 9:     val operators: List<OperatorDto>,
10:     val metrics: ProcessingMetricsDto,
11:     val overloadWarning: Boolean,
12:     val recommendations: List<DashboardRecommendation>,
13:     val queuedThreshold: Int,
14:     val overdueThreshold: Int,
15: )
16: 
17: @Serializable
18: data class QueueLoadDto(val directionCode: String, val queued: Long, val queuedUrgent: Long,
19:     val overdue: Long, val oldestQueuedAt: String?, val overloadWarning: Boolean = false)
20: 
21: @Serializable
22: data class ProcessingMetricsDto(
23:     val submittedClaims: Long,
24:     val assignedSamples: Long,
25:     val averageFirstAssignmentSeconds: Double?,
26:     val completedSamples: Long,
27:     val averageCompletionSeconds: Double?,
28:     val needsInfoClaims: Long,
29:     val needsInfoShare: Double?,
30: )
31: 
32: @Serializable
33: data class DashboardRecommendation(val code: String, val directionCode: String, val message: String)
````

## File: core/src/commonMain/kotlin/ru/tinsurance/api/operator/OperatorActions.kt
````kotlin
 1: package ru.tinsurance.api.operator
 2: 
 3: import kotlinx.serialization.Serializable
 4: 
 5: @Serializable
 6: data class RequestMaterialsRequest(val message: String, val items: List<RequestedMaterial>)
 7: 
 8: @Serializable
 9: data class RequestedMaterial(
10:     val documentType: String? = null,
11:     val fieldName: String? = null,
12:     val fileId: Long? = null,
13:     val minCount: Int = 1,
14:     val comment: String,
15: )
16: 
17: @Serializable
18: data class ReviewResultRequest(val summary: String, val clientComment: String)
19: 
20: @Serializable
21: data class CancelClaimRequest(val reason: String, val clientComment: String)
````

## File: core/src/commonMain/kotlin/ru/tinsurance/api/operator/OperatorClaims.kt
````kotlin
  1: package ru.tinsurance.api.operator
  2: 
  3: import kotlinx.serialization.Serializable
  4: import kotlinx.serialization.json.JsonElement
  5: import kotlinx.serialization.json.JsonObject
  6: import ru.tinsurance.api.*
  7: 
  8: @Serializable
  9: data class QueueItem(
 10:     val id: Long,
 11:     val claimNumber: String,
 12:     val status: ClaimStatus,
 13:     val directionCode: String?,
 14:     val directionName: String?,
 15:     val priority: Int?,
 16:     val requiresManualReview: Boolean,
 17:     val eventType: String?,
 18:     val eventTypeName: String?,
 19:     val clientName: String,
 20:     val policyNumber: String?,
 21:     val assignedOperatorId: Long?,
 22:     val assignedOperatorName: String?,
 23:     val submittedAt: String?,
 24:     val createdAt: String,
 25:     /** Когда обращение вошло в текущий статус и когда истекает срок статуса. */
 26:     val statusChangedAt: String,
 27:     val dueAt: String?,
 28:     val isOverdue: Boolean,
 29:     val filesCount: Long,
 30:     /** Сколько фото ещё ждут автоматического анализа. */
 31:     val analysesPending: Long,
 32:     val hasDuplicate: Boolean,
 33:     val updatedAt: String,
 34: )
 35: 
 36: /** Решение системы или оператора; исправление ссылается на исходное через supersedesId. */
 37: @Serializable
 38: data class DecisionDto(
 39:     val id: Long,
 40:     val kind: DecisionKind,
 41:     val source: DecisionSource,
 42:     val action: DecisionAction,
 43:     val value: JsonElement,
 44:     val confidence: Float?,
 45:     val reason: String?,
 46:     val ruleVersion: String?,
 47:     val supersedesId: Long?,
 48:     val isCurrent: Boolean,
 49:     val createdBy: String?,
 50:     val createdAt: String,
 51: )
 52: 
 53: @Serializable
 54: data class StatusHistoryDto(
 55:     val fromStatus: ClaimStatus?,
 56:     val toStatus: ClaimStatus,
 57:     val actorType: ActorType,
 58:     val actorName: String?,
 59:     /** Внутренняя причина, клиенту не показывается. */
 60:     val reason: String?,
 61:     val clientTitle: String?,
 62:     val clientComment: String?,
 63:     val visibleToClient: Boolean,
 64:     val at: String,
 65: )
 66: 
 67: @Serializable
 68: data class CommentDto(
 69:     val id: Long,
 70:     val authorName: String,
 71:     val visibility: CommentVisibility,
 72:     val body: String,
 73:     val createdAt: String,
 74: )
 75: 
 76: @Serializable
 77: data class ImageAnalysisDto(
 78:     val modelVersion: String,
 79:     val qualityOk: Boolean,
 80:     val qualityScore: Float?,
 81:     val qualityIssues: List<String>,
 82:     val damageDetected: Boolean?,
 83:     val damageType: String?,
 84:     val damageConfidence: Float?,
 85:     val carPart: String?,
 86:     val damageArea: JsonElement?,
 87:     val createdAt: String,
 88: )
 89: 
 90: @Serializable
 91: data class SimilarFileDto(
 92:     val claimId: Long,
 93:     val claimNumber: String,
 94:     val fileId: Long,
 95:     val match: MatchType,
 96: )
 97: 
 98: @Serializable
 99: data class OperatorFileDto(
100:     val file: ClaimFileDto,
101:     val analysisStatus: AnalysisStatus,
102:     val analysis: ImageAnalysisDto?,
103:     /** Снимок уже есть в другом обращении — признак для проверки, не решение. */
104:     val foundInOtherClaim: SimilarFileDto? = null,
105: )
106: 
107: /** Всё, что оператор видит на одном экране. */
108: @Serializable
109: data class ClaimCard(
110:     val id: Long,
111:     val claimNumber: String,
112:     val status: ClaimStatus,
113:     val statusTitle: String,
114:     val eventType: String?,
115:     val eventTypeName: String?,
116:     val eventAt: String?,
117:     val eventLocation: String?,
118:     val description: String?,
119:     val contactPhone: String?,
120:     val directionCode: String?,
121:     val priority: Int?,
122:     val requiresManualReview: Boolean,
123:     val assignedOperator: UserDto?,
124:     val duplicateOfClaimId: Long?,
125:     val statusChangedAt: String,
126:     val dueAt: String?,
127:     val isOverdue: Boolean,
128:     val details: JsonObject,
129:     val submittedAt: String?,
130:     val createdAt: String,
131:     val updatedAt: String,
132:     val version: Int,
133:     val client: UserDto,
134:     val policy: PolicyDto?,
135:     val participants: List<ParticipantDto>,
136:     val files: List<OperatorFileDto>,
137:     val decisions: List<DecisionDto>,
138:     val history: List<StatusHistoryDto>,
139:     val comments: List<CommentDto>,
140:     val infoRequests: List<InfoRequestDto>,
141: )
````

## File: core/src/commonMain/kotlin/ru/tinsurance/api/operator/OperatorRequests.kt
````kotlin
 1: package ru.tinsurance.api.operator
 2: 
 3: import kotlinx.serialization.Serializable
 4: import ru.tinsurance.api.DamageType
 5: import ru.tinsurance.api.DecisionKind
 6: import ru.tinsurance.api.OperatorAvailability
 7: 
 8: @Serializable
 9: data class DirectionDto(val code: String, val name: String, val description: String?)
10: 
11: /** Оператор согласен с действующим решением системы (DAMAGE, ROUTING или PRIORITY). */
12: @Serializable
13: data class ConfirmDecisionRequest(val kind: DecisionKind)
14: 
15: /**
16:  * Оператор исправляет решение; причина обязательна, исходное решение остаётся в истории.
17:  * Заполняется поле, соответствующее [kind]: PRIORITY → [priority] (1–3), ROUTING → [direction]
18:  * (код из GET /directions), DAMAGE → [damageType].
19:  */
20: @Serializable
21: data class OverrideDecisionRequest(
22:     val kind: DecisionKind,
23:     val reason: String,
24:     val priority: Int? = null,
25:     val direction: String? = null,
26:     val damageType: DamageType? = null,
27: )
28: 
29: /** ONLINE — на смене: система назначает обращения; BREAK и OFFLINE — новые не назначаются. */
30: @Serializable
31: data class AvailabilityRequest(val availability: OperatorAvailability)
32: 
33: /** Вернуть обращение в очередь; причина попадёт в журнал. */
34: @Serializable
35: data class ReleaseClaimRequest(val reason: String)
36: 
37: /** Администратор назначает или переназначает обращение; причина обязательна. */
38: @Serializable
39: data class AssignClaimRequest(val operatorId: Long, val reason: String)
40: 
41: @Serializable
42: data class OperatorDto(
43:     val id: Long,
44:     val fullName: String,
45:     val availability: OperatorAvailability?,
46:     val directions: List<String>,
47:     /** Обращения в статусах ASSIGNED и IN_REVIEW. */
48:     val activeClaims: Int,
49:     val maxActiveClaims: Int,
50: )
````

## File: core/src/commonMain/kotlin/ru/tinsurance/api/ApiPaths.kt
````kotlin
 1: package ru.tinsurance.api
 2: 
 3: /**
 4:  * Адреса API — общие для сервера и клиентов. Параметры подставляет [path]:
 5:  * `MobileApi.CLAIM.path("id" to 42)` → `/api/mobile/claims/42`.
 6:  */
 7: object MobileApi {
 8:     const val BASE = "/api/mobile"
 9:     const val LOGIN = "$BASE/auth/login"
10:     const val REFRESH = "$BASE/auth/refresh"
11:     const val LOGOUT = "$BASE/auth/logout"
12:     const val ME = "$BASE/me"
13:     const val NOTIFICATIONS = "$BASE/notifications"
14:     const val NOTIFICATION_READ = "$NOTIFICATIONS/{id}/read"
15:     const val POLICIES = "$BASE/policies"
16:     const val EVENT_TYPES = "$BASE/event-types"
17:     const val CLAIMS = "$BASE/claims"
18:     const val CLAIM = "$CLAIMS/{id}"
19:     const val CLAIM_COMPLETENESS = "$CLAIM/completeness"
20:     const val CLAIM_SUBMIT = "$CLAIM/submit"
21:     const val CLAIM_TIMELINE = "$CLAIM/timeline"
22:     const val CLAIM_FILES = "$CLAIM/files"
23:     const val CLAIM_FILE = "$CLAIM_FILES/{fileId}"
24:     const val CLAIM_FILE_CONTENT = "$CLAIM_FILE/content"
25: }
26: 
27: object OperatorApi {
28:     const val DASHBOARD = "/api/operator/dashboard"
29:     const val BASE = "/api/operator"
30:     const val LOGIN = "$BASE/auth/login"
31:     const val REFRESH = "$BASE/auth/refresh"
32:     const val LOGOUT = "$BASE/auth/logout"
33:     const val ME = "$BASE/me"
34:     const val ME_AVAILABILITY = "$ME/availability"
35:     const val OPERATORS = "$BASE/operators"
36:     const val DIRECTIONS = "$BASE/directions"
37:     const val QUEUE = "$BASE/queue"
38:     const val CLAIM = "$BASE/claims/{id}"
39:     const val CLAIM_FILE_CONTENT = "$CLAIM/files/{fileId}/content"
40:     const val CLAIM_DECISION_CONFIRM = "$CLAIM/decisions/confirm"
41:     const val CLAIM_DECISION_OVERRIDE = "$CLAIM/decisions/override"
42:     const val CLAIM_TAKE = "$CLAIM/take"
43:     const val CLAIM_START_REVIEW = "$CLAIM/start-review"
44:     const val CLAIM_RELEASE = "$CLAIM/release"
45:     const val CLAIM_REQUEST_MATERIALS = "$CLAIM/request-materials"
46:     const val CLAIM_REVIEW_RESULT = "$CLAIM/review-result"
47:     const val CLAIM_COMPLETE = "$CLAIM/complete"
48:     const val CLAIM_CANCEL = "$CLAIM/cancel"
49:     const val CLAIM_ASSIGN = "$CLAIM/assign"
50: }
51: 
52: fun String.path(vararg params: Pair<String, Any>): String =
53:     params.fold(this) { acc, (name, value) -> acc.replace("{$name}", value.toString()) }
````

## File: core/src/commonMain/kotlin/ru/tinsurance/api/Auth.kt
````kotlin
 1: package ru.tinsurance.api
 2: 
 3: import kotlinx.serialization.Serializable
 4: 
 5: @Serializable
 6: data class DeviceInfo(
 7:     val installationId: String,
 8:     val platform: DevicePlatform,
 9:     val appVersion: String? = null,
10:     val osVersion: String? = null,
11:     val pushToken: String? = null,
12: )
13: 
14: @Serializable
15: data class MobileLoginRequest(
16:     val phone: String,
17:     val password: String,
18:     val device: DeviceInfo,
19: )
20: 
21: @Serializable
22: data class OperatorLoginRequest(
23:     val email: String,
24:     val password: String,
25: )
26: 
27: @Serializable
28: data class RefreshRequest(val refreshToken: String)
29: 
30: @Serializable
31: data class UserDto(
32:     val id: Long,
33:     val role: Role,
34:     val fullName: String,
35:     val phone: String?,
36:     val email: String?,
37:     /** Только у сотрудников: на смене ли он. */
38:     val availability: OperatorAvailability? = null,
39: )
40: 
41: @Serializable
42: data class AuthResponse(
43:     /** Передаётся в заголовке `Authorization: Bearer <token>`. */
44:     val accessToken: String,
45:     val accessTokenExpiresIn: Long,
46:     /** Одноразовый: после обновления старый перестаёт работать. */
47:     val refreshToken: String,
48:     val user: UserDto,
49: )
````

## File: core/src/commonMain/kotlin/ru/tinsurance/api/Claims.kt
````kotlin
 1: package ru.tinsurance.api
 2: 
 3: import kotlinx.serialization.Serializable
 4: import kotlinx.serialization.json.JsonObject
 5: 
 6: // Модели, общие для приложения клиента и веба оператора.
 7: 
 8: @Serializable
 9: data class PolicyDto(
10:     val id: Long,
11:     val policyNumber: String,
12:     val product: String,
13:     /** Застрахованный объект: марка, модель, год, VIN. */
14:     val insuredObject: JsonObject,
15:     val validFrom: String,
16:     val validTo: String,
17: )
18: 
19: /** role: APPLICANT_DRIVER, OTHER_DRIVER, VICTIM, WITNESS. */
20: @Serializable
21: data class ParticipantInput(
22:     val role: String,
23:     val fullName: String,
24:     val phone: String? = null,
25:     val vehicle: JsonObject? = null,
26:     val insurer: String? = null,
27:     val note: String? = null,
28: )
29: 
30: @Serializable
31: data class ParticipantDto(
32:     val id: Long,
33:     val role: String,
34:     val fullName: String,
35:     val phone: String?,
36:     val vehicle: JsonObject?,
37:     val insurer: String?,
38:     val note: String?,
39: )
40: 
41: @Serializable
42: data class ClaimFileDto(
43:     val id: Long,
44:     val documentType: String,
45:     val documentTypeName: String,
46:     val originalName: String,
47:     val mimeType: String,
48:     val sizeBytes: Long,
49:     val status: FileStatus,
50:     val rejectionReason: RejectionReason?,
51:     val uploadedAt: String,
52:     /** Что сделать, если файл не принят. */
53:     val hint: String? = null,
54:     /** Для DUPLICATE — такой же файл, уже загруженный в это обращение. */
55:     val duplicateOfFileId: Long? = null,
56: )
57: 
58: @Serializable
59: data class InfoRequestItemDto(
60:     val documentType: String?,
61:     val documentTypeName: String?,
62:     val fieldName: String?,
63:     val minCount: Int,
64:     val comment: String?,
65:     val issue: MaterialIssue,
66:     val hint: String?,
67:     /** Какой файл заменить. */
68:     val fileId: Long?,
69:     val isFulfilled: Boolean,
70: )
71: 
72: @Serializable
73: data class InfoRequestDto(
74:     val id: Long,
75:     val message: String,
76:     val status: InfoRequestStatus,
77:     val dueAt: String?,
78:     val createdAt: String,
79:     val items: List<InfoRequestItemDto>,
80: )
````

## File: core/src/commonMain/kotlin/ru/tinsurance/api/Common.kt
````kotlin
 1: package ru.tinsurance.api
 2: 
 3: import kotlinx.serialization.Serializable
 4: 
 5: // Даты передаются строками ISO-8601, например "2026-10-10T12:00:00+07:00".
 6: 
 7: @Serializable
 8: data class ErrorResponse(val error: String, val message: String? = null)
 9: 
10: @Serializable
11: data class Page<T>(val items: List<T>, val total: Long, val limit: Int, val offset: Long)
````

## File: core/src/commonMain/kotlin/ru/tinsurance/api/Enums.kt
````kotlin
 1: package ru.tinsurance.api
 2: 
 3: import kotlinx.serialization.Serializable
 4: 
 5: // Значения совпадают с кодами в БД (CHECK-ограничения и справочники).
 6: 
 7: @Serializable
 8: enum class Role { CLIENT, OPERATOR, ADMIN }
 9: 
10: @Serializable
11: enum class DevicePlatform { ANDROID, IOS }
12: 
13: @Serializable
14: enum class ActorType { SYSTEM, CLIENT, OPERATOR, ADMIN }
15: 
16: @Serializable
17: enum class ClaimStatus {
18:     DRAFT, SUBMITTED, NEEDS_INFO, IN_ANALYSIS, QUEUED, ASSIGNED, IN_REVIEW, COMPLETED, CANCELLED;
19: 
20:     val isFinal get() = this == COMPLETED || this == CANCELLED
21: }
22: 
23: /** Поля обращения, которые могут быть обязательными; apiName — имя поля в JSON. */
24: @Serializable
25: enum class ClaimField(val apiName: String, val title: String) {
26:     POLICY("policyId", "Полис"),
27:     EVENT_TYPE("eventType", "Тип события"),
28:     EVENT_AT("eventAt", "Дата и время события"),
29:     EVENT_LOCATION("eventLocation", "Место события"),
30:     DESCRIPTION("description", "Описание события"),
31:     CONTACT_PHONE("contactPhone", "Контактный телефон");
32: 
33:     companion object {
34:         const val PARTICIPANTS = "participants"
35:     }
36: }
37: 
38: @Serializable
39: enum class FieldKind { CORE, DETAIL }
40: 
41: @Serializable
42: enum class FieldValueType { STRING, BOOLEAN, NUMBER, LIST }
43: 
44: @Serializable
45: enum class FileStatus { UPLOADED, ACCEPTED, REJECTED, DUPLICATE, REPLACED, DELETED }
46: 
47: @Serializable
48: enum class RejectionReason { UNSUPPORTED_FORMAT, CORRUPTED, TOO_MANY_PIXELS, ACTIVE_CONTENT, LOW_QUALITY }
49: 
50: @Serializable
51: enum class AnalysisStatus { NOT_REQUIRED, PENDING, DONE, FAILED }
52: 
53: @Serializable
54: enum class InfoRequestStatus { OPEN, FULFILLED, CANCELLED }
55: 
56: /** Что не так с материалом в запросе уточнений. */
57: @Serializable
58: enum class MaterialIssue { MISSING, INVALID_FORMAT, LOW_QUALITY }
59: 
60: @Serializable
61: enum class DecisionKind {
62:     COMPLETENESS, DUPLICATE, DAMAGE, ROUTING, PRIORITY, REVIEW_RESULT;
63: 
64:     /** Решения, которые оператор подтверждает или исправляет. */
65:     val isReviewable get() = this == DAMAGE || this == ROUTING || this == PRIORITY
66: }
67: 
68: @Serializable
69: enum class DecisionSource { SYSTEM, OPERATOR }
70: 
71: @Serializable
72: enum class DecisionAction { SET, CONFIRM, OVERRIDE }
73: 
74: /** EXACT — тот же файл байт в байт, SIMILAR — тот же снимок, пересжатый или уменьшенный. */
75: @Serializable
76: enum class MatchType { EXACT, SIMILAR }
77: 
78: /** Виды повреждений, которые различает модель. */
79: @Serializable
80: enum class DamageType { SCRATCH, DENT, BROKEN_GLASS, BUMPER_DAMAGE, HEADLIGHT_DAMAGE }
81: 
82: @Serializable
83: enum class CommentVisibility { INTERNAL, CLIENT }
84: 
85: @Serializable
86: enum class OperatorAvailability { ONLINE, BREAK, OFFLINE }
````

## File: core/build.gradle.kts
````kotlin
 1: plugins {
 2:     alias(libs.plugins.kotlinMultiplatform)
 3:     alias(libs.plugins.kotlinSerialization)
 4: }
 5: 
 6: import org.jetbrains.kotlin.gradle.ExperimentalWasmDsl
 7: 
 8: // Общие модели запросов/ответов: сервер (jvm), веб оператора (wasmJs, js), приложение (jvm-вариант для Android, iOS).
 9: // Android-таргета нет — Android-приложение использует jvm-вариант, поэтому Android SDK бэкенду не нужен.
10: kotlin {
11:     jvm()
12:     js { browser() }
13:     @OptIn(ExperimentalWasmDsl::class)
14:     wasmJs { browser() }
15:     iosArm64()
16:     iosSimulatorArm64()
17: 
18:     sourceSets {
19:         commonMain.dependencies {
20:             api(libs.kotlinx.serializationJson)
21:         }
22:         commonTest.dependencies {
23:             implementation(libs.kotlin.test)
24:         }
25:     }
26: }
````

## File: docs/ADMIN_DASHBOARD.md
````markdown
 1: # Администрирование — шаг 8
 2: 
 3: GET /api/operator/dashboard требует JWT веб-канала с ролью ADMIN. Обычному оператору — 403; без входа или с мобильным JWT — 401. Ответ 200: DashboardDto из core/api/operator/Dashboard.kt. Путь задан в OperatorApi.DASHBOARD.
 4: 
 5: ## Содержимое
 6: 
 7: - generatedAt: время формирования, ISO 8601.
 8: - queues: directionCode, queued, queuedUrgent (приоритет 3), overdue, oldestQueuedAt, overloadWarning. Учитывается только QUEUED; срок определяется SLA текущего статуса и status_changed_at. Направления без очереди возвращаются с нулями и oldestQueuedAt=null.
 9: - operators: существующий OperatorDto — активные сотрудники OPERATOR, смена, направления, activeClaims (ASSIGNED/IN_REVIEW) и maxActiveClaims. Неактивные пользователи и администраторы сюда не входят. При отсутствии индивидуального лимита используется assignment.defaultMaxActiveClaims.
10: - metrics: показатели за всё время по обращениям с submitted_at. Время — в секундах, доля — от 0 до 1. Периодический фильтр в этот этап не входит.
11: - overloadWarning: есть хотя бы одно перегруженное направление.
12: - recommendations: code, directionCode, message. Это подсказки; dashboard не меняет приоритеты, сотрудников и статусы.
13: - queuedThreshold / overdueThreshold: применённые пороги.
14: 
15: ## Формулы
16: 
17: submittedClaims — число отправленных обращений, включая отменённые. Черновики без submitted_at исключены.
18: 
19: averageFirstAssignmentSeconds — среднее время от submitted_at до первого ASSIGNED в истории после отправки. Повторное назначение не сдвигает начало. assignedSamples — число обращений с такой записью. Старые записи без истории назначения исключены из среднего.
20: 
21: averageCompletionSeconds — среднее closed_at − submitted_at для текущих COMPLETED, с корректными датами. Отменённые и повторно открытые обращения исключены. completedSamples — размер выборки. Паузы ожидания материалов входят в общее время.
22: 
23: needsInfoClaims — количество отправленных обращений, которые хотя бы однажды были в NEEDS_INFO. Повторные запросы не удваивают число. needsInfoShare = needsInfoClaims / submittedClaims.
24: 
25: При пустой выборке средние и доля равны null, счётчики — 0. Все части ответа читаются в одной read-only транзакции REPEATABLE READ.
26: 
27: ## Перегрузка и рекомендации
28: 
29: application.yaml: dashboard.queuedThreshold=20, dashboard.overdueThreshold=5. Оба значения должны быть положительными. Направление перегружено при queued >= queuedThreshold ИЛИ overdue >= overdueThreshold.
30: 
31: - REVIEW_OVERDUE: проверить просроченные обращения перегруженного направления.
32: - ASSIGN_AVAILABLE: есть ONLINE-оператор нужного направления ниже своего лимита — проверить назначение.
33: - ADD_CAPACITY: свободных подходящих сотрудников на смене нет — подключить специалиста направления.
34: 
35: Рекомендации по разным направлениям не резервируют места и не суммируют общую свободную ёмкость: один оператор может иметь несколько специализаций. Данные являются снимком на момент запроса.
36: 
37: ## Архитектура и запуск
38: 
39: Пакет dashboard: DashboardRoutes → DashboardService → DashboardQueries; DashboardRules отвечает за предупреждения и рекомендации, DashboardConfig — за пороги. Очереди читаются из существующего queue_load. Операторы — через существующий OperatorRepository, чтобы совпадать с правилами назначения. Новых миграций и зависимостей нет.
40: 
41: Postman: папка «8. Администрирование» — вход администратора, затем dashboard. Используется отдельный adminToken. Тесты: DashboardTest и полный :server:test. Фронтенду нужно реализовать экран на основании DTO; собственный UI в этот шаг бэкенда не входит.
````

## File: docs/BACKEND_STRUCTURE.md
````markdown
  1: # Структура бэкенда «Т-Страхование: сопровождение страхового случая»
  2: 
  3: Состояние на 25.10.2026: готовы авторизация, черновики и отправка обращений, проверка комплектности,
  4: очередь и карточка оператора, загрузка файлов, фоновый анализ фото и маршрутизация после анализа,
  5: подтверждение и исправление решений системы оператором, назначение обращений (вручную и автоматически).
  6: Что дальше — в конце документа.
  7: 
  8: ## Стек
  9: 
 10: | Что | Чем |
 11: |---|---|
 12: | Сервер | Ktor 3 (Netty), Kotlin 2.4, JDK 21 |
 13: | База | PostgreSQL 16 (локально — `docker-compose.yml`) |
 14: | Миграции | Flyway, применяются сами при старте сервера |
 15: | Доступ к БД | Exposed (DSL) + HikariCP |
 16: | Авторизация | JWT (HS256): access 15 мин + одноразовый refresh |
 17: | Модели запросов/ответов | модуль `core`, общий с мобильным приложением (kotlinx.serialization) |
 18: | Тесты | Ktor test host + встроенный PostgreSQL (Docker не нужен) |
 19: 
 20: Два клиента: **мобильное приложение клиента** (`/api/mobile`, вход по телефону) и **веб оператора** (`/api/operator`, вход по email).
 21: 
 22: ## Модули репозитория
 23: 
 24: ```
 25: backend/             ← папка бэкенда в репозитории T-Insurance
 26: ├── server/            ← бэкенд (Ktor)
 27: ├── core/              ← общие DTO для сервера и клиентских приложений
 28: ├── docs/              ← документация (этот файл, ответы на вопросы, контракт ML)
 29: ├── .run/              ← конфигурации запуска IntelliJ: Server (dev-режим) и Server tests
 30: ├── postman/           ← коллекция Postman для ручной проверки API
 31: ├── docker-compose.yml ← PostgreSQL; сервер в контейнере — с профилем app
 32: ├── Dockerfile         ← образ сервера из собранного jar
 33: └── .env.example       ← переменные окружения (сам .env в git не попадает)
 34: ```
 35: 
 36: ## server: код
 37: 
 38: Пакет `ru.tinsurance.server`, путь `server/src/main/kotlin/…`. Каждый раздел делится по ролям:
 39: 
 40: | Слой | Что делает |
 41: |---|---|
 42: | `*Routes.kt` | только HTTP: разобрать запрос, вызвать сервис, отдать ответ |
 43: | `*Service.kt` | сценарий: что за чем вызвать в одной транзакции `db.tx { }` |
 44: | `*Repository.kt`, `*Queries.kt` | запросы Exposed; вызываются внутри транзакции |
 45: | `*Validator.kt`, `*Rules.kt` | проверки и правила |
 46: 
 47: ```
 48: Application.kt              точка входа: проверка конфигурации, БД, плагины, маршруты, фоновый воркер
 49: AppContainer.kt             создаёт все сервисы один раз (зависимости — через конструкторы)
 50: │
 51: ├── plugins/                Http.kt — JSON, CORS, лимиты, ошибки → HTTP; Routing.kt — /health и маршруты
 52: ├── common/                 Config.kt (чтение настроек), Errors.kt, Transactions.kt (db.tx), Formats.kt, AppMode.kt
 53: ├── db/                     Database.kt (пул, Flyway) и таблицы Exposed по разделам:
 54: │                           ReferenceTables, UserTables, ClaimTables, FileTables, JobTables, Views
 55: ├── users/                  UserRepository — пользователи, имена пачкой для карточек
 56: │
 57: ├── auth/
 58: │   ├── AuthService.kt      вход, обновление и отзыв токенов, защита от перебора
 59: │   ├── AuthRoutes.kt       /auth/login, /auth/refresh, /auth/logout — одна функция для обоих каналов
 60: │   ├── SessionRepository.kt, DeviceRepository.kt
 61: │   ├── Tokens.kt           JWT, refresh-токены, bcrypt
 62: │   ├── Security.kt         провайдеры AUTH_MOBILE / AUTH_OPERATOR, лимит частоты /auth
 63: │   └── LoginThrottle.kt    блокировка логина после неудачных попыток
 64: │
 65: ├── claims/                 логика обращений, общая для API и воркера
 66: │   ├── ClaimRepository.kt  обращение клиента, создание черновика, изменение полей
 67: │   ├── ClaimInput.kt       поля от клиента (общие для создания и изменения), JSON изменений для журнала
 68: │   ├── ClaimInputValidator.kt  размеры, участники, доп. сведения, дата события
 69: │   ├── ClaimUpdater.kt     изменение обращения (в черновике — всё, по запросу — только запрошенное)
 70: │   ├── ClaimSubmission.kt  отправка: комплектность → NEEDS_INFO или IN_ANALYSIS
 71: │   ├── ClaimIntake.kt      решение о комплектности, запрос материалов, переход к анализу
 72: │   ├── ClaimStatusService.kt  смена статуса + история (единственное место, где меняется статус)
 73: │   ├── ClaimTransitions.kt граф разрешённых переходов
 74: │   ├── ClaimDecisionWriter.kt  решения системы в claim_decisions (история не перезаписывается)
 75: │   ├── CompletenessChecker.kt, CompletenessResult.kt, ClaimRules.kt  что нужно по типу события и чего не хватает
 76: │   ├── ParticipantRepository.kt, PolicyRepository.kt, InfoRequestRepository.kt, DirectionRepository.kt
 77: │   ├── AuditWriter.kt      журнал действий (audit_log) — одна точка записи
 78: │   └── Actor.kt, ClaimsConfig.kt
 79: │
 80: ├── mobile/                 API клиента: MobileRoutes, MobileClaimService, MobileClaimQueries (список, карточка, таймлайн)
 81: ├── operator/               API оператора: OperatorRoutes, OperatorClaimService,
 82: │                           QueueFilter (разбор фильтров), QueueRepository, ClaimCardQueries,
 83: │                           DecisionReviewService (подтвердить / исправить решение), DecisionOverride (новое значение
 84: │                           и его применение к обращению), ClaimWorkAccess (кто из сотрудников может менять обращение)
 85: │
 86: ├── assignment/             назначение обращений операторам
 87: │   ├── AssignmentService.kt  смена (ONLINE/BREAK/OFFLINE), «Взять в работу», начать рассмотрение, вернуть в очередь,
 88: │   │                       назначение и переназначение администратором
 89: │   ├── AutoAssigner.kt     автоназначение: прежний оператор или наименее загруженный на смене; SKIP LOCKED
 90: │   ├── ClaimAssigner.kt    назначить / переназначить / снять — с историей и журналом
 91: │   ├── OperatorRepository.kt  операторы, направления, нагрузка (блокировка строки оператора)
 92: │   └── AssignmentRoutes.kt, AssignmentConfig.kt
 93: │
 94: ├── files/
 95: │   ├── UploadService.kt    сценарий загрузки: проверки → содержимое → сохранение
 96: │   ├── UploadRules.kt      когда можно добавлять и заменять файлы
 97: │   ├── UploadRecorder.kt   запись принятого / отклонённого / дубля, постановка фото на анализ
 98: │   ├── DuplicateFinder.kt  тот же снимок в другом обращении (SHA-256 или перцептивный хэш)
 99: │   ├── FileAccessService.kt  отдача содержимого клиенту и оператору
100: │   ├── FileRepository.kt   запросы к claim_files
101: │   ├── FileInspector.kt, ImageMetadata.kt  проверка JPEG/PNG/PDF, удаление EXIF/GPS, dHash
102: │   ├── MultipartUpload.kt  multipart во временный файл, безопасная отдача файла
103: │   └── FileStorage.kt, FilesConfig.kt, UploadModels.kt, Rejections.kt
104: │
105: ├── jobs/                   JobQueue (background_jobs, SKIP LOCKED, повторы), JobWorker (цикл, параллельность)
106: ├── analysis/               ImageAnalyzer, HttpImageAnalyzer (ML), LocalImageAnalyzer (без ML), AnalyzeImageHandler,
107: │                           ImageAnalysisRepository, AnalysisConfig, MlResponse, QualityHints
108: ├── routing/                RoutingRules (чистые правила), RouteClaimHandler (задача ROUTE_CLAIM),
109: │                           RoutingDecisionWriter (решения и постановка в очередь), RoutingConfig
110: └── demo/                   DemoData, DemoSettings — вымышленные данные для пустой БД
111: ```
112: 
113: ### Как проходит запрос
114: 
115: ```
116: HTTP → plugins/Http (лимит размера, JSON) → auth (JWT, канал) → *Routes → *Service → db.tx { Exposed } → PostgreSQL
117:                                                          ошибка ↘ ApiException → понятный JSON {error, message}
118: ```
119: 
120: - **Маршруты** только читают параметры и вызывают сервис.
121: - **Сервисы** проверяют права и бизнес-правила и работают с БД в транзакции `db.tx { }`.
122: - **Доступ к чужим данным:** клиентские запросы всегда фильтруются по `clientId` из токена. Чужое обращение даёт 404, а не 403, чтобы не раскрывать, что такой id существует.
123: - **Ошибки БД** клиенту отдаются общими сообщениями, подробности пишутся только в лог.
124: - **Токен после выхода:** на каждый запрос проверяется, что сессия токена не отозвана и пользователь активен. Поэтому выход и блокировка действуют сразу, а не через 15 минут.
125: 
126: ### Конфигурация — `server/src/main/resources/application.yaml`
127: 
128: | Раздел | Что настраивает | Переменные окружения |
129: |---|---|---|
130: | `app.mode` | dev / prod (пусто → dev при запуске из IDE/gradle, иначе prod) | `APP_MODE` |
131: | `app.timeZone` | пояс для фильтров очереди «с даты по дату», если веб не передал `tz` | `APP_TIME_ZONE` |
132: | `db.*` | подключение к PostgreSQL | `DB_URL`, `DB_USER`, `DB_PASSWORD` |
133: | `jwt.*` | секрет и сроки жизни токенов | `JWT_SECRET` (в prod обязателен, 32+ символа) |
134: | `demo.*` | заливка демо-данных | `DEMO_SEED`, `DEMO_PASSWORD` |
135: | `storage.provider` | локальное хранилище или S3 | `STORAGE_PROVIDER` |
136: | `storage.s3.*` | параметры закрытого бакета | см. [S3_STORAGE.md](S3_STORAGE.md) |
137: | `storage.localDir` | папка с файлами (по умолчанию `~/.tstrah/files`) | `STORAGE_DIR` |
138: | `files.*` | лимиты: 15 файлов и 100 МБ на обращение, 50 Мп на фото; одновременная обработка загрузок; порог похожести фото | — |
139: | `security.*` | лимиты входа и размер JSON-запроса | — |
140: | `analysis.*` | адрес ML-сервиса, таймаут, паузы повторов, сколько ждать анализ | `ML_URL` |
141: | `routing.confidenceThreshold` | порог уверенности модели (0.65) | — |
142: | `jobs.*` | фоновый воркер: включён ли, опрос, параллельность, lease | — |
143: | `assignment.*` | автоназначение и лимит обращений в работе по умолчанию (5) | — |
144: | `claims.infoRequestDueDays` | срок ответа на запрос материалов (7 дней) | — |
145: | `cors.allowedHosts` | откуда разрешены запросы веба оператора | — |
146: 
147: ## core: общие модели
148: 
149: `core/src/commonMain/kotlin/ru/tinsurance/api/` — всё, что ходит по сети, общее для сервера, приложения клиента и веба оператора:
150: 
151: | Файл | Что внутри |
152: |---|---|
153: | `ApiPaths.kt` | адреса эндпоинтов `MobileApi.*`, `OperatorApi.*`; параметры: `MobileApi.CLAIM.path("id" to 42)` |
154: | `Enums.kt` | статусы и коды: `ClaimStatus`, `FileStatus`, `AnalysisStatus`, `InfoRequestStatus`, `MaterialIssue`, `DecisionKind`… — совпадают с кодами в БД |
155: | `Common.kt` | `ErrorResponse`, `Page<T>` |
156: | `Auth.kt` | вход, токены, `UserDto` |
157: | `Claims.kt` | общие для обоих клиентов: полис, участники, файлы, запросы материалов |
158: | `mobile/` | черновик, карточка клиента, список, таймлайн, комплектность, форма по типу события |
159: | `operator/` | очередь, карточка оператора, решения, история, анализ фото |
160: 
161: `core` собирается под JVM (сервер и Android-приложение), JS и Wasm (веб оператора на Compose), iOS — без Android SDK.
162: Первая синхронизация в IDEA скачивает компилятор Kotlin/Native (один раз).
163: 
164: Сервер регистрирует маршруты теми же константами из `ApiPaths`, поэтому адрес на клиенте и сервере не разойдётся. Фронтенд из папки `frontend/` подключит модуль так: `includeBuild("../backend")` и зависимость от `core`. Если добавляешь поле в DTO, давай ему значение по умолчанию — тогда старая версия приложения не сломается.
165: 
166: ## База данных
167: 
168: Миграции лежат в `server/src/main/resources/db/migration`:
169: 
170: | Версия | Что делает |
171: |---|---|
172: | V1 | Базовая схема: пользователи, полисы, обращения, файлы, история, аудит, задачи |
173: | V2 | Справочники: статусы, переходы, типы событий и документов, направления |
174: | V3 | Разделение на мобильного клиента и веб оператора: сессии, устройства, запросы материалов, представления |
175: | V4 | Приведение к ответам на вопросы: видимость статусов клиенту, SLA, правила полей и документов по типу события, решения по маршрутизации |
176: | V5 | Отдельный комментарий для клиента в истории статусов (внутренняя причина клиенту не показывается) |
177: | V6 | Удалено неиспользуемое представление `claim_client_timeline` |
178: | V7 | Статус файла `DELETED` (удаление из черновика); `dedup_key` фоновых задач уникален только среди активных |
179: 
180: **Применённую миграцию не редактировать никогда.** Любое изменение схемы делается новым файлом `V8__…sql`, `V9__…sql`. Затем нужно обновить таблицы в `db/` и номер версии в `ApplicationTest`.
181: 
182: ### Таблицы
183: 
184: | Группа | Таблицы |
185: |---|---|
186: | Справочники | `claim_statuses`, `status_transitions`, `event_types`, `event_type_fields`, `document_types`, `required_documents`, `directions` |
187: | Люди и доступ | `users` (роль CLIENT / OPERATOR / ADMIN), `operator_directions`, `auth_sessions` (refresh-токены, хранится хэш), `user_devices` |
188: | Обращения | `policies`, `claims`, `claim_participants`, `claim_status_history`, `claim_comments` |
189: | Материалы | `claim_files`, `image_analyses`, `info_requests`, `info_request_items` |
190: | Маршрутизация | `claim_decisions` (только добавление записей: SET / CONFIRM / OVERRIDE) |
191: | Служебные | `audit_log`, `notifications`, `background_jobs` |
192: 
193: - **Представления (view):** `client_claim_list`, `operator_claim_list`, `operator_load`, `queue_load`.
194: - **Триггеры:**
195:   - `claims_before_update` не даёт выполнить переход статуса, которого нет в `status_transitions`;
196:   - `status_history_check_actor` проверяет, что переход делает разрешённая роль.
197: 
198: ### Статусы обращения
199: 
200: ```
201: DRAFT ──client──▶ SUBMITTED ──system──▶ IN_ANALYSIS ──system──▶ QUEUED ──▶ ASSIGNED ──operator──▶ IN_REVIEW ──operator──▶ COMPLETED
202:   │                  │                      │                     ▲   ◀──────────┘                │
203:   │                  └──system──▶ NEEDS_INFO ◀──system──┘          └──────────────── operator ─────┤
204:   │                                  │  ▲───────────────────────── operator ──────────────────────┘
205:   │                                  └──client──▶ SUBMITTED
206:   └──client──▶ CANCELLED ◀── закрытие без обработки (сотрудник — только с причиной)
207: ```
208: 
209: Граф хранится в двух местах: в таблице `status_transitions` (V2, V4) и в `claims/ClaimTransitions.kt`. Тест `ClaimTransitionsTest` проверяет, что они совпадают, поэтому при изменении графа правь оба места. Статус меняется только через `ClaimStatusService.transition(...)`: он же пишет историю, проставляет время и проверяет обязательную причину.
210: 
211: **Система не принимает решение о выплате.** `COMPLETED` означает «рассмотрение завершено оператором», и итог ставит человек.
212: 
213: ## API
214: 
215: | Канал | Префикс | Вход |
216: |---|---|---|
217: | Мобильное приложение клиента | `/api/mobile` | телефон + пароль |
218: | Веб оператора | `/api/operator` | email + пароль |
219: | Служебное | `/health` | без авторизации, отдаёт версию схемы БД |
220: 
221: Полный список эндпоинтов — в [README.md](../README.md#backend-api), примеры запросов — в `postman/TStrah.postman_collection.json`.
222: 
223: Коды ответов, которые стоит обрабатывать на клиенте:
224: 
225: | Код | Когда |
226: |---|---|
227: | 400 | Ошибка в данных |
228: | 401 | Нет токена или он истёк — обнови через `/auth/refresh` |
229: | 404 | Не найдено или чужое |
230: | 409 | Недопустимый переход или конфликт |
231: | 413 | Слишком большой запрос или файл |
232: | 422 | Файл не принят; в ответе есть `rejectionReason` и `hint` |
233: | 429 | Слишком много попыток; смотри заголовок `Retry-After` |
234: 
235: ## Docker
236: 
237: Сервер в контейнер собирается из готового jar.
238: 
239: | Что сделать | Команда |
240: |---|---|
241: | Поднять только базу (сервер — из IntelliJ) | `docker compose up -d` |
242: | Собрать jar сервера | `./gradlew :server:buildFatJar` |
243: | Поднять базу и сервер в контейнере | `docker compose --profile app up -d --build` |
244: | Состояние контейнеров | `docker compose --profile app ps` |
245: | Логи сервера (Ctrl+C — выйти) | `docker compose logs -f server` |
246: | Логи базы | `docker compose logs -f postgres` |
247: | Пересобрать сервер после изменений в коде | `./gradlew :server:buildFatJar && docker compose --profile app up -d --build server` |
248: | Остановить сервер в контейнере (база работает) | `docker compose stop server` |
249: | Остановить всё (данные сохраняются) | `docker compose --profile app down` |
250: | Консоль SQL | `docker compose exec postgres psql -U tstrah -d tstrah` |
251: | Резервная копия базы | `docker compose exec postgres pg_dump -U tstrah tstrah > backup.sql` |
252: | **Удалить все данные** (база и файлы с нуля) | `docker compose --profile app down -v` |
253: 
254: - Сервер в контейнере по умолчанию работает в dev: демо-учётки, случайный JWT-секрет. Для показа задайте в `.env` `APP_MODE=prod` и `JWT_SECRET`.
255: - В режиме `local` контейнер хранит файлы в томе `files`. В режиме `s3` содержимое хранится в закрытом бакете.
256: - Сервер из IntelliJ и сервер в контейнере используют один порт 8080, поэтому запускайте что-то одно.
257: 
258: ## Тесты
259: 
260: Лежат в `server/src/test/kotlin/…`. Запуск: `./gradlew :server:test` (Docker не нужен; актуальный результат — в server/build/reports/tests/test).
261: 
262: | Файл | Что проверяет |
263: |---|---|
264: | `TestDatabase.kt`, `ApiTestSupport.kt` | Встроенный PostgreSQL, тестовый конфиг, вход демо-пользователями |
265: | `ApplicationTest` | Запуск, `/health`, версия схемы |
266: | `SchemaTest` | Ограничения и триггеры БД |
267: | `ClaimTransitionsTest` | Граф в коде совпадает с таблицей в БД |
268: | `AuthTest` | Вход, refresh, logout, разделение каналов |
269: | `MobileApiTest`, `OperatorApiTest` | Основные сценарии обоих API, недоступность чужих данных |
270: | `SubmitTest`, `AnswersAlignmentTest` | Комплектность, отправка, запрос материалов, правила из ответов на вопросы |
271: | `FilesTest` | Загрузка, отказы, удаление EXIF, дубли (точные и пересжатые копии), замена, лимиты, path traversal, доступ к фото, отклонённым анализом |
272: | `SecurityTest` | Режим prod, блокировка входа, rate limit, утечки ошибок БД, лимиты размеров |
273: | `JobWorkerTest` | Воркер на крайних случаях: сбой при завершении задачи, «зависшая» задача без попыток, повторная постановка по `dedup_key` |
274: | `ClaimFlowSupport.kt` | Общий сценарий «обращение прошло анализ»: поддельный ML-сервис, тестовые фото, запуск воркера |
275: | `AssignmentTest` | Шаг 5: два одновременных «Взять в работу» — успешен один, направление и лимит, начало рассмотрения и возврат в очередь, автоназначение после анализа и при выходе на смену, возврат к прежнему оператору, назначение администратором |
276: | `OperatorDecisionsTest` | Шаг 4: подтверждение и исправление решений, обязательная причина, права оператора и администратора, чистка старых сессий |
277: | `AnalysisTest` | Шаг 3 с поддельным ML-сервисом: уверенный результат → STANDARD, низкая уверенность → MANUAL_REVIEW, плохое фото → запрос переснять, ML недоступен → повторы и ручная проверка, «зависшие» задачи, локальная проверка качества, правила маршрутизации |
278: 
279: ## Документы
280: 
281: - `docs/OPEN_QUESTIONS.md` — ответы заказчика и где каждый реализован.
282: 
283: ## Что ещё не сделано
284: 
285: | Шаг | Что | Решения, принятые заранее |
286: |---|---|---|
287: | 10 | Нагрузочный профиль, сценарий демо | |
288: 
289: Таблицы для шагов 3–8 (`background_jobs`, `image_analyses`, `claim_decisions`, `notifications`) уже есть в схеме.
290: 
291: ### Подготовка к шагу 6 (feature/fix2)
292: 
293: - При замене файла лимиты считаются по итоговому комплекту; возможность замены перепроверяется под блокировкой обращения.
294: - Зависшая задача после исчерпания попыток возвращается для завершения через `giveUp`, без повторного вызова ML и увеличения счётчика. Файл получает `FAILED`, обращение может перейти на ручную проверку.
295: - В Postman добавлена отдельная папка удаления файла: после входа клиента задайте `draftClaimId` и `draftFileId` своего черновика. Без этих переменных запрос пропускается в Runner.
296: - Шаг 6 должен проверять выполнение каждого пункта ручного запроса оператора. Общей комплектности по типу события недостаточно: запрос конкретного нового снимка нельзя закрывать автоматически по старым принятым фото.
297: 
298: ### Шаг 6 реализован
299: 
300: `operator/actions/` содержит маршруты, сервис и валидатор действий оператора. В `claims/` добавлены
301: `ManualMaterialsRepository` и `ManualMaterialsChecker`: запись запросов отделена от проверки выполнения.
302: Запрос уточнений, REVIEW_RESULT, завершение и закрытие — [OPERATOR_ACTIONS.md](OPERATOR_ACTIONS.md).
303: `OperatorActionsTest` проверяет права, запросы фото/полей, сохранение запроса после плохого анализа,
304: историю итогов, одновременное завершение и освобождение места для следующего обращения.
305: 
306: ## Шаг 7: уведомления
307: 
308: Реализованы атомарное создание уведомлений при смене статуса, клиентский API и фоновая имитация PUSH/SMS. Подробности: [NOTIFICATIONS.md](NOTIFICATIONS.md).
309: 
310: ## Шаг 8: dashboard администратора
311: 
312: Реализованы API нагрузки, метрики обработки и рекомендации. [Описание](ADMIN_DASHBOARD.md).
313: 
314: ## OpenAPI и Swagger UI
315: 
316: `/swagger` — интерактивная документация, `/openapi.json` — контракт. [Инструкция](OPENAPI.md).
317: 
318: ### S3 реализовано
319: 
320: `FileStorageFactory` выбирает `LocalFileStorage` или `S3FileStorage` по конфигурации. См. [S3_STORAGE.md](S3_STORAGE.md).
````

## File: docs/DOC_CHANGES.md
````markdown
  1: # Правки в «Документация и ТЗ» и «Детализация требований» — только бэкенд
  2: 
  3: Сверено с кодом на 17.10.2026 (миграции V1–V5, `server`, `core/api`). Разделы про интерфейсы (4, 5) и ML-модель — не здесь.
  4: Решено командой 17.10: клиент — приложение, оператор — веб, оба на Kotlin Multiplatform; бэкенд под это уже готов.
  5: 
  6: Формат: **было** — дословно из документа, **стало** — на что заменить.
  7: 
  8: Пометки в столбце «Стало»:
  9: - «сделано» — так уже работает бэкенд;
 10: - «этап N» — запланировано (план — в `docs/BACKEND_STRUCTURE.md`).
 11: 
 12: ---
 13: 
 14: ## 0. Решить командой до правок
 15: 
 16: | # | Вопрос | Что в документах | Что в бэкенде | Рекомендация |
 17: |---|---|---|---|---|
 18: | 1 | Формат ошибок | RFC 7807 (`type`, `title`, `status`, `detail`, `instance`) | `{"error": "КОД", "message": "текст"}` + HTTP-статус | Либо исправить документ (ниже), либо перевести бэкенд на RFC 7807 — это доработка примерно на час, коды ошибок сохранятся в `type`. Решить до того, как фронтенд начнёт разбирать ошибки |
 19: | 2 | Идентификаторы | UUID v4 для всех сущностей | Числовые `bigint`, номер обращения `TS-0000001` | Оставить числа. Защита от подстановки чужого id — проверка владельца (чужое → 404), а не случайный id. Переход на UUID — смена всей схемы без пользы |
 20: 
 21: ---
 22: 
 23: ## Документ 1. «ДОКУМЕНТАЦИЯ И ТЗ»
 24: 
 25: ### 1.2 Границы системы
 26: 
 27: | Было | Стало |
 28: |---|---|
 29: | Загрузка и валидация файлов (JPEG, PNG, PDF) | Загрузка и проверка файлов по содержимому (JPEG, PNG, PDF), удаление метаданных EXIF/геолокации, поиск дублей (SHA-256 и перцептивный хэш) |
 30: | Уведомления клиенту (in-app, email-имитация) | Уведомления клиенту: центр уведомлений в приложении (in-app) + имитация SMS / email / push |
 31: | Обезличивание лиц/номеров (опционально) | Автоматическое обезличивание лиц/номеров в системе. Демо-изображения обезличиваются заранее (п. 6.6) |
 32: 
 33: ### 1.3 Участники и роли
 34: 
 35: | Было | Стало |
 36: |---|---|
 37: | Администратор: … управление справочниками, просмотр метрик | Администратор: Все действия оператора + переназначение, изменение приоритета, исправление ошибочного статуса (только с причиной), повторное открытие, просмотр метрик. Справочники (типы случаев, поля, документы) меняются миграциями БД, в интерфейсе не редактируются |
 38: | Система: Проверка формата/комплектности, постановка в очередь, ML-анализ, повтор задач, отправка уведомлений | Система: Проверка формата файлов при загрузке, проверка комплектности при отправке, ML-анализ в фоне, маршрутизация, автоназначение оператора, контроль сроков в статусах, повтор задач, уведомления |
 39: 
 40: ### 1.4 Типы страховых случаев
 41: 
 42: | Было | Стало |
 43: |---|---|
 44: | Базовый тип (обязательный): Повреждение автомобиля в результате ДТП. | Базовый тип (обязательный): Повреждение автомобиля в результате ДТП (`CAR_ACCIDENT`). Дополнительно реализованы: повреждение автомобиля без ДТП (`CAR_DAMAGE`), повреждение стекла (`CAR_GLASS`) |
 45: | …через справочник правил (тип случая → набор обязательных полей + перечень документов + маршрут обработки) | …через справочники: `event_types` (типы), `event_type_fields` (обязательные и дополнительные поля), `required_documents` (документы и минимальное количество). Маршрут — правила маршрутизации (этап 4). Форма для клиента строится по `GET /api/mobile/event-types` |
 46: 
 47: ### 1.5 Архитектурный контекст (схема)
 48: 
 49: | Было | Стало |
 50: |---|---|
 51: | API Gateway / BFF │ Аутентификация (JWT), маршрутизация | *(блок убрать)* Отдельного шлюза нет: JWT проверяет сам сервер. Два канала: `/api/mobile` — клиент, `/api/operator` — оператор и администратор |
 52: | Main Service (Java/.NET/Go) - Presentation - Domain - Repository | Main Service (Kotlin + Ktor 3): Routes → Services → Exposed (доступ к БД) |
 53: | Notification Svc (NodeMailer/Mock) - Email mock - In-app notif. | Уведомления — модуль основного сервиса: запись создаётся в той же транзакции, что смена статуса; доставку (имитация SMS/email/push) выполняет фоновый воркер (этап 7) |
 54: | ML Image Service (Python) | ML Image Service (Python). Вызывается фоновым воркером по HTTP (контракт — `docs/ML_CONTRACT.md`) |
 55: | Message Queue (RabbitMQ / Kafka / Redis Streams) │ Очередь обращений │ ML-задачи │ Уведомления │ Retry-задачи | Очередь фоновых задач — таблица `background_jobs` в PostgreSQL: выборка `FOR UPDATE SKIP LOCKED`, повторы с паузой. Задача создаётся в одной транзакции с файлом или обращением и поэтому не теряется (AC-05). Для 5–10 обращений в минуту брокер не нужен |
 56: | База данных (PostgreSQL) │ Object Storage (S3) │ claims, documents, users, audit_log │ Файлы вложений | PostgreSQL 16 │ Файлы — на диске сервера (интерфейс `FileStorage`), S3-совместимое хранилище — этап 9 |
 57: 
 58: ### 1.5 Стек технологий
 59: 
 60: | Было | Стало |
 61: |---|---|
 62: | Backend: Java (Spring Boot) или .NET 8, или Go | Backend: Kotlin 2.4 + Ktor 3 (JDK 21), Exposed, Flyway (миграции), HikariCP |
 63: | База данных: PostgreSQL 15+ | База данных: PostgreSQL 16 |
 64: | Object Storage: MinIO (S3-совместимое) | Хранилище файлов: диск сервера; S3-совместимое — этап 9. Образ MinIO из Docker Hub скачать не удалось, поэтому выбрать другое S3-совместимое хранилище |
 65: | Очередь: RabbitMQ или Redis Streams | Очередь: таблица `background_jobs` в PostgreSQL |
 66: | Нотификации: NodeMailer (mock-режим) / In-app | Уведомления: in-app (таблица `notifications`) + имитация SMS / email / push |
 67: 
 68: ### 2.1 Состав команды
 69: 
 70: | Было | Стало |
 71: |---|---|
 72: | Backend-разработчик: Main Service (API, Domain, Repository), Message Queue интеграция, Notification Service, Object Storage интеграция, seed тестовых данных | Backend-разработчик: Main Service (API, сервисы, доступ к БД), очередь фоновых задач в PostgreSQL и воркер, модуль уведомлений, хранилище файлов, демо-данные, Docker Compose |
 73: 
 74: ### 2.2.3 Backend-разработчик (таблица модулей)
 75: 
 76: | Было (модуль — задача) | Стало |
 77: |---|---|
 78: | REST API — Claims: CRUD обращений, статусные переходы, валидация по типу случая | Черновик, редактирование, отправка, проверка комплектности (`GET …/completeness`), правила формы по типу (`GET /event-types`) — **сделано**. Действия оператора со статусами — этап 6 |
 79: | REST API — Documents: Загрузка файлов, хранение в S3, проверка формата/размера, checksum дублей | Загрузка, проверка по содержимому, удаление EXIF, дубли (SHA-256 + перцептивный хэш), замена отклонённого файла, хранение на диске — **сделано**. S3 — этап 9 |
 80: | REST API — Queue: Список с фильтрами, захват (lock), освобождение, переназначение | Список с фильтрами — **сделано**. Автоназначение, «Взять в работу», освобождение, переназначение — этап 5 |
 81: | REST API — Audit: Запись и чтение журнала изменений | Запись в `claim_status_history`, `audit_log`, `claim_decisions` — **сделано**. Чтение: история и решения в карточке оператора — **сделано**, отдельный `GET …/audit` — этап 6 |
 82: | REST API — Notifications: Формирование и хранение in-app уведомлений, mock email | Этап 7 |
 83: | Конечный автомат (enforcement): Проверка допустимости перехода на уровне Domain-сервиса | Проверка в `ClaimStatusService` и триггером БД (двойная защита) — **сделано** |
 84: | Message Queue — ML-задачи: Публикация задачи после загрузки файла, обработка результата, retry с backoff | Задача `ANALYZE_IMAGE` ставится при загрузке фото — **сделано**. Воркер, обработка результата, повторы — этап 3 |
 85: | Message Queue — уведомления: Асинхронная отправка нотификаций | Фоновая доставка уведомлений через `background_jobs` — этап 7 |
 86: | Object Storage интеграция: Загрузка/скачивание через presigned URL (TTL 15 мин) | Скачивание через API с проверкой прав (`GET …/files/{fileId}/content`, без кэширования) — **сделано**. Presigned URL — при переходе на S3 (этап 9) |
 87: | Справочники / Seed: Типы случаев, правила, тестовые договоры и пользователи | **Сделано**: справочники в миграциях; вымышленные демо-данные — 3 клиента, 2 оператора, администратор, 6 обращений (только в режиме dev) |
 88: | Тайм-ауты в статусах: Хранение status_entered_at, подсветка просроченных на уровне API | **Сделано**: `status_changed_at` + срок статуса `claim_statuses.sla_hours`; в API — `dueAt`, `isOverdue`, фильтр `overdue=true` |
 89: | *(строки нет — добавить)* | Авторизация: вход по телефону (клиент) и email (оператор), JWT + одноразовый refresh-токен, отзыв сессии при выходе, защита от перебора паролей — P0, **сделано** |
 90: 
 91: ### 2.3 Критический путь
 92: 
 93: | Было | Стало |
 94: |---|---|
 95: | [SA/ML] OpenAPI-контракт ├──► [BE] Реализация endpoints | [BE] Реализация endpoints + общие модели (`core/api`) + коллекция Postman ├──► [BE] OpenAPI-описание из кода (этап 9) ├──► [FE] |
 96: | [SA/ML] ML Image Service (API-контракт: POST /analyze) └──► [BE] Message Queue → ML-задача → получение результата | [SA/ML] ML Image Service (контракт — `docs/ML_CONTRACT.md`, `POST /v1/analyze`) └──► [BE] фоновый воркер (`background_jobs`) → ML-задача → результат в `image_analyses` |
 97: 
 98: ---
 99: 
100: ## Документ 2. «ДЕТАЛИЗАЦИЯ ТРЕБОВАНИЙ»
101: 
102: ### 3.1 Общие принципы
103: 
104: | Параметр | Было | Стало |
105: |---|---|---|
106: | Архитектурный стиль | Layered (Presentation → Domain → Repository) | Layered: Routes → Services → Exposed (таблицы БД) |
107: | Протокол | REST over HTTPS, JSON | REST, JSON. HTTPS — на прокси при развёртывании (локально HTTP) |
108: | Аутентификация | JWT Bearer; тестовые пользователи создаются через seed | JWT Bearer (HS256); у клиента и оператора разные аудитории токена. Access — 15 мин, refresh — одноразовый, меняется при каждом обновлении. Тестовые пользователи — seed в режиме dev |
109: | Авторизация | Role-based: CLIENT / OPERATOR / ADMIN; проверка на каждый endpoint | Role-based: CLIENT / OPERATOR / ADMIN; проверка на каждый endpoint. Клиент видит только свои обращения: чужое → 404 |
110: | Идентификаторы | UUID v4 для всех сущностей | Числовые id; номер обращения `TS-0000001`. UUID — только для `clientRequestId` (защита от повторной отправки) и имён файлов в хранилище |
111: | Временны́е метки | ISO 8601 UTC во всех полях | ISO 8601 с часовым поясом (сервер отдаёт UTC). Фильтр очереди по датам принимает пояс оператора `tz` |
112: | Пагинация | cursor-based или offset/limit; поле total обязательно | offset/limit (limit 1–200, по умолчанию 50), поле `total` есть |
113: | Ошибки | RFC 7807 Problem Details: type, title, status, detail, instance | `{"error": "КОД", "message": "текст для пользователя"}` + HTTP-статус. Коды: `VALIDATION_ERROR`, `UNAUTHORIZED`, `NOT_FOUND`, `CONFLICT`, `ILLEGAL_TRANSITION`, `FILE_TOO_LARGE`, `FILES_LIMIT`, `TOO_MANY_ATTEMPTS`, `RULE_VIOLATION`… (или RFC 7807 — см. вопрос 0.1) |
114: 
115: ### 3.2.1 Перечень статусов — заменить таблицу целиком
116: 
117: Статусы и видимость клиенту — по ответам заказчика на вопросы 12 и 31–33.
118: 
119: | Статус | Код | Видим клиенту | Описание |
120: |---|---|---|---|
121: | Черновик | `DRAFT` | Да | Создано, не отправлено |
122: | Отправлено | `SUBMITTED` | Да | Клиент нажал «Отправить»; сразу проверяется комплектность |
123: | Проверяем материалы | `IN_ANALYSIS` (вместо `VALIDATION`) | Да | Комплект полный, идёт фоновый анализ фото |
124: | Нужны дополнительные материалы | `NEEDS_INFO` (вместо `PENDING_INFO`) | Да | Возвращено клиенту со списком, что добавить; срок — 7 дней |
125: | Ожидает рассмотрения | `QUEUED` | Нет | В очереди, оператор не назначен |
126: | Назначен специалист | `ASSIGNED` (новый) | Нет | Назначен оператор (автоназначение или «Взять в работу»), рассмотрение не начато |
127: | На рассмотрении | `IN_REVIEW` | Да | Оператор рассматривает |
128: | Рассмотрение завершено | `COMPLETED` (вместо `RESOLVED`) | Да | Оператор зафиксировал итог |
129: | Закрыто без рассмотрения | `CANCELLED` (вместо `CLOSED`) | Да | Отозвано клиентом или закрыто сотрудником с причиной |
130: 
131: ### 3.2.2 Допустимые переходы — заменить таблицу целиком
132: 
133: | Из | В | Инициатор | Условие |
134: |---|---|---|---|
135: | DRAFT | SUBMITTED | CLIENT | Клиент отправил черновик |
136: | DRAFT | CANCELLED | CLIENT | Клиент отозвал черновик |
137: | SUBMITTED | NEEDS_INFO | SYSTEM | Не хватает полей или документов, есть отклонённые файлы |
138: | SUBMITTED | IN_ANALYSIS | SYSTEM | Комплект полный |
139: | IN_ANALYSIS | NEEDS_INFO | SYSTEM | Анализ: фото непригодно — нужно переснять |
140: | IN_ANALYSIS | QUEUED | SYSTEM, ADMIN | Анализ завершён или истёк срок ожидания ML |
141: | NEEDS_INFO | SUBMITTED | CLIENT | Клиент добавил запрошенное и отправил повторно |
142: | QUEUED | ASSIGNED | SYSTEM, OPERATOR, ADMIN | Автоназначение / «Взять в работу» / назначение администратором |
143: | ASSIGNED | IN_REVIEW | OPERATOR | Оператор начал рассмотрение |
144: | ASSIGNED | QUEUED | OPERATOR, ADMIN | Отказ от обращения / снятие назначения |
145: | IN_REVIEW | NEEDS_INFO | OPERATOR | Запрос дополнительных материалов |
146: | IN_REVIEW | QUEUED | OPERATOR, ADMIN | Освобождение без завершения |
147: | IN_REVIEW | COMPLETED | OPERATOR | Завершение рассмотрения |
148: | NEEDS_INFO | CANCELLED | CLIENT, SYSTEM, OPERATOR, ADMIN | Клиент отозвал / истёк срок 7 дней / закрытие сотрудником |
149: | QUEUED, ASSIGNED, IN_REVIEW | CANCELLED | OPERATOR, ADMIN | Закрытие без рассмотрения (дубль, ошибка) |
150: | IN_ANALYSIS | CANCELLED | ADMIN | Закрытие без рассмотрения |
151: | NEEDS_INFO | QUEUED | ADMIN | Исправление ошибочного статуса |
152: | COMPLETED | IN_REVIEW | ADMIN | Повторное открытие |
153: | CANCELLED | QUEUED | ADMIN | Исправление ошибочного закрытия |
154: 
155: Причина обязательна для любого перехода администратора и для закрытия сотрудником или системой. Это проверяет БД.
156: 
157: | Было | Стало |
158: |---|---|
159: | Инвариант: … Попытка недопустимого перехода возвращает HTTP 409 с type: "claim/invalid-transition". | Инвариант: переходы, не перечисленные в таблице, запрещены. Проверку выполняют сервис и триггер БД. Недопустимый переход → HTTP 409, `"error": "ILLEGAL_TRANSITION"` |
160: 
161: ### 3.2.3 События журнала
162: 
163: | Было | Стало |
164: |---|---|
165: | При каждом переходе создаётся запись в audit_log | Переход статуса пишется в `claim_status_history`: `from_status`, `to_status`, `actor_type`, `actor_id`, `reason` (внутренняя причина), `client_comment` (текст для клиента), `visible_to_client`, `created_at`. Остальные изменения (поля обращения, файлы, назначение) — в `audit_log`. Решения системы и исправления оператора — в `claim_decisions` |
166: | "id": "uuid", "entity_id": "uuid", "actor_id": "uuid" | Числовые id |
167: | "action": "STATUS_TRANSITION" | Переходы — в `claim_status_history`; в `audit_log` действия `UPDATE`, `FILE_ADD`, `FILE_REPLACE`, `FILE_REJECTED`, `FILE_DUPLICATE`, `ASSIGN`… |
168: | "actor_role": "OPERATOR" | "actor_type": "OPERATOR" (значения: SYSTEM, CLIENT, OPERATOR, ADMIN) |
169: | "old_value": "QUEUED", "new_value": "IN_REVIEW" | `old_value` / `new_value` — JSON: изменённые поля со старыми и новыми значениями |
170: | comment обязателен при действиях: ML_OVERRIDE, PRIORITY_CHANGE, ROUTING_CHANGE, CLOSED, REOPENED | Причина обязательна (проверяет БД): у ручного исправления решения (`claim_decisions`, action `OVERRIDE` — ML, направление, приоритет), при закрытии сотрудником (`CANCELLED`), при любом переходе администратора (в т.ч. повторное открытие) |
171: 
172: ### 3.3.1 Claims API — заменить таблицу
173: 
174: | Метод | Endpoint | Роль | Описание | Готовность |
175: |---|---|---|---|---|
176: | GET | `/api/mobile/event-types` | CLIENT | Типы случаев: поля и документы для формы | сделано |
177: | GET | `/api/mobile/policies` | CLIENT | Договоры клиента | сделано |
178: | POST | `/api/mobile/claims` | CLIENT | Создать черновик | сделано |
179: | GET | `/api/mobile/claims` | CLIENT | Мои обращения | сделано |
180: | GET | `/api/mobile/claims/{id}` | CLIENT | Обращение (своё) | сделано |
181: | PATCH | `/api/mobile/claims/{id}` | CLIENT | Изменить: в DRAFT — любые поля, в NEEDS_INFO — только запрошенные | сделано |
182: | GET | `/api/mobile/claims/{id}/completeness` | CLIENT | Чего не хватает до отправки | сделано |
183: | POST | `/api/mobile/claims/{id}/submit` | CLIENT | Отправить (DRAFT или NEEDS_INFO → SUBMITTED) | сделано |
184: | GET | `/api/mobile/claims/{id}/timeline` | CLIENT | Временная шкала для клиента | сделано |
185: | GET | `/api/operator/queue` | OPERATOR, ADMIN | Очередь (п. 3.3.3) | сделано |
186: | GET | `/api/operator/claims/{id}` | OPERATOR, ADMIN | Карточка: данные, файлы с анализом, решения, история | сделано |
187: | POST | `/api/operator/claims/{id}/start-review`, `/request-info`, `/complete`, `/cancel`, `/reopen` | OPERATOR, ADMIN | Действия со статусом — у каждого своё тело и проверки | этап 6 |
188: | GET | `/api/operator/claims/{id}/audit` | OPERATOR, ADMIN | Полный журнал | этап 6 |
189: 
190: | Было | Стало |
191: |---|---|
192: | POST /api/v1/claims/{id}/transitions — Выполнить переход статуса | Общего endpoint переходов нет. Каждое действие — отдельный endpoint (строка «этап 6» выше): у запроса материалов свой список, у завершения — итог. Фронтенду не нужно знать граф переходов |
193: 
194: Тело `POST /api/mobile/claims` — заменить пример:
195: 
196: | Было | Стало |
197: |---|---|
198: | "incident_type_id": "uuid" | "eventType": "CAR_ACCIDENT" |
199: | "contract_id": "uuid" | "policyId": 1 |
200: | "incident_date": "2026-10-15", "incident_time": "14:30" | "eventAt": "2026-10-15T14:30:00+03:00" |
201: | "location": … | "eventLocation": … |
202: | "description": … | "description": … *(без изменений)* |
203: | "contact_channel": "EMAIL", "contact_value": "test@example.com" | "contactPhone": "+79001234567" *(если не указан — телефон клиента)* |
204: | "vehicle": { "plate", "make", "model", "year" } | *(убрать)* Сведения об автомобиле клиента берутся из договора (`policies.insured_object`) |
205: | "participants": [ { "role": "SECOND_PARTY", "name": …, "contact": … } ] | "participants": [ { "role": "OTHER_DRIVER", "fullName": …, "phone": …, "vehicle": {…}, "insurer": …, "note": … } ]; роли: `APPLICANT_DRIVER`, `OTHER_DRIVER`, `VICTIM`, `WITNESS` |
206: | *(нет)* | "details": { "circumstances": "…", "policeCalled": false } — дополнительные поля типа из `GET /event-types` |
207: | *(нет)* | "clientRequestId": "uuid" — повтор запроса при плохой сети не создаст второе обращение |
208: 
209: ### 3.3.2 Documents API
210: 
211: | Было | Стало |
212: |---|---|
213: | POST /api/v1/claims/{id}/documents — Загрузить файл (multipart/form-data) | `POST /api/mobile/claims/{id}/files` — multipart: `documentType`, `file`, необязательные `clientRequestId`, `replacesFileId`. Ответ: 201 принят / 200 дубль или повтор / 422 отклонён (`rejectionReason`, `hint`) / 413 — **сделано** |
214: | GET /api/v1/claims/{id}/documents — Список документов | Список файлов входит в `GET /api/mobile/claims/{id}` и в карточку оператора — **сделано** |
215: | GET …/documents/{doc_id}/download — OPERATOR, ADMIN — presigned URL | `GET /api/mobile/claims/{id}/files/{fileId}/content` (владелец) и `GET /api/operator/claims/{id}/files/{fileId}/content` (оператор) — файл отдаётся сервером с проверкой прав — **сделано** |
216: | DELETE …/documents/{doc_id} — CLIENT (только DRAFT/PENDING_INFO) | `DELETE /api/mobile/claims/{id}/files/{fileId}` — только в черновике (DRAFT): запись остаётся в журнале со статусом `DELETED`, содержимое удаляется. После отправки файл заменяют через `replacesFileId` — **сделано** |
217: | Максимальный размер файла: 15 MB | Размер — по типу документа (`document_types.max_size_bytes`): фото и извещение — 20 МБ, удостоверение и СТС — 10 МБ (или привести к 15 МБ — см. «Что поменять в бэкенде») |
218: | Максимум файлов на обращение: 20 — HTTP 422 | Максимум 15 файлов и 100 МБ на обращение — HTTP 409, `"error": "FILES_LIMIT"` |
219: | Файл читаем (не повреждён) — HTTP 422 | + изображение декодируется целиком, слишком большое по пикселям отклоняется, PDF со скриптами отклоняется — HTTP 422 с подсказкой |
220: | SHA-256 дубль в рамках того же обращения — HTTP 409 с type: "document/duplicate" | SHA-256 дубль в том же обращении — HTTP 200, файл со статусом `DUPLICATE` и ссылкой на оригинал. Повтор при плохой сети не должен выглядеть ошибкой. То же фото в другом обращении (в т.ч. пересжатое) — пометка для оператора |
221: | *(нет)* | Из фото удаляются EXIF и геолокация, ориентация снимка сохраняется |
222: | После успешного сохранения файла в S3 → публикация задачи ML_ANALYZE в очередь | После сохранения фото → задача `ANALYZE_IMAGE` в `background_jobs` (в той же транзакции). Загрузка не ждёт ML |
223: 
224: ### 3.3.3 Queue API
225: 
226: | Было | Стало |
227: |---|---|
228: | GET /api/v1/queue | `GET /api/operator/queue` — **сделано** |
229: | POST /api/v1/queue/{id}/acquire — Захватить обращение (оптимистичная блокировка) | `POST /api/operator/claims/{id}/take` («Взять в работу», QUEUED → ASSIGNED), `POST /api/operator/claims/{id}/start-review` (ASSIGNED → IN_REVIEW). Вместо «взять следующее» — автоназначение: оператор на смене (`PUT /api/operator/me/availability`) сразу получает обращения своего направления с учётом нагрузки — **сделано** |
230: | POST /api/v1/queue/{id}/release | `POST /api/operator/claims/{id}/release` `{"reason"}` — **сделано** |
231: | POST /api/v1/queue/{id}/reassign — ADMIN | `POST /api/operator/claims/{id}/assign` `{"operatorId","reason"}` — ADMIN: назначить из очереди или передать другому оператору; список операторов с нагрузкой — `GET /api/operator/operators` — **сделано** |
232: | priority — enum[] — NORMAL, HIGH, CRITICAL | `minPriority` — число 1–3 (1 обычный, 2 повышенный, 3 высокий) |
233: | incident_type — uuid | `eventType` — код (`CAR_ACCIDENT`) |
234: | assigned_to — uuid / me | `assigned=me` \| `none`, `assignedTo={id}` |
235: | created_from / created_to — date | `createdFrom` / `createdTo` — дата + `tz` (пояс оператора, например `Asia/Novosibirsk`) |
236: | overdue — boolean | `overdue=true` |
237: | q — string | `search` — номер обращения, номер договора или имя клиента |
238: | limit — 10–100, default 20 / cursor | `limit` 1–200, по умолчанию 50 / `offset` |
239: | *(нет)* | `status` (можно несколько), `direction` (`STANDARD` / `MANUAL_REVIEW`), `manualReview=true` |
240: | UPDATE claims SET assigned_to = …, locked_at = NOW() WHERE id = … AND assigned_to IS NULL AND status = 'QUEUED' — 0 rows → 409 "claim/already-acquired" | Строка обращения блокируется (`FOR UPDATE`), второй запрос видит, что обращение уже взято → 409 `"error": "CONFLICT"`; автоназначение берёт обращения с `FOR UPDATE SKIP LOCKED`. Тест на два одновременных запроса есть — **сделано** |
241: 
242: ### 3.3.4 ML Override API
243: 
244: | Было | Стало |
245: |---|---|
246: | POST /api/v1/claims/{id}/ml-result/override | `POST /api/operator/claims/{id}/decisions/override` и `/decisions/confirm` — **сделано** |
247: | Тело: "damage_type", "quality_acceptable", "comment" | Тело: `{"kind": "DAMAGE", "damageType": "DENT", "reason": "…"}`; так же исправляются направление (`"kind": "ROUTING", "direction"`) и приоритет (`"kind": "PRIORITY", "priority"`). `reason` обязателен. Подтверждение: `{"kind": "DAMAGE"}` без причины |
248: | Ответ включает original_result и override_result — оба сохраняются | Исходное решение системы не меняется. Исправление — новая запись в `claim_decisions` (action `OVERRIDE`, ссылка `supersedes_id` на исходную), результат модели остаётся в `image_analyses`. В карточке видны оба |
249: 
250: ### 3.3.5 Notifications API
251: 
252: | Было | Стало |
253: |---|---|
254: | GET /api/v1/notifications — CLIENT, OPERATOR, ADMIN | `GET /api/mobile/notifications` (клиент), `GET /api/operator/notifications` (сотрудники) — этап 7 |
255: | PATCH /api/v1/notifications/{id}/read | `POST …/notifications/{id}/read` — этап 7 |
256: | Триггеры: SUBMITTED, PENDING_INFO, QUEUED (после PENDING_INFO), IN_REVIEW, RESOLVED | Триггеры: `SUBMITTED`, `NEEDS_INFO`, повторная отправка после запроса («Получены дополнительные материалы»), `IN_REVIEW`, `COMPLETED`, `CANCELLED`. Клиент не видит `QUEUED`, поэтому уведомление «материалы получены» отправляется при повторной отправке |
257: | «По обращению №{number} требуются дополнительные материалы: {reason}» | …: `{client_comment}` — текст для клиента; внутренняя причина клиенту не показывается |
258: 
259: ### 3.4 Модель данных — заменить SQL ссылкой и таблицей соответствия
260: 
261: | Было | Стало |
262: |---|---|
263: | Весь блок SQL `CREATE TABLE …` | Схема — в миграциях `server/src/main/resources/db/migration` (V1–V5), описание — `docs/BACKEND_STRUCTURE.md`. Таблица соответствия — ниже |
264: 
265: | В документе | В бэкенде | Отличия |
266: |---|---|---|
267: | `users` (username) | `users` | Вход: клиент — по `phone`, сотрудники — по `email`. Есть `is_active`, `max_active_claims`, `availability` (для автоназначения) |
268: | `incident_types` (required_fields / required_doc_types / routing_rules — JSONB) | `event_types` + `event_type_fields` + `required_documents` + `document_types` | Правила — отдельными строками, а не JSON: проще проверять и менять |
269: | `contracts` | `policies` | `product` (OSAGO/KASKO/PROPERTY), `insured_object` — данные ТС |
270: | `claims` | `claims` | `claim_number` `TS-0000001`; `priority` 1–3; `direction_code` STANDARD / MANUAL_REVIEW; `assigned_operator_id`; `event_at` (дата и время одним полем); `event_details` JSONB; `contact_phone`; `status_changed_at` (= `status_entered_at`); `requires_manual_review`; `duplicate_of_claim_id`; `version` |
271: | *(нет)* | `claim_participants` | Участники события |
272: | `documents` | `claim_files` | + `status` (ACCEPTED / REJECTED / DUPLICATE / REPLACED), `rejection_reason`, `phash`, `analysis_status`, `replaced_by_file_id`, `duplicate_of_file_id`, `client_request_id` |
273: | `ml_results` (+ поля override_*) | `image_analyses` + `claim_decisions` | Результат модели не изменяется; исправления — отдельные записи в `claim_decisions` |
274: | `audit_log` | `audit_log` + `claim_status_history` | См. 3.2.3 |
275: | `notifications` (is_read) | `notifications` | `read_at`, `sent_at`, `channel` (IN_APP / PUSH / EMAIL / SMS) |
276: | *(нет)* | `info_requests`, `info_request_items` | Запрос материалов: что именно нужно (поле, документ, замена файла), подсказка, срок |
277: | *(нет)* | `auth_sessions`, `user_devices` | Сессии (хэш refresh-токена), устройства |
278: | *(нет)* | `background_jobs` | Очередь фоновых задач |
279: | *(нет)* | `claim_statuses`, `status_transitions`, `directions`, `operator_directions` | Справочники автомата и направлений |
280: 
281: ### 6. ML-модуль — со стороны бэкенда
282: 
283: | Было | Стало |
284: |---|---|
285: | 6.1: 1. Загрузка файла из S3 по storage_key | Бэкенд передаёт само изображение в запросе (multipart): ML-сервису не нужен доступ к хранилищу, работает и с диском, и с S3 |
286: | 6.2 Request: "document_id", "claim_id", "storage_key", "model_version" | `image` (файл), `requestId` (`ANALYZE_IMAGE:file:42`), `documentType`, `eventType`. Данные клиента в ML не передаются |
287: | 6.2: Response (422) — неприемлемое качество | Предложение бэкенда: плохое качество — 200 с `"acceptable": false` (это результат анализа, а не ошибка); 422 — изображение не удалось прочитать. Если ML оставит 422 с телом — бэкенд обработает и так |
288: | 6.4: Все фото OK, damage_confidence ≥ threshold → AUTO | → `STANDARD` (обычная очередь) |
289: | 6.4: quality_acceptable = false / документ отсутствует → ADDITIONAL_DOCS | → статус `NEEDS_INFO` с запросом материалов (отдельного направления нет) |
290: | 6.4: Порог уверенности threshold: настраиваемый параметр в конфигурации сервиса | …в конфигурации бэкенда (`routing.confidenceThreshold` в `application.yaml`), чтобы менять без новой версии модели |
291: | 6.5: Статус PENDING_RETRY / ML_FAILED | `claim_files.analysis_status`: `PENDING` (в т.ч. ожидание повтора) / `DONE` / `FAILED` |
292: 
293: ### 10.2 Безопасность
294: 
295: | Было | Стало |
296: |---|---|
297: | JWT (HS256 / RS256); время жизни access token — 1 час, refresh — 24 часа | JWT HS256; access — 15 мин; refresh одноразовый: телефон — 60 дней, веб оператора — 12 часов. После выхода, обновления пары или блокировки пользователя токен перестаёт действовать сразу |
298: | *(нет)* | Защита от перебора: 5 неудачных входов за 15 мин → блокировка логина на 5 мин (429); не больше 30 запросов в минуту к `/auth` с одного адреса |
299: | Доступ к файлам S3: Только через presigned URL (TTL 15 мин); прямого доступа нет | Файлы отдаёт сервер после проверки прав (`Cache-Control: no-store`, `nosniff`); прямого доступа к хранилищу нет |
300: | *(нет)* | Ограничения размера запроса: JSON — 256 КБ, загрузка — 21 МБ; секреты — только из переменных окружения, в prod без `JWT_SECRET` сервер не запускается; ошибки БД наружу не отдаются |
301: 
302: ### 11. Глоссарий
303: 
304: | Было | Стало |
305: |---|---|
306: | Маршрутизация … AUTO, MANUAL_REVIEW, ADDITIONAL_DOCS | Маршрутизация — автоматическое определение направления обработки: `STANDARD`, `MANUAL_REVIEW`; при нехватке материалов — запрос клиенту (`NEEDS_INFO`) |
307: | Presigned URL — Временная ссылка для прямого доступа к файлу в S3 … | *(оставить с пометкой «после перехода на S3, этап 9»)* |
308: | *(добавить)* | Перцептивный хэш — «отпечаток» изображения, который почти не меняется при пересжатии и уменьшении; по нему находится то же фото в другом обращении |
309: | *(добавить)* | Идемпотентность (`clientRequestId`) — повтор того же запроса не создаёт второй объект |
310: 
311: ---
312: 
313: ## Что в документах разумнее, чем у нас, — поменять бэкенд (не сделано, жду решения)
314: 
315: | Что | В документе | Сейчас в бэкенде | Предложение |
316: |---|---|---|---|
317: | Повторы ML | 10 с таймаут, 3 попытки, паузы 30 / 90 / 270 с | В черновике контракта — 15 с и 5 попыток | Принять как в документе (шаг 3). Черновик `ML_CONTRACT.md` уже приведён к этому |
318: | Классы повреждений | SCRATCH, DENT, BROKEN_GLASS, BUMPER_DAMAGE, HEADLIGHT_DAMAGE | Свой список в черновике контракта | Принять как в документе (это зона ML). Черновик уже приведён |
319: | Проблемы качества | BLURRY, LOW_LIGHT, OVEREXPOSED, LOW_RESOLUTION, NO_DAMAGE_VISIBLE | Свой список | Принять как в документе. Черновик уже приведён |
320: | Размер файла | 15 МБ | 20 МБ (10 МБ у удостоверения и СТС) | Решить командой: либо 15 МБ в бэкенде (новая миграция), либо 20 МБ в документе |
321: | Файлов на обращение | 20 | 15 | То же |
322: | Удаление документа | В DRAFT/PENDING_INFO | В черновике — удаление (пометка `DELETED`), после отправки — замена | Сделано; в документе уточнить: после отправки удаления нет, только замена по запросу |
323: | Формат ошибок | RFC 7807 | Свой | См. вопрос 0.2 |
````

## File: docs/ML_CONTRACT.md
````markdown
  1: # Контракт «бэкенд ↔ ML-сервис анализа фото» — черновик для согласования
  2: 
  3: Статус: **предложение бэкенда**, ждёт подтверждения ML-инженера. Всё, что помечено «❓», ML-инженер подтверждает или меняет.
  4: Классы, проблемы качества, формат ответа и повторы взяты из раздела 6 «Детализации требований». Отличия от документа
  5: предлагает бэкенд — они перечислены в конце.
  6: Без ML_URL бэкенд работает с локальной проверкой качества (размытость, яркость, разрешение по порогам 6.3); вид повреждения она не определяет, поэтому такие обращения идут на ручную проверку.
  7: 
  8: ## Как устроено
  9: 
 10: ```
 11: клиент загрузил фото → сервер проверил формат, сохранил → задача ANALYZE_IMAGE в очереди
 12:                                                               │
 13:                                     фоновый воркер бэкенда ───┘
 14:                                               │  POST /analyze (storage_key)
 15:                                               ▼
 16:                                          ML-сервис ── ответ JSON ──▶ image_analyses, claim_files.analysis_status
 17: ```
 18: 
 19: - ML-сервис вызывается только из фонового воркера, поэтому обращение не ждёт ответа модели (вопрос 51).
 20: - ML-сервис не знает ничего о клиенте: он получает только картинку и тип документа, без ФИО, телефона и номера полиса.
 21: - Если ML-сервис недоступен, воркер повторяет запрос, а потом отправляет обращение оператору с пометкой «анализ не завершён» (вопрос 22).
 22: 
 23: ## Запрос (реализовано в бэкенде, шаг 3)
 24: 
 25: `POST {ML_URL}/analyze`, `application/json` — как в разделе 6.2 документа:
 26: 
 27: ```json
 28: {
 29:   "document_id": "42",
 30:   "claim_id": "8",
 31:   "storage_key": "claims/8/0b1c…e9.jpg",
 32:   "model_version": "latest",
 33:   "document_type": "DAMAGE_PHOTO",
 34:   "event_type": "CAR_GLASS"
 35: }
 36: ```
 37: 
 38: - `document_id` и `claim_id` — числа в виде строк (в бэкенде id числовые, не UUID).
 39: - `document_type`, `event_type` — дополнительные поля, их можно не использовать.
 40: - **Как сервис читает файл.** В режиме `local` используйте общий том только на чтение: `/data/files/{storage_key}`. В режиме `s3` то же поле содержит ключ объекта; внешний ML-сервис должен сам читать его из настроенного бакета с отдельным доступом на чтение. Встроенный анализатор Kotlin использует выбранное хранилище автоматически.
 41: - **Какое фото лежит в хранилище:**
 42:   - без EXIF и геолокации;
 43:   - ориентация снимка сохранена в EXIF Orientation — её нужно учитывать при чтении;
 44:   - лица и номера скрыты заранее (раздел 6.6).
 45: 
 46: ## Ответ `200 OK`
 47: 
 48: Формат — как в разделе 6.2 документа. Необязательные поля, которые бэкенд тоже сохранит, отмечены ниже.
 49: 
 50: ```json
 51: {
 52:   "document_id": "42",
 53:   "quality": { "score": 0.82, "acceptable": true, "issues": [] },
 54:   "damage": {
 55:     "type": "DENT",
 56:     "confidence": 0.71,
 57:     "top_classes": [
 58:       { "label": "DENT", "confidence": 0.71 },
 59:       { "label": "SCRATCH", "confidence": 0.18 }
 60:     ],
 61:     "car_part": "FRONT_BUMPER",
 62:     "area": { "x": 0.12, "y": 0.40, "w": 0.30, "h": 0.22 }
 63:   },
 64:   "model_version": "v1.2.0",
 65:   "processing_ms": 340
 66: }
 67: ```
 68: 
 69: Если качество неприемлемо: `"quality": {"acceptable": false, "issues": ["BLURRY", "LOW_LIGHT"]}`, `"damage": null`.
 70: 
 71: | Поле | Обязательно | Значение | Куда пишет бэкенд |
 72: |---|---|---|---|
 73: | `model_version` | да | Версия модели; решения системы ссылаются на неё | `image_analyses.model_version` |
 74: | `quality.acceptable` | да | Годится ли снимок | `quality_ok` |
 75: | `quality.score` | да | 0…1 | `quality_score` |
 76: | `quality.issues` | да (может быть пустым) | Коды из справочника ниже | `quality_issues` |
 77: | `damage` | да (`null`, если качество плохое) | — | — |
 78: | `damage.type` | да | Класс повреждения | `damage_type` |
 79: | `damage.confidence` | да | 0…1; сравнивается с порогом маршрутизации | `damage_confidence` |
 80: | `damage.top_classes` | нет | Альтернативы для оператора | `raw_result` |
 81: | `damage.car_part` | нет (рекомендуется, вопрос 19) | Часть автомобиля | `car_part` |
 82: | `damage.area` | нет | Рамка повреждения: доли 0…1 от левого верхнего угла повёрнутого снимка | `damage_area` |
 83: | `processing_ms` | нет | Время анализа | `raw_result` |
 84: 
 85: Наличие повреждения (обязательный минимум, вопрос 19): `damage` не `null` и в `quality.issues` нет `NO_DAMAGE_VISIBLE`.
 86: Весь ответ сохраняется в `image_analyses.raw_result`, поэтому дополнительные поля ничего не ломают.
 87: 
 88: ## Справочники (раздел 6 документа)
 89: 
 90: | Справочник | Значения |
 91: |---|---|
 92: | `damage.type` | `SCRATCH`, `DENT`, `BROKEN_GLASS`, `BUMPER_DAMAGE`, `HEADLIGHT_DAMAGE` |
 93: | `quality.issues` | `BLURRY` (дисперсия Лапласа < 100), `LOW_LIGHT` (яркость < 40), `OVEREXPOSED` (> 230), `LOW_RESOLUTION` (меньшая сторона < 480 px), `NO_DAMAGE_VISIBLE` |
 94: | `damage.car_part` ❓ | `FRONT_BUMPER`, `REAR_BUMPER`, `HOOD`, `TRUNK`, `DOOR`, `FENDER`, `WINDSHIELD`, `SIDE_WINDOW`, `HEADLIGHT`, `TAILLIGHT`, `MIRROR`, `WHEEL`, `ROOF`, `OTHER` |
 95: 
 96: По кодам `quality.issues` клиент получает подсказку, что переснять. Например, `BLURRY` → «Держите телефон неподвижно, снимок размыт». Тексты подсказок хранит бэкенд.
 97: 
 98: ## Ошибки
 99: 
100: | Ответ ML-сервиса | Что делает бэкенд |
101: |---|---|
102: | `422` с телом анализа (`quality.acceptable = false`) — как в документе | Сохраняет результат: фото непригодно |
103: | `422` без тела анализа / `400` — картинку не удалось разобрать | Повторов нет, анализ — `FAILED`, оператор смотрит фото сам |
104: | `429` / `503` — перегружен | Повтор с паузами 30 / 90 / 270 с. Заголовок `Retry-After` пока не учитывается |
105: | `5xx`, обрыв, нет ответа за **10 с** (п. 6.5) | До 3 повторов с паузами 30 / 90 / 270 с. Потом `FAILED` — оператор видит «Автоматический анализ недоступен» и продолжает вручную |
106: 
107: Тело ошибки: `{"error": "CODE", "message": "текст для логов"}`.
108: 
109: ## Служебное
110: 
111: - `GET {ML_URL}/health` → `{"status": "UP", "model_version": "v1.2.0"}`. Предлагаемый контракт проверки доступности; опрос этого эндпоинта бэкендом пока не реализован.
112: - Бэкенд одновременно отправляет не больше **4** ❓ запросов; число задаётся в настройках.
113: - Адрес сервиса задаётся переменной `ML_URL`. Если она пустая, работает локальная заглушка. Так бэкенд, тесты и демо работают без ML.
114: 
115: ## Что решает не ML
116: 
117: - **Порог «сомнительного» (вопрос 24, п. 6.4)** задаётся в настройках бэкенда: `routing.confidenceThreshold: 0.65`. Его можно менять без новой модели. От ML нужно обоснование на проверочной выборке (не меньше 20 изображений CarDD).
118: - **Маршрутизацию, приоритет и запрос «переснять»** выполняют правила бэкенда по ответу модели. Модель ничего не решает о выплате.
119: 
120: ## Чем предложение бэкенда отличается от раздела 6 документа
121: 
122: | В документе | Предложение | Почему |
123: |---|---|---|
124: | Плохое качество — ответ `422` | Лучше `200` с `acceptable: false` | Это результат анализа, а не ошибка. Но бэкенд примет и `422` с телом |
125: | — | Дополнительно `car_part`, `area` | Вопрос 19: часть автомобиля рекомендуется, рамка помогает оператору |
126: 
127: ## Вопросы ML-инженеру
128: 
129: 1. Подходит ли формат запроса и ответа? Если нет — что поменять.
130: 2. Справочник `car_part`: будет ли он (вопрос 19)?
131: 3. Рекомендуемый порог уверенности и его обоснование (вопрос 24).
132: 4. Размер изображения на входе модели: присылать 2048 px или меньше?
133: 5. Сколько занимает анализ одного фото и сколько запросов сервис выдерживает одновременно? От этого зависят таймаут и лимит параллельных запросов.
134: 6. Обезличивание (вопрос 18): ответ был «использовать заранее обезличенные изображения». Это значит, что сервис лица и номера не ищет и не замазывает, а демо-данные уже обезличены? Если сервис всё же должен это делать — нужно поле `privacy` в ответе и обезличенная копия снимка.
135: 7. Как сервис будет запускаться на демо: Docker-образ в нашем `docker-compose.yml` или отдельный адрес?
````

## File: docs/NOTIFICATIONS.md
````markdown
 1: # Уведомления — шаг 7
 2: 
 3: Уведомления создаются в ClaimStatusService в той же транзакции, что статус и история. При откате не остаются ни уведомления, ни задачи доставки. Скрытые переходы не создают уведомлений. Тексты берутся только из clientTitle/clientComment и клиентского названия статуса; внутренний reason не передаётся.
 4: 
 5: ## Политика
 6: 
 7: NotificationPolicy отдельно задаёт события и каналы:
 8: 
 9: | Статус | Каналы |
10: | --- | --- |
11: | SUBMITTED (включая повторную отправку) | IN_APP, PUSH |
12: | NEEDS_INFO | IN_APP, PUSH, SMS |
13: | IN_REVIEW, COMPLETED, CANCELLED | IN_APP, PUSH |
14: 
15: DRAFT, IN_ANALYSIS, QUEUED, ASSIGNED не создают уведомлений. Временная шкала остаётся независимой. Настройки предпочтений клиента не входят в этот этап.
16: 
17: ## API клиента
18: 
19: JWT мобильного канала обязателен. DTO находятся в core/api/mobile/Notifications.kt; пути — MobileApi.
20: 
21: - GET /api/mobile/notifications?limit=20&beforeId=123&unreadOnly=false — только IN_APP текущего пользователя. limit: 1–100; beforeId: положительное целое; unreadOnly: true/false. Порядок id по убыванию. Ответ: items и nextBeforeId (null — конец). Для следующей страницы передать nextBeforeId в beforeId.
22: - POST /api/mobile/notifications/{id}/read — 200 с NotificationDto. Повтор сохраняет прежний readAt. Чужой, служебный или отсутствующий id — 404. Чужой канал JWT — 401. Некорректные параметры — 400.
23: 
24: Поля NotificationDto: id, claimId, type, title, body, createdAt, readAt. Даты — ISO 8601, readAt=null означает непрочитанное. Для перехода в карточку использовать claimId.
25: 
26: ## Доставка
27: 
28: IN_APP доступен сразу. Для PUSH/SMS ставится SEND_NOTIFICATION с notificationId в той же транзакции. SendNotificationHandler вызывает NotificationSender вне транзакции БД. В приложении установлен только SimulatedNotificationSender: он пишет id и канал в лог, не отправляет сообщений людям и не пишет тексты/телефоны в лог. sent_at означает успешную имитацию, а не реальную доставку.
29: 
30: При временной ошибке — до 5 запусков с задержкой 30 × номер попытки секунд. После исчерпания задача FAILED, sent_at остаётся null; IN_APP остаётся доступным. Состояние доставки диагностируется через background_jobs. Обработанная запись с sent_at не отправляется повторно. Между внешней отправкой и сохранением sent_at возможен повтор после сбоя: будущий провайдер должен использовать notificationId как ключ идемпотентности. Гарантии exactly-once нет.
31: 
32: Новые миграции и секреты не нужны: используются существующие notifications и background_jobs. Старые события задним числом не рассылаются. Запуск воркера управляется jobs.enabled.
33: 
34: ## Архитектура и проверка
35: 
36: Пакет notifications: NotificationPolicy, StatusNotifications, NotificationRepository, NotificationService, NotificationRoutes, SendNotificationHandler и адаптер NotificationSender. Сборка компонентов — AppContainer. Проверки — NotificationsTest и полный :server:test.
37: 
38: Postman: войти клиентом, отправить обращение, открыть папку «7. Уведомления». Список сохраняет notificationId; следующий запрос отмечает его прочитанным. При пустом списке запрос прочтения пропускается.
````

## File: docs/OPEN_QUESTIONS.md
````markdown
 1: # Ответы на вопросы и принятые решения (бэкенд)
 2: 
 3: Номера — из документа уточняющих вопросов, ответы получены. Здесь зафиксировано, как каждый ответ реализован
 4: в бэкенде или в каком шаге будет реализован. Значения, которые ответы оставили на усмотрение команды, вынесены
 5: в настройки (`server/src/main/resources/application.yaml`) или справочники БД, чтобы их можно было менять без
 6: правки логики. Справочники меняются новой миграцией Flyway; старые миграции не правим.
 7: 
 8: ## Уже реализовано (миграция V4 и шаг «приведение к ответам»)
 9: 
10: | № | Ответ (кратко) | Как реализовано |
11: |---|---|---|
12: | 2 | База — повреждение авто после ДТП; другие типы добавляются настройками | Справочники `event_types`, `event_type_fields`, `required_documents`. Новый тип = новые строки, без кода |
13: | 6 | Обязательны тип, дата, место, договор, участники, описание, контакт; для авто — сведения о ТС и обстоятельства | Общие поля + `contactPhone` (по умолчанию телефон клиента). Для ДТП — участники и обстоятельства. Сведения о ТС берутся из договора |
14: | 7 | Поля и документы зависят от типа, правила хранятся в справочнике | `event_type_fields` (CORE — поля обращения, DETAIL — ключи в `claims.event_details`). Форма для клиента — `GET /api/mobile/event-types` |
15: | 8 | Клиент выбирает договор из списка | `GET /api/mobile/policies`; сведения о ТС — в договоре |
16: | 9 | Черновик | Есть |
17: | 10 | После отправки нельзя незаметно менять данные; можно дополнять по запросу, правка пишется в историю | В NEEDS_INFO меняются только поля из открытого запроса; в `audit_log` пишутся старое и новое значение и комментарий «Уточнение по запросу» |
18: | 11, 12 | Таймлайн ключевых этапов; внутренние события скрыты | `claim_statuses.visible_to_client`: очередь и назначение скрыты. Повторная отправка показывается как «Получены дополнительные материалы» |
19: | 13 | Разделить минимум для регистрации и полный комплект | Минимум — договор, тип, дата (иначе 400, остаётся черновиком). Полный комплект для ДТП — 3 фото и извещение/заявление; иначе NEEDS_INFO |
20: | 14 | JPEG, PNG, PDF; HEIC по желанию | HEIC убран из справочника `document_types` |
21: | 15, 16 | Различать «нет файла», «ошибка формата», «плохое качество»; битый файл отклонять и просить заменить | Пункты запроса: `issue` (MISSING / INVALID_FORMAT / LOW_QUALITY), `hint`, `file_id` файла на замену |
22: | 19, 23 | Минимум — качество и наличие повреждения; оператору — значение, уверенность и признаки | `image_analyses`: `damage_detected`, `car_part`, `damage_area`. В карточке оператора — анализ по каждому фото |
23: | 25 | Направления: обычная обработка, запрос материалов, ручная проверка | Направления `STANDARD` и `MANUAL_REVIEW`; «запрос материалов» — статус `NEEDS_INFO` |
24: | 27 | Обычный, повышенный, высокий | Приоритет 1..3 (CHECK в БД) |
25: | 31, 32 | Базовый маршрут статусов; администратор исправляет ошибочное состояние с записью в журнал | 9 статусов: «проверка комплектности» = `IN_ANALYSIS`, «закрыто без обработки» = `CANCELLED`. Закрыть может сотрудник; у администратора есть корректирующие переходы. Причина обязательна (CHECK в БД + проверка в коде) |
26: | 34 | Хранить время входа в статус, подсвечивать превышение; пороги в настройках | `claims.status_changed_at`, сроки в `claim_statuses.sla_hours`; в очереди и карточке — `dueAt`, `isOverdue` |
27: | 35 | Что видно в карточке | Клиент, договор, событие и доп. сведения, участники, документы со статусом анализа, проверки, приоритет, назначенный, история |
28: | 36, 37, 38 | Оператор подтверждает или исправляет; исходное значение сохраняется; причина нужна при исправлении | Шаг 4: `POST /api/operator/claims/{id}/decisions/confirm` (CONFIRM, без причины) и `/override` (OVERRIDE с обязательной причиной) для вида повреждения, направления и приоритета. Исходное решение остаётся в карточке (`isCurrent = false`, ссылка `supersedesId`), в журнале — старое и новое значение и причина. Менять может оператор, которому назначено обращение, или администратор. Вид `REVIEW_RESULT` — итог рассмотрения (шаг 6 реализован, не решение о выплате) |
29: | 24, 26 | Порог настраиваемый и обоснованный; приоритет по типу, полноте, ожиданию; оператор может изменить с причиной | Порог `routing.confidenceThreshold` (0.65) в настройках, правила маршрутизации — `RoutingRules` с причинами в решении; оператор исправляет направление и приоритет с причиной (шаг 4) |
30: | 28, 29 | Автоназначение свободному подходящему оператору с ручным переназначением; защита от двойного захвата | Шаг 5: после анализа обращение получает оператор направления на смене (ONLINE) с наименьшей нагрузкой в пределах лимита; при выходе на смену оператор сразу получает обращения из очереди. «Взять в работу» блокирует строку обращения — из двух одновременных запросов успешен один (второй — 409). Администратор назначает и переназначает с причиной |
31: | 33 | После дозагрузки — проверка комплектности, затем к назначенному оператору | Повторная отправка снова проходит проверку комплектности и анализ; затем обращение возвращается прежнему оператору, если он на смене и не превышен лимит |
32: | 39, 40 | Фильтры: статус, приоритет, дата создания, тип случая, сотрудник; поиск по номеру и договору | `GET /api/operator/queue`: `status`, `minPriority`, `createdFrom/To`, `eventType`, `assigned`/`assignedTo`, `direction`, `overdue`, `manualReview`, `search` |
33: | 42 | Старое и новое значение, источник, время; комментарий при отмене автоматического решения | `audit_log` и `claim_decisions` |
34: | 44 | Каналы кроме центра уведомлений — имитация | В `notifications.channel` добавлен SMS |
35: | 52 | Тестовые пользователи и роли, права на каждое действие | JWT, роли клиент / оператор / администратор |
36: | 14, 16, 17 | Лимиты файлов — на усмотрение команды; битый файл отклонить сразу и предложить замену; дубли по контрольной сумме | Шаг 2: формат проверяется по содержимому (JPEG, PNG, PDF), размер файла — из `document_types`, до 15 файлов и 100 МБ на обращение (`files.*` в настройках). Непригодный файл → 422 с причиной и подсказкой, остальные материалы сохраняются; замена через `replacesFileId`. Дубли — по SHA-256 в обращении; то же фото в другом обращении (точная копия или пересжатая/уменьшенная — по перцептивному хэшу `phash`) помечает его для проверки: оператор видит в карточке `foundInOtherClaim`, клиенту это не показывается |
37: | 18 | Обезличенные изображения | Из фото удаляются метаданные (EXIF с геолокацией, модель телефона); ориентация снимка сохраняется |
38: 
39: ## Будет реализовано в следующих шагах
40: 
41: | № | Ответ (кратко) | Шаг |
42: |---|---|---|
43: | 18 | Использовать заранее обезличенные изображения | Данные от ML-инженера |
44: | 21, 22, 50, 51 | Проверка формата сразу, анализ в фоне; при плохом фото — запрос переснять с подсказкой; если ML недоступен — обращение не ждёт, оператор видит «анализ не завершён» | Шаг 3: фото анализируется в фоне сразу после загрузки (ML-сервис по `ML_URL` или локальная проверка качества); непригодное фото, пока его можно заменить, отклоняется с подсказкой по конкретной проблеме; после отправки обращение ждёт анализ (не дольше 15 мин) и уходит в очередь; ML недоступен — 3 повтора (30/90/270 с), потом `analysis_status = FAILED` и ручная проверка |
45: | 36, 41 | Действия оператора; журнал приоритета, направления, назначения, документов, уведомлений | Шаг 6 реализован: ручной запрос материалов, REVIEW_RESULT, завершение и закрытие; см. OPERATOR_ACTIONS.md |
46: | 43, 44 | Обязательный центр уведомлений; события: отправлено, нужны материалы, материалы получены, завершено | 7 — уведомления |
47: | 30, 45–48 | Администратор: перегрузка (предупредить, предложить перераспределение, не повышать приоритет всем), показатели, переназначение | Шаг 8 реализован: GET /api/operator/dashboard, пороги перегрузки, метрики и рекомендации; переназначение — существующий API шага 5 |
48: | 3, 53 | Учебный профиль нагрузки, цели по времени ответа, небольшой нагрузочный тест | 10 — нагрузка и демо |
49: | 49 | Изображения — желательно S3-совместимое хранилище | 9 — реализация `FileStorage` под S3 |
50: 
51: ## Что команде нужно решить самой (ответы оставили на усмотрение)
52: 
53: | № | Что | Предложение |
54: |---|---|---|
55: | 14 | Размер файла, число вложений, объём обращения | 10 МБ на файл, до 15 файлов и 100 МБ на обращение |
56: | 20, 21, 24 | Классы повреждений, критерии качества, порог «сомнительного» с обоснованием | ML-инженер; порог — в настройках |
57: | 30, 34 | Порог перегрузки; учебные сроки статусов | Сроки уже в `claim_statuses.sla_hours`; перегрузка — очередь > 10 или ожидание > 2 ч |
58: | 3, 53 | Профиль нагрузки и цели | 5 операторов, 50 клиентов, всплеск 100 обращений/мин; обычный запрос до 300 мс |
59: | 5 | Достаточно адаптивного веба/PWA; натив не оценивается выше | Решение Mobile; бэкенду всё равно |
````

## File: docs/OPENAPI.md
````markdown
 1: # OpenAPI — первая половина шага 9
 2: 
 3: После обычного запуска backend:
 4: 
 5: - http://localhost:8080/swagger — Swagger UI, интерактивные запросы.
 6: - http://localhost:8080/openapi.json — спецификация OpenAPI 3.2.1. Для импорта нужен инструмент с поддержкой OpenAPI 3.2; готовая коллекция Postman поставляется отдельно.
 7: 
 8: UI и спецификация доступны без входа. Защищённые API по-прежнему требуют JWT и проверяют права. Спецификация содержит только описание API, без данных пользователей. JS/CSS Swagger UI поставляются внутри серверного JAR через WebJar, CDN и интернет при открытии страницы не нужны. Внешний validator отключён, токены не сохраняются между перезагрузками.
 9: 
10: ## Как проверить
11: 
12: 1. Открыть /swagger, раскрыть POST /api/mobile/auth/login либо POST /api/operator/auth/login, нажать Try it out.
13: 2. Для мобильного входа указать phone, password, device (installationId, platform). Для веб-входа — email и password. Демо-учётные записи описаны в README; нужны включённые демо-данные.
14: 3. Выполнить запрос, скопировать accessToken из ответа.
15: 4. Нажать Authorize: вставить токен без префикса Bearer в MobileBearer или OperatorBearer соответственно.
16: 5. Выполнить нужный запрос. Для dashboard, списка операторов и назначения нужен веб-токен ADMIN.
17: 6. После истечения accessToken вызвать refresh с refreshToken. Новый accessToken снова вставить в Authorize; refreshToken одноразовый. Swagger не делает обновление автоматически.
18: 
19: Try it out выполняет реальные операции с локальными вымышленными обращениями: отправку, замену файлов, отмену и другие действия.
20: 
21: ## Контракт и архитектура
22: 
23: Пакет server/openapi: SchemaRegistry строит схемы из kotlinx.serialization-дескрипторов DTO; ApiDocument собирает структуру; AuthOperations, MobileOperations и OperatorOperations описывают методы, параметры и ответы; OpenApiRoutes отдаёт спецификацию и UI. Адреса берутся из существующих MobileApi/OperatorApi. DTO, runtime-маршруты и фронтенд не изменены.
24: 
25: Сохраняются обязательность полей, nullable, перечисления, массивы, int64 и свободный JSON. Правила, зависящие от состояния обращения и БД, описаны в операциях/профильных документах; комплектность и лимиты документов получаются через event-types. null в PATCH означает отсутствие изменения. Спецификация не подменяет серверную валидацию.
26: 
27: Для файла 422 возвращает ClaimFileDto, а не ErrorResponse. 204 не имеет тела. Частотное ограничение авторизации 429 может быть без JSON-тела; Retry-After указывает ожидание. Для загрузки используется multipart/form-data, для скачивания JPEG/PNG/PDF — двоичное содержимое. Два Bearer-канала нельзя взаимозаменять.
28: 
29: Новые DTO отражаются через сериализаторы; новые методы необходимо добавить в соответствующую группу операций. OpenApiTest проверяет совпадение путей/методов с маршрутами, уникальность operationId, ссылки схем, авторизацию и доступность UI-ресурсов. После теста документ также доступен в server/build/openapi.json. Полноту смысловых ограничений нужно проверять при изменении бизнес-правил.
30: 
31: S3 не входит в эту часть шага 9; хранение файлов осталось прежним. Текущий frontend MobileApiClient уже использует общие пути и DTO (включая уведомления); для Swagger изменений в frontend не требуется.
32: 
33: ## Версии инструментов
34: 
35: Спецификация — OpenAPI 3.2.1, локальный Swagger UI — 5.34.1. OpenAPI описывает контракт API; версия самого приложения в info.version остаётся 1.0.0. Обновление формата документа не меняет маршруты, DTO, авторизацию и хранение файлов.
36: 
37: Официальные источники: [версии OpenAPI](https://spec.openapis.org/oas/), [спецификация 3.2.1](https://spec.openapis.org/oas/v3.2.1.html), [совместимость Swagger UI](https://github.com/swagger-api/swagger-ui/tree/v5.34.1#compatibility).
38: 
39: Для независимой проверки server/build/openapi.json используется openapi-spec-validator 0.9.0 (OpenAPIV32SpecValidator). Импорт спецификации в установленную у команды версию Postman отдельно не проверялся; существующая коллекция не требует импорта OpenAPI.
````

## File: docs/openapi.yaml
````yaml
   1: # OpenAPI snapshot generated from /openapi.json.
   2: # Covers application API and /health; Swagger UI assets are not API operations.
   3: openapi: 3.2.1
   4: info:
   5:   title: Т-Страхование Backend API
   6:   version: 1.0.0
   7:   description: Вымышленные страховые обращения. Решения о выплатах не принимаются. Даты — ISO 8601. Для мобильного и веб-канала
   8:     нужны разные JWT; администратор использует веб-вход.
   9: servers:
  10: - url: /
  11: paths:
  12:   /health:
  13:     get:
  14:       summary: Состояние сервера и версия схемы
  15:       operationId: get_health
  16:       tags:
  17:       - Система
  18:       security: []
  19:       parameters: []
  20:       responses:
  21:         '200':
  22:           description: Результат операции
  23:           content:
  24:             application/json:
  25:               schema:
  26:                 $ref: '#/components/schemas/HealthResponse'
  27:         default:
  28:           description: 'Ошибка: 400 — данные, 401 — вход, 403 — права, 404 — ресурс, 409 — конфликт, 413 — размер, 500 — сервер'
  29:           content:
  30:             application/json:
  31:               schema:
  32:                 $ref: '#/components/schemas/ErrorResponse'
  33:   /api/mobile/auth/login:
  34:     post:
  35:       summary: Вход
  36:       operationId: post_api_mobile_auth_login
  37:       tags:
  38:       - Клиент
  39:       security: []
  40:       parameters: []
  41:       responses:
  42:         '200':
  43:           description: Результат операции
  44:           content:
  45:             application/json:
  46:               schema:
  47:                 $ref: '#/components/schemas/AuthResponse'
  48:         default:
  49:           description: 'Ошибка: 400 — данные, 401 — вход, 403 — права, 404 — ресурс, 409 — конфликт, 413 — размер, 500 — сервер'
  50:           content:
  51:             application/json:
  52:               schema:
  53:                 $ref: '#/components/schemas/ErrorResponse'
  54:         '429':
  55:           description: Слишком много попыток. Тело может отсутствовать при ограничении частоты.
  56:           headers:
  57:             Retry-After:
  58:               description: Число секунд до повторной попытки
  59:               schema:
  60:                 type: string
  61:       requestBody:
  62:         required: true
  63:         content:
  64:           application/json:
  65:             schema:
  66:               $ref: '#/components/schemas/MobileLoginRequest'
  67:   /api/mobile/auth/refresh:
  68:     post:
  69:       summary: Ротация refresh-токена
  70:       operationId: post_api_mobile_auth_refresh
  71:       tags:
  72:       - Клиент
  73:       security: []
  74:       parameters: []
  75:       responses:
  76:         '200':
  77:           description: Результат операции
  78:           content:
  79:             application/json:
  80:               schema:
  81:                 $ref: '#/components/schemas/AuthResponse'
  82:         default:
  83:           description: 'Ошибка: 400 — данные, 401 — вход, 403 — права, 404 — ресурс, 409 — конфликт, 413 — размер, 500 — сервер'
  84:           content:
  85:             application/json:
  86:               schema:
  87:                 $ref: '#/components/schemas/ErrorResponse'
  88:         '429':
  89:           description: Слишком много попыток. Тело может отсутствовать при ограничении частоты.
  90:           headers:
  91:             Retry-After:
  92:               description: Число секунд до повторной попытки
  93:               schema:
  94:                 type: string
  95:       requestBody:
  96:         required: true
  97:         content:
  98:           application/json:
  99:             schema:
 100:               $ref: '#/components/schemas/RefreshRequest'
 101:   /api/mobile/auth/logout:
 102:     post:
 103:       summary: Выход и отзыв сессии
 104:       operationId: post_api_mobile_auth_logout
 105:       tags:
 106:       - Клиент
 107:       security:
 108:       - MobileBearer: []
 109:       parameters: []
 110:       responses:
 111:         '204':
 112:           description: No content
 113:         default:
 114:           description: 'Ошибка: 400 — данные, 401 — вход, 403 — права, 404 — ресурс, 409 — конфликт, 413 — размер, 500 — сервер'
 115:           content:
 116:             application/json:
 117:               schema:
 118:                 $ref: '#/components/schemas/ErrorResponse'
 119:         '429':
 120:           description: Слишком много попыток. Тело может отсутствовать при ограничении частоты.
 121:           headers:
 122:             Retry-After:
 123:               description: Число секунд до повторной попытки
 124:               schema:
 125:                 type: string
 126:   /api/operator/auth/login:
 127:     post:
 128:       summary: Вход
 129:       operationId: post_api_operator_auth_login
 130:       tags:
 131:       - Оператор и администратор
 132:       security: []
 133:       parameters: []
 134:       responses:
 135:         '200':
 136:           description: Результат операции
 137:           content:
 138:             application/json:
 139:               schema:
 140:                 $ref: '#/components/schemas/AuthResponse'
 141:         default:
 142:           description: 'Ошибка: 400 — данные, 401 — вход, 403 — права, 404 — ресурс, 409 — конфликт, 413 — размер, 500 — сервер'
 143:           content:
 144:             application/json:
 145:               schema:
 146:                 $ref: '#/components/schemas/ErrorResponse'
 147:         '429':
 148:           description: Слишком много попыток. Тело может отсутствовать при ограничении частоты.
 149:           headers:
 150:             Retry-After:
 151:               description: Число секунд до повторной попытки
 152:               schema:
 153:                 type: string
 154:       requestBody:
 155:         required: true
 156:         content:
 157:           application/json:
 158:             schema:
 159:               $ref: '#/components/schemas/OperatorLoginRequest'
 160:   /api/operator/auth/refresh:
 161:     post:
 162:       summary: Ротация refresh-токена
 163:       operationId: post_api_operator_auth_refresh
 164:       tags:
 165:       - Оператор и администратор
 166:       security: []
 167:       parameters: []
 168:       responses:
 169:         '200':
 170:           description: Результат операции
 171:           content:
 172:             application/json:
 173:               schema:
 174:                 $ref: '#/components/schemas/AuthResponse'
 175:         default:
 176:           description: 'Ошибка: 400 — данные, 401 — вход, 403 — права, 404 — ресурс, 409 — конфликт, 413 — размер, 500 — сервер'
 177:           content:
 178:             application/json:
 179:               schema:
 180:                 $ref: '#/components/schemas/ErrorResponse'
 181:         '429':
 182:           description: Слишком много попыток. Тело может отсутствовать при ограничении частоты.
 183:           headers:
 184:             Retry-After:
 185:               description: Число секунд до повторной попытки
 186:               schema:
 187:                 type: string
 188:       requestBody:
 189:         required: true
 190:         content:
 191:           application/json:
 192:             schema:
 193:               $ref: '#/components/schemas/RefreshRequest'
 194:   /api/operator/auth/logout:
 195:     post:
 196:       summary: Выход и отзыв сессии
 197:       operationId: post_api_operator_auth_logout
 198:       tags:
 199:       - Оператор и администратор
 200:       security:
 201:       - OperatorBearer: []
 202:       parameters: []
 203:       responses:
 204:         '204':
 205:           description: No content
 206:         default:
 207:           description: 'Ошибка: 400 — данные, 401 — вход, 403 — права, 404 — ресурс, 409 — конфликт, 413 — размер, 500 — сервер'
 208:           content:
 209:             application/json:
 210:               schema:
 211:                 $ref: '#/components/schemas/ErrorResponse'
 212:         '429':
 213:           description: Слишком много попыток. Тело может отсутствовать при ограничении частоты.
 214:           headers:
 215:             Retry-After:
 216:               description: Число секунд до повторной попытки
 217:               schema:
 218:                 type: string
 219:   /api/mobile/me:
 220:     get:
 221:       summary: Профиль
 222:       operationId: get_api_mobile_me
 223:       tags:
 224:       - Клиент
 225:       security:
 226:       - MobileBearer: []
 227:       parameters: []
 228:       responses:
 229:         '200':
 230:           description: Результат операции
 231:           content:
 232:             application/json:
 233:               schema:
 234:                 $ref: '#/components/schemas/UserDto'
 235:         default:
 236:           description: 'Ошибка: 400 — данные, 401 — вход, 403 — права, 404 — ресурс, 409 — конфликт, 413 — размер, 500 — сервер'
 237:           content:
 238:             application/json:
 239:               schema:
 240:                 $ref: '#/components/schemas/ErrorResponse'
 241:   /api/mobile/policies:
 242:     get:
 243:       summary: Договоры
 244:       operationId: get_api_mobile_policies
 245:       tags:
 246:       - Клиент
 247:       security:
 248:       - MobileBearer: []
 249:       parameters: []
 250:       responses:
 251:         '200':
 252:           description: Результат операции
 253:           content:
 254:             application/json:
 255:               schema:
 256:                 type: array
 257:                 items:
 258:                   $ref: '#/components/schemas/PolicyDto'
 259:         default:
 260:           description: 'Ошибка: 400 — данные, 401 — вход, 403 — права, 404 — ресурс, 409 — конфликт, 413 — размер, 500 — сервер'
 261:           content:
 262:             application/json:
 263:               schema:
 264:                 $ref: '#/components/schemas/ErrorResponse'
 265:   /api/mobile/event-types:
 266:     get:
 267:       summary: Правила форм и документов
 268:       operationId: get_api_mobile_event_types
 269:       tags:
 270:       - Клиент
 271:       security:
 272:       - MobileBearer: []
 273:       parameters: []
 274:       responses:
 275:         '200':
 276:           description: Результат операции
 277:           content:
 278:             application/json:
 279:               schema:
 280:                 type: array
 281:                 items:
 282:                   $ref: '#/components/schemas/EventTypeDto'
 283:         default:
 284:           description: 'Ошибка: 400 — данные, 401 — вход, 403 — права, 404 — ресурс, 409 — конфликт, 413 — размер, 500 — сервер'
 285:           content:
 286:             application/json:
 287:               schema:
 288:                 $ref: '#/components/schemas/ErrorResponse'
 289:   /api/mobile/claims:
 290:     get:
 291:       summary: Мои обращения
 292:       operationId: get_api_mobile_claims
 293:       tags:
 294:       - Клиент
 295:       security:
 296:       - MobileBearer: []
 297:       parameters: []
 298:       responses:
 299:         '200':
 300:           description: Результат операции
 301:           content:
 302:             application/json:
 303:               schema:
 304:                 type: array
 305:                 items:
 306:                   $ref: '#/components/schemas/ClaimListItem'
 307:         default:
 308:           description: 'Ошибка: 400 — данные, 401 — вход, 403 — права, 404 — ресурс, 409 — конфликт, 413 — размер, 500 — сервер'
 309:           content:
 310:             application/json:
 311:               schema:
 312:                 $ref: '#/components/schemas/ErrorResponse'
 313:     post:
 314:       summary: Создать черновик; UUID clientRequestId обеспечивает идемпотентность
 315:       operationId: post_api_mobile_claims
 316:       tags:
 317:       - Клиент
 318:       security:
 319:       - MobileBearer: []
 320:       parameters: []
 321:       responses:
 322:         '200':
 323:           description: Результат операции
 324:           content:
 325:             application/json:
 326:               schema:
 327:                 $ref: '#/components/schemas/ClaimDetails'
 328:         '201':
 329:           description: Результат операции
 330:           content:
 331:             application/json:
 332:               schema:
 333:                 $ref: '#/components/schemas/ClaimDetails'
 334:         default:
 335:           description: 'Ошибка: 400 — данные, 401 — вход, 403 — права, 404 — ресурс, 409 — конфликт, 413 — размер, 500 — сервер'
 336:           content:
 337:             application/json:
 338:               schema:
 339:                 $ref: '#/components/schemas/ErrorResponse'
 340:       requestBody:
 341:         required: true
 342:         content:
 343:           application/json:
 344:             schema:
 345:               $ref: '#/components/schemas/CreateClaimRequest'
 346:   /api/mobile/claims/{id}:
 347:     get:
 348:       summary: Карточка своего обращения
 349:       operationId: get_api_mobile_claims__id_
 350:       tags:
 351:       - Клиент
 352:       security:
 353:       - MobileBearer: []
 354:       parameters:
 355:       - name: id
 356:         in: path
 357:         required: true
 358:         schema:
 359:           type: integer
 360:           format: int64
 361:           minimum: 1
 362:       responses:
 363:         '200':
 364:           description: Результат операции
 365:           content:
 366:             application/json:
 367:               schema:
 368:                 $ref: '#/components/schemas/ClaimDetails'
 369:         default:
 370:           description: 'Ошибка: 400 — данные, 401 — вход, 403 — права, 404 — ресурс, 409 — конфликт, 413 — размер, 500 — сервер'
 371:           content:
 372:             application/json:
 373:               schema:
 374:                 $ref: '#/components/schemas/ErrorResponse'
 375:     patch:
 376:       summary: Изменить черновик; при NEEDS_INFO только запрошенные поля; null не изменяет поле
 377:       operationId: patch_api_mobile_claims__id_
 378:       tags:
 379:       - Клиент
 380:       security:
 381:       - MobileBearer: []
 382:       parameters:
 383:       - name: id
 384:         in: path
 385:         required: true
 386:         schema:
 387:           type: integer
 388:           format: int64
 389:           minimum: 1
 390:       responses:
 391:         '200':
 392:           description: Результат операции
 393:           content:
 394:             application/json:
 395:               schema:
 396:                 $ref: '#/components/schemas/ClaimDetails'
 397:         default:
 398:           description: 'Ошибка: 400 — данные, 401 — вход, 403 — права, 404 — ресурс, 409 — конфликт, 413 — размер, 500 — сервер'
 399:           content:
 400:             application/json:
 401:               schema:
 402:                 $ref: '#/components/schemas/ErrorResponse'
 403:       requestBody:
 404:         required: true
 405:         content:
 406:           application/json:
 407:             schema:
 408:               $ref: '#/components/schemas/UpdateClaimRequest'
 409:   /api/mobile/claims/{id}/completeness:
 410:     get:
 411:       summary: Проверка комплектности
 412:       operationId: get_api_mobile_claims__id__completeness
 413:       tags:
 414:       - Клиент
 415:       security:
 416:       - MobileBearer: []
 417:       parameters:
 418:       - name: id
 419:         in: path
 420:         required: true
 421:         schema:
 422:           type: integer
 423:           format: int64
 424:           minimum: 1
 425:       responses:
 426:         '200':
 427:           description: Результат операции
 428:           content:
 429:             application/json:
 430:               schema:
 431:                 $ref: '#/components/schemas/CompletenessDto'
 432:         default:
 433:           description: 'Ошибка: 400 — данные, 401 — вход, 403 — права, 404 — ресурс, 409 — конфликт, 413 — размер, 500 — сервер'
 434:           content:
 435:             application/json:
 436:               schema:
 437:                 $ref: '#/components/schemas/ErrorResponse'
 438:   /api/mobile/claims/{id}/submit:
 439:     post:
 440:       summary: Отправить обращение; неполный комплект возвращает NEEDS_INFO
 441:       operationId: post_api_mobile_claims__id__submit
 442:       tags:
 443:       - Клиент
 444:       security:
 445:       - MobileBearer: []
 446:       parameters:
 447:       - name: id
 448:         in: path
 449:         required: true
 450:         schema:
 451:           type: integer
 452:           format: int64
 453:           minimum: 1
 454:       responses:
 455:         '200':
 456:           description: Результат операции
 457:           content:
 458:             application/json:
 459:               schema:
 460:                 $ref: '#/components/schemas/ClaimDetails'
 461:         default:
 462:           description: 'Ошибка: 400 — данные, 401 — вход, 403 — права, 404 — ресурс, 409 — конфликт, 413 — размер, 500 — сервер'
 463:           content:
 464:             application/json:
 465:               schema:
 466:                 $ref: '#/components/schemas/ErrorResponse'
 467:   /api/mobile/claims/{id}/timeline:
 468:     get:
 469:       summary: Временная шкала
 470:       operationId: get_api_mobile_claims__id__timeline
 471:       tags:
 472:       - Клиент
 473:       security:
 474:       - MobileBearer: []
 475:       parameters:
 476:       - name: id
 477:         in: path
 478:         required: true
 479:         schema:
 480:           type: integer
 481:           format: int64
 482:           minimum: 1
 483:       responses:
 484:         '200':
 485:           description: Результат операции
 486:           content:
 487:             application/json:
 488:               schema:
 489:                 type: array
 490:                 items:
 491:                   $ref: '#/components/schemas/TimelineEvent'
 492:         default:
 493:           description: 'Ошибка: 400 — данные, 401 — вход, 403 — права, 404 — ресурс, 409 — конфликт, 413 — размер, 500 — сервер'
 494:           content:
 495:             application/json:
 496:               schema:
 497:                 $ref: '#/components/schemas/ErrorResponse'
 498:   /api/mobile/notifications/{id}/read:
 499:     post:
 500:       summary: Отметить своё уведомление прочитанным, идемпотентно
 501:       operationId: post_api_mobile_notifications__id__read
 502:       tags:
 503:       - Клиент
 504:       security:
 505:       - MobileBearer: []
 506:       parameters:
 507:       - name: id
 508:         in: path
 509:         required: true
 510:         schema:
 511:           type: integer
 512:           format: int64
 513:           minimum: 1
 514:       responses:
 515:         '200':
 516:           description: Результат операции
 517:           content:
 518:             application/json:
 519:               schema:
 520:                 $ref: '#/components/schemas/NotificationDto'
 521:         default:
 522:           description: 'Ошибка: 400 — данные, 401 — вход, 403 — права, 404 — ресурс, 409 — конфликт, 413 — размер, 500 — сервер'
 523:           content:
 524:             application/json:
 525:               schema:
 526:                 $ref: '#/components/schemas/ErrorResponse'
 527:   /api/mobile/notifications:
 528:     get:
 529:       summary: Центр уведомлений
 530:       operationId: get_api_mobile_notifications
 531:       tags:
 532:       - Клиент
 533:       security:
 534:       - MobileBearer: []
 535:       parameters:
 536:       - name: limit
 537:         in: query
 538:         description: 1–100, по умолчанию 20
 539:         schema:
 540:           type: integer
 541:       - name: beforeId
 542:         in: query
 543:         description: Курсор nextBeforeId предыдущей страницы
 544:         schema:
 545:           type: integer
 546:       - name: unreadOnly
 547:         in: query
 548:         description: По умолчанию false
 549:         schema:
 550:           type: boolean
 551:       responses:
 552:         '200':
 553:           description: Результат операции
 554:           content:
 555:             application/json:
 556:               schema:
 557:                 $ref: '#/components/schemas/NotificationsPage'
 558:         default:
 559:           description: 'Ошибка: 400 — данные, 401 — вход, 403 — права, 404 — ресурс, 409 — конфликт, 413 — размер, 500 — сервер'
 560:           content:
 561:             application/json:
 562:               schema:
 563:                 $ref: '#/components/schemas/ErrorResponse'
 564:   /api/mobile/claims/{id}/files/{fileId}:
 565:     delete:
 566:       summary: Удалить файл только из DRAFT
 567:       operationId: delete_api_mobile_claims__id__files__fileId_
 568:       tags:
 569:       - Клиент
 570:       security:
 571:       - MobileBearer: []
 572:       parameters:
 573:       - name: id
 574:         in: path
 575:         required: true
 576:         schema:
 577:           type: integer
 578:           format: int64
 579:           minimum: 1
 580:       - name: fileId
 581:         in: path
 582:         required: true
 583:         schema:
 584:           type: integer
 585:           format: int64
 586:           minimum: 1
 587:       responses:
 588:         '204':
 589:           description: No content
 590:         default:
 591:           description: 'Ошибка: 400 — данные, 401 — вход, 403 — права, 404 — ресурс, 409 — конфликт, 413 — размер, 500 — сервер'
 592:           content:
 593:             application/json:
 594:               schema:
 595:                 $ref: '#/components/schemas/ErrorResponse'
 596:   /api/mobile/claims/{id}/files:
 597:     post:
 598:       summary: 'Загрузить JPEG/PNG/PDF: 201 принят, 200 повтор/дубль, 422 отклонён. Лимиты из event-types; замена через replacesFileId'
 599:       operationId: post_api_mobile_claims__id__files
 600:       tags:
 601:       - Клиент
 602:       security:
 603:       - MobileBearer: []
 604:       parameters:
 605:       - name: id
 606:         in: path
 607:         required: true
 608:         schema:
 609:           type: integer
 610:           format: int64
 611:           minimum: 1
 612:       responses:
 613:         '200':
 614:           description: Результат операции
 615:           content:
 616:             application/json:
 617:               schema:
 618:                 $ref: '#/components/schemas/ClaimFileDto'
 619:         '201':
 620:           description: Результат операции
 621:           content:
 622:             application/json:
 623:               schema:
 624:                 $ref: '#/components/schemas/ClaimFileDto'
 625:         '422':
 626:           description: Результат операции
 627:           content:
 628:             application/json:
 629:               schema:
 630:                 $ref: '#/components/schemas/ClaimFileDto'
 631:         default:
 632:           description: 'Ошибка: 400 — данные, 401 — вход, 403 — права, 404 — ресурс, 409 — конфликт, 413 — размер, 500 — сервер'
 633:           content:
 634:             application/json:
 635:               schema:
 636:                 $ref: '#/components/schemas/ErrorResponse'
 637:       requestBody:
 638:         required: true
 639:         content:
 640:           multipart/form-data:
 641:             schema:
 642:               type: object
 643:               required:
 644:               - documentType
 645:               - file
 646:               properties:
 647:                 documentType:
 648:                   type: string
 649:                 file:
 650:                   type: string
 651:                   format: binary
 652:                 clientRequestId:
 653:                   type: string
 654:                   format: uuid
 655:                 replacesFileId:
 656:                   type: integer
 657:                   format: int64
 658:   /api/mobile/claims/{id}/files/{fileId}/content:
 659:     get:
 660:       summary: Содержимое своего файла (JPEG/PNG/PDF)
 661:       operationId: get_api_mobile_claims__id__files__fileId__content
 662:       tags:
 663:       - Клиент
 664:       security:
 665:       - MobileBearer: []
 666:       parameters:
 667:       - name: id
 668:         in: path
 669:         required: true
 670:         schema:
 671:           type: integer
 672:           format: int64
 673:           minimum: 1
 674:       - name: fileId
 675:         in: path
 676:         required: true
 677:         schema:
 678:           type: integer
 679:           format: int64
 680:           minimum: 1
 681:       responses:
 682:         '200':
 683:           description: Результат операции
 684:           content:
 685:             image/jpeg:
 686:               schema:
 687:                 type: string
 688:                 format: binary
 689:             image/png:
 690:               schema:
 691:                 type: string
 692:                 format: binary
 693:             application/pdf:
 694:               schema:
 695:                 type: string
 696:                 format: binary
 697:         default:
 698:           description: 'Ошибка: 400 — данные, 401 — вход, 403 — права, 404 — ресурс, 409 — конфликт, 413 — размер, 500 — сервер'
 699:           content:
 700:             application/json:
 701:               schema:
 702:                 $ref: '#/components/schemas/ErrorResponse'
 703:   /api/operator/me:
 704:     get:
 705:       summary: Профиль
 706:       operationId: get_api_operator_me
 707:       tags:
 708:       - Оператор и администратор
 709:       security:
 710:       - OperatorBearer: []
 711:       parameters: []
 712:       responses:
 713:         '200':
 714:           description: Результат операции
 715:           content:
 716:             application/json:
 717:               schema:
 718:                 $ref: '#/components/schemas/UserDto'
 719:         default:
 720:           description: 'Ошибка: 400 — данные, 401 — вход, 403 — права, 404 — ресурс, 409 — конфликт, 413 — размер, 500 — сервер'
 721:           content:
 722:             application/json:
 723:               schema:
 724:                 $ref: '#/components/schemas/ErrorResponse'
 725:   /api/operator/operators:
 726:     get:
 727:       summary: Список операторов (ADMIN)
 728:       operationId: get_api_operator_operators
 729:       tags:
 730:       - Оператор и администратор
 731:       security:
 732:       - OperatorBearer: []
 733:       parameters: []
 734:       responses:
 735:         '200':
 736:           description: Результат операции
 737:           content:
 738:             application/json:
 739:               schema:
 740:                 type: array
 741:                 items:
 742:                   $ref: '#/components/schemas/OperatorDto'
 743:         default:
 744:           description: 'Ошибка: 400 — данные, 401 — вход, 403 — права, 404 — ресурс, 409 — конфликт, 413 — размер, 500 — сервер'
 745:           content:
 746:             application/json:
 747:               schema:
 748:                 $ref: '#/components/schemas/ErrorResponse'
 749:   /api/operator/directions:
 750:     get:
 751:       summary: Направления
 752:       operationId: get_api_operator_directions
 753:       tags:
 754:       - Оператор и администратор
 755:       security:
 756:       - OperatorBearer: []
 757:       parameters: []
 758:       responses:
 759:         '200':
 760:           description: Результат операции
 761:           content:
 762:             application/json:
 763:               schema:
 764:                 type: array
 765:                 items:
 766:                   $ref: '#/components/schemas/DirectionDto'
 767:         default:
 768:           description: 'Ошибка: 400 — данные, 401 — вход, 403 — права, 404 — ресурс, 409 — конфликт, 413 — размер, 500 — сервер'
 769:           content:
 770:             application/json:
 771:               schema:
 772:                 $ref: '#/components/schemas/ErrorResponse'
 773:   /api/operator/claims/{id}:
 774:     get:
 775:       summary: Карточка обращения кроме DRAFT
 776:       operationId: get_api_operator_claims__id_
 777:       tags:
 778:       - Оператор и администратор
 779:       security:
 780:       - OperatorBearer: []
 781:       parameters:
 782:       - name: id
 783:         in: path
 784:         required: true
 785:         schema:
 786:           type: integer
 787:           format: int64
 788:           minimum: 1
 789:       responses:
 790:         '200':
 791:           description: Результат операции
 792:           content:
 793:             application/json:
 794:               schema:
 795:                 $ref: '#/components/schemas/ClaimCard'
 796:         default:
 797:           description: 'Ошибка: 400 — данные, 401 — вход, 403 — права, 404 — ресурс, 409 — конфликт, 413 — размер, 500 — сервер'
 798:           content:
 799:             application/json:
 800:               schema:
 801:                 $ref: '#/components/schemas/ErrorResponse'
 802:   /api/operator/me/availability:
 803:     put:
 804:       summary: Изменить свою смену (OPERATOR)
 805:       operationId: put_api_operator_me_availability
 806:       tags:
 807:       - Оператор и администратор
 808:       security:
 809:       - OperatorBearer: []
 810:       parameters: []
 811:       responses:
 812:         '200':
 813:           description: Результат операции
 814:           content:
 815:             application/json:
 816:               schema:
 817:                 $ref: '#/components/schemas/UserDto'
 818:         default:
 819:           description: 'Ошибка: 400 — данные, 401 — вход, 403 — права, 404 — ресурс, 409 — конфликт, 413 — размер, 500 — сервер'
 820:           content:
 821:             application/json:
 822:               schema:
 823:                 $ref: '#/components/schemas/ErrorResponse'
 824:       requestBody:
 825:         required: true
 826:         content:
 827:           application/json:
 828:             schema:
 829:               $ref: '#/components/schemas/AvailabilityRequest'
 830:   /api/operator/claims/{id}/take:
 831:     post:
 832:       summary: Взять обращение (OPERATOR)
 833:       operationId: post_api_operator_claims__id__take
 834:       tags:
 835:       - Оператор и администратор
 836:       security:
 837:       - OperatorBearer: []
 838:       parameters:
 839:       - name: id
 840:         in: path
 841:         required: true
 842:         schema:
 843:           type: integer
 844:           format: int64
 845:           minimum: 1
 846:       responses:
 847:         '200':
 848:           description: Результат операции
 849:           content:
 850:             application/json:
 851:               schema:
 852:                 $ref: '#/components/schemas/ClaimCard'
 853:         default:
 854:           description: 'Ошибка: 400 — данные, 401 — вход, 403 — права, 404 — ресурс, 409 — конфликт, 413 — размер, 500 — сервер'
 855:           content:
 856:             application/json:
 857:               schema:
 858:                 $ref: '#/components/schemas/ErrorResponse'
 859:   /api/operator/claims/{id}/start-review:
 860:     post:
 861:       summary: Начать рассмотрение своего обращения
 862:       operationId: post_api_operator_claims__id__start_review
 863:       tags:
 864:       - Оператор и администратор
 865:       security:
 866:       - OperatorBearer: []
 867:       parameters:
 868:       - name: id
 869:         in: path
 870:         required: true
 871:         schema:
 872:           type: integer
 873:           format: int64
 874:           minimum: 1
 875:       responses:
 876:         '200':
 877:           description: Результат операции
 878:           content:
 879:             application/json:
 880:               schema:
 881:                 $ref: '#/components/schemas/ClaimCard'
 882:         default:
 883:           description: 'Ошибка: 400 — данные, 401 — вход, 403 — права, 404 — ресурс, 409 — конфликт, 413 — размер, 500 — сервер'
 884:           content:
 885:             application/json:
 886:               schema:
 887:                 $ref: '#/components/schemas/ErrorResponse'
 888:   /api/operator/claims/{id}/release:
 889:     post:
 890:       summary: Вернуть в очередь
 891:       operationId: post_api_operator_claims__id__release
 892:       tags:
 893:       - Оператор и администратор
 894:       security:
 895:       - OperatorBearer: []
 896:       parameters:
 897:       - name: id
 898:         in: path
 899:         required: true
 900:         schema:
 901:           type: integer
 902:           format: int64
 903:           minimum: 1
 904:       responses:
 905:         '200':
 906:           description: Результат операции
 907:           content:
 908:             application/json:
 909:               schema:
 910:                 $ref: '#/components/schemas/ClaimCard'
 911:         default:
 912:           description: 'Ошибка: 400 — данные, 401 — вход, 403 — права, 404 — ресурс, 409 — конфликт, 413 — размер, 500 — сервер'
 913:           content:
 914:             application/json:
 915:               schema:
 916:                 $ref: '#/components/schemas/ErrorResponse'
 917:       requestBody:
 918:         required: true
 919:         content:
 920:           application/json:
 921:             schema:
 922:               $ref: '#/components/schemas/ReleaseClaimRequest'
 923:   /api/operator/claims/{id}/assign:
 924:     post:
 925:       summary: Назначить или переназначить (ADMIN)
 926:       operationId: post_api_operator_claims__id__assign
 927:       tags:
 928:       - Оператор и администратор
 929:       security:
 930:       - OperatorBearer: []
 931:       parameters:
 932:       - name: id
 933:         in: path
 934:         required: true
 935:         schema:
 936:           type: integer
 937:           format: int64
 938:           minimum: 1
 939:       responses:
 940:         '200':
 941:           description: Результат операции
 942:           content:
 943:             application/json:
 944:               schema:
 945:                 $ref: '#/components/schemas/ClaimCard'
 946:         default:
 947:           description: 'Ошибка: 400 — данные, 401 — вход, 403 — права, 404 — ресурс, 409 — конфликт, 413 — размер, 500 — сервер'
 948:           content:
 949:             application/json:
 950:               schema:
 951:                 $ref: '#/components/schemas/ErrorResponse'
 952:       requestBody:
 953:         required: true
 954:         content:
 955:           application/json:
 956:             schema:
 957:               $ref: '#/components/schemas/AssignClaimRequest'
 958:   /api/operator/claims/{id}/decisions/confirm:
 959:     post:
 960:       summary: Подтвердить DAMAGE, ROUTING или PRIORITY
 961:       operationId: post_api_operator_claims__id__decisions_confirm
 962:       tags:
 963:       - Оператор и администратор
 964:       security:
 965:       - OperatorBearer: []
 966:       parameters:
 967:       - name: id
 968:         in: path
 969:         required: true
 970:         schema:
 971:           type: integer
 972:           format: int64
 973:           minimum: 1
 974:       responses:
 975:         '200':
 976:           description: Результат операции
 977:           content:
 978:             application/json:
 979:               schema:
 980:                 $ref: '#/components/schemas/ClaimCard'
 981:         default:
 982:           description: 'Ошибка: 400 — данные, 401 — вход, 403 — права, 404 — ресурс, 409 — конфликт, 413 — размер, 500 — сервер'
 983:           content:
 984:             application/json:
 985:               schema:
 986:                 $ref: '#/components/schemas/ErrorResponse'
 987:       requestBody:
 988:         required: true
 989:         content:
 990:           application/json:
 991:             schema:
 992:               $ref: '#/components/schemas/ConfirmDecisionRequest'
 993:   /api/operator/claims/{id}/decisions/override:
 994:     post:
 995:       summary: Исправить DAMAGE, ROUTING или PRIORITY с причиной; история сохраняется
 996:       operationId: post_api_operator_claims__id__decisions_override
 997:       tags:
 998:       - Оператор и администратор
 999:       security:
1000:       - OperatorBearer: []
1001:       parameters:
1002:       - name: id
1003:         in: path
1004:         required: true
1005:         schema:
1006:           type: integer
1007:           format: int64
1008:           minimum: 1
1009:       responses:
1010:         '200':
1011:           description: Результат операции
1012:           content:
1013:             application/json:
1014:               schema:
1015:                 $ref: '#/components/schemas/ClaimCard'
1016:         default:
1017:           description: 'Ошибка: 400 — данные, 401 — вход, 403 — права, 404 — ресурс, 409 — конфликт, 413 — размер, 500 — сервер'
1018:           content:
1019:             application/json:
1020:               schema:
1021:                 $ref: '#/components/schemas/ErrorResponse'
1022:       requestBody:
1023:         required: true
1024:         content:
1025:           application/json:
1026:             schema:
1027:               $ref: '#/components/schemas/OverrideDecisionRequest'
1028:   /api/operator/claims/{id}/request-materials:
1029:     post:
1030:       summary: Запросить материалы из IN_REVIEW; ровно documentType или fieldName в каждом item
1031:       operationId: post_api_operator_claims__id__request_materials
1032:       tags:
1033:       - Оператор и администратор
1034:       security:
1035:       - OperatorBearer: []
1036:       parameters:
1037:       - name: id
1038:         in: path
1039:         required: true
1040:         schema:
1041:           type: integer
1042:           format: int64
1043:           minimum: 1
1044:       responses:
1045:         '200':
1046:           description: Результат операции
1047:           content:
1048:             application/json:
1049:               schema:
1050:                 $ref: '#/components/schemas/ClaimCard'
1051:         default:
1052:           description: 'Ошибка: 400 — данные, 401 — вход, 403 — права, 404 — ресурс, 409 — конфликт, 413 — размер, 500 — сервер'
1053:           content:
1054:             application/json:
1055:               schema:
1056:                 $ref: '#/components/schemas/ErrorResponse'
1057:       requestBody:
1058:         required: true
1059:         content:
1060:           application/json:
1061:             schema:
1062:               $ref: '#/components/schemas/RequestMaterialsRequest'
1063:   /api/operator/claims/{id}/review-result:
1064:     put:
1065:       summary: Сохранить итог рассмотрения своего обращения
1066:       operationId: put_api_operator_claims__id__review_result
1067:       tags:
1068:       - Оператор и администратор
1069:       security:
1070:       - OperatorBearer: []
1071:       parameters:
1072:       - name: id
1073:         in: path
1074:         required: true
1075:         schema:
1076:           type: integer
1077:           format: int64
1078:           minimum: 1
1079:       responses:
1080:         '200':
1081:           description: Результат операции
1082:           content:
1083:             application/json:
1084:               schema:
1085:                 $ref: '#/components/schemas/ClaimCard'
1086:         default:
1087:           description: 'Ошибка: 400 — данные, 401 — вход, 403 — права, 404 — ресурс, 409 — конфликт, 413 — размер, 500 — сервер'
1088:           content:
1089:             application/json:
1090:               schema:
1091:                 $ref: '#/components/schemas/ErrorResponse'
1092:       requestBody:
1093:         required: true
1094:         content:
1095:           application/json:
1096:             schema:
1097:               $ref: '#/components/schemas/ReviewResultRequest'
1098:   /api/operator/claims/{id}/complete:
1099:     post:
1100:       summary: Завершить после итога текущего рассмотрения
1101:       operationId: post_api_operator_claims__id__complete
1102:       tags:
1103:       - Оператор и администратор
1104:       security:
1105:       - OperatorBearer: []
1106:       parameters:
1107:       - name: id
1108:         in: path
1109:         required: true
1110:         schema:
1111:           type: integer
1112:           format: int64
1113:           minimum: 1
1114:       responses:
1115:         '200':
1116:           description: Результат операции
1117:           content:
1118:             application/json:
1119:               schema:
1120:                 $ref: '#/components/schemas/ClaimCard'
1121:         default:
1122:           description: 'Ошибка: 400 — данные, 401 — вход, 403 — права, 404 — ресурс, 409 — конфликт, 413 — размер, 500 — сервер'
1123:           content:
1124:             application/json:
1125:               schema:
1126:                 $ref: '#/components/schemas/ErrorResponse'
1127:   /api/operator/claims/{id}/cancel:
1128:     post:
1129:       summary: Отменить с внутренней причиной и комментарием клиенту
1130:       operationId: post_api_operator_claims__id__cancel
1131:       tags:
1132:       - Оператор и администратор
1133:       security:
1134:       - OperatorBearer: []
1135:       parameters:
1136:       - name: id
1137:         in: path
1138:         required: true
1139:         schema:
1140:           type: integer
1141:           format: int64
1142:           minimum: 1
1143:       responses:
1144:         '200':
1145:           description: Результат операции
1146:           content:
1147:             application/json:
1148:               schema:
1149:                 $ref: '#/components/schemas/ClaimCard'
1150:         default:
1151:           description: 'Ошибка: 400 — данные, 401 — вход, 403 — права, 404 — ресурс, 409 — конфликт, 413 — размер, 500 — сервер'
1152:           content:
1153:             application/json:
1154:               schema:
1155:                 $ref: '#/components/schemas/ErrorResponse'
1156:       requestBody:
1157:         required: true
1158:         content:
1159:           application/json:
1160:             schema:
1161:               $ref: '#/components/schemas/CancelClaimRequest'
1162:   /api/operator/dashboard:
1163:     get:
1164:       summary: Нагрузка и показатели (только ADMIN); секунды, доли 0–1, все время
1165:       operationId: get_api_operator_dashboard
1166:       tags:
1167:       - Оператор и администратор
1168:       security:
1169:       - OperatorBearer: []
1170:       parameters: []
1171:       responses:
1172:         '200':
1173:           description: Результат операции
1174:           content:
1175:             application/json:
1176:               schema:
1177:                 $ref: '#/components/schemas/DashboardDto'
1178:         default:
1179:           description: 'Ошибка: 400 — данные, 401 — вход, 403 — права, 404 — ресурс, 409 — конфликт, 413 — размер, 500 — сервер'
1180:           content:
1181:             application/json:
1182:               schema:
1183:                 $ref: '#/components/schemas/ErrorResponse'
1184:   /api/operator/queue:
1185:     get:
1186:       summary: Очередь обращений
1187:       operationId: get_api_operator_queue
1188:       tags:
1189:       - Оператор и администратор
1190:       security:
1191:       - OperatorBearer: []
1192:       parameters:
1193:       - name: status
1194:         in: query
1195:         description: Статусы через запятую; допускается повтор параметра
1196:         schema:
1197:           type: string
1198:       - name: direction
1199:         in: query
1200:         description: ''
1201:         schema:
1202:           type: string
1203:       - name: minPriority
1204:         in: query
1205:         description: 1–3
1206:         schema:
1207:           type: integer
1208:       - name: assigned
1209:         in: query
1210:         description: me или none
1211:         schema:
1212:           type: string
1213:       - name: assignedTo
1214:         in: query
1215:         description: ''
1216:         schema:
1217:           type: integer
1218:       - name: eventType
1219:         in: query
1220:         description: ''
1221:         schema:
1222:           type: string
1223:       - name: createdFrom
1224:         in: query
1225:         description: YYYY-MM-DD включительно
1226:         schema:
1227:           type: string
1228:       - name: createdTo
1229:         in: query
1230:         description: YYYY-MM-DD включительно
1231:         schema:
1232:           type: string
1233:       - name: tz
1234:         in: query
1235:         description: IANA, например Asia/Krasnoyarsk
1236:         schema:
1237:           type: string
1238:       - name: overdue
1239:         in: query
1240:         description: ''
1241:         schema:
1242:           type: boolean
1243:       - name: manualReview
1244:         in: query
1245:         description: ''
1246:         schema:
1247:           type: boolean
1248:       - name: search
1249:         in: query
1250:         description: ''
1251:         schema:
1252:           type: string
1253:       - name: limit
1254:         in: query
1255:         description: 1–200, по умолчанию 50
1256:         schema:
1257:           type: integer
1258:       - name: offset
1259:         in: query
1260:         description: По умолчанию 0
1261:         schema:
1262:           type: integer
1263:       responses:
1264:         '200':
1265:           description: Результат операции
1266:           content:
1267:             application/json:
1268:               schema:
1269:                 $ref: '#/components/schemas/Page'
1270:         default:
1271:           description: 'Ошибка: 400 — данные, 401 — вход, 403 — права, 404 — ресурс, 409 — конфликт, 413 — размер, 500 — сервер'
1272:           content:
1273:             application/json:
1274:               schema:
1275:                 $ref: '#/components/schemas/ErrorResponse'
1276:   /api/operator/claims/{id}/files/{fileId}/content:
1277:     get:
1278:       summary: Содержимое файла обращения (JPEG/PNG/PDF)
1279:       operationId: get_api_operator_claims__id__files__fileId__content
1280:       tags:
1281:       - Оператор и администратор
1282:       security:
1283:       - OperatorBearer: []
1284:       parameters:
1285:       - name: id
1286:         in: path
1287:         required: true
1288:         schema:
1289:           type: integer
1290:           format: int64
1291:           minimum: 1
1292:       - name: fileId
1293:         in: path
1294:         required: true
1295:         schema:
1296:           type: integer
1297:           format: int64
1298:           minimum: 1
1299:       responses:
1300:         '200':
1301:           description: Результат операции
1302:           content:
1303:             image/jpeg:
1304:               schema:
1305:                 type: string
1306:                 format: binary
1307:             image/png:
1308:               schema:
1309:                 type: string
1310:                 format: binary
1311:             application/pdf:
1312:               schema:
1313:                 type: string
1314:                 format: binary
1315:         default:
1316:           description: 'Ошибка: 400 — данные, 401 — вход, 403 — права, 404 — ресурс, 409 — конфликт, 413 — размер, 500 — сервер'
1317:           content:
1318:             application/json:
1319:               schema:
1320:                 $ref: '#/components/schemas/ErrorResponse'
1321: components:
1322:   schemas:
1323:     HealthResponse:
1324:       type: object
1325:       properties:
1326:         status:
1327:           type: string
1328:         schemaVersion:
1329:           anyOf:
1330:           - type: string
1331:           - type: 'null'
1332:       required:
1333:       - status
1334:       - schemaVersion
1335:     ErrorResponse:
1336:       type: object
1337:       properties:
1338:         error:
1339:           type: string
1340:         message:
1341:           anyOf:
1342:           - type: string
1343:           - type: 'null'
1344:       required:
1345:       - error
1346:     AuthResponse:
1347:       type: object
1348:       properties:
1349:         accessToken:
1350:           type: string
1351:         accessTokenExpiresIn:
1352:           type: integer
1353:           format: int64
1354:         refreshToken:
1355:           type: string
1356:         user:
1357:           $ref: '#/components/schemas/UserDto'
1358:       required:
1359:       - accessToken
1360:       - accessTokenExpiresIn
1361:       - refreshToken
1362:       - user
1363:     UserDto:
1364:       type: object
1365:       properties:
1366:         id:
1367:           type: integer
1368:           format: int64
1369:         role:
1370:           type: string
1371:           enum:
1372:           - CLIENT
1373:           - OPERATOR
1374:           - ADMIN
1375:         fullName:
1376:           type: string
1377:         phone:
1378:           anyOf:
1379:           - type: string
1380:           - type: 'null'
1381:         email:
1382:           anyOf:
1383:           - type: string
1384:           - type: 'null'
1385:         availability:
1386:           anyOf:
1387:           - type: string
1388:             enum:
1389:             - ONLINE
1390:             - BREAK
1391:             - OFFLINE
1392:           - type: 'null'
1393:       required:
1394:       - id
1395:       - role
1396:       - fullName
1397:       - phone
1398:       - email
1399:     MobileLoginRequest:
1400:       type: object
1401:       properties:
1402:         phone:
1403:           type: string
1404:         password:
1405:           type: string
1406:         device:
1407:           $ref: '#/components/schemas/DeviceInfo'
1408:       required:
1409:       - phone
1410:       - password
1411:       - device
1412:     DeviceInfo:
1413:       type: object
1414:       properties:
1415:         installationId:
1416:           type: string
1417:         platform:
1418:           type: string
1419:           enum:
1420:           - ANDROID
1421:           - IOS
1422:         appVersion:
1423:           anyOf:
1424:           - type: string
1425:           - type: 'null'
1426:         osVersion:
1427:           anyOf:
1428:           - type: string
1429:           - type: 'null'
1430:         pushToken:
1431:           anyOf:
1432:           - type: string
1433:           - type: 'null'
1434:       required:
1435:       - installationId
1436:       - platform
1437:     RefreshRequest:
1438:       type: object
1439:       properties:
1440:         refreshToken:
1441:           type: string
1442:       required:
1443:       - refreshToken
1444:     OperatorLoginRequest:
1445:       type: object
1446:       properties:
1447:         email:
1448:           type: string
1449:         password:
1450:           type: string
1451:       required:
1452:       - email
1453:       - password
1454:     PolicyDto:
1455:       type: object
1456:       properties:
1457:         id:
1458:           type: integer
1459:           format: int64
1460:         policyNumber:
1461:           type: string
1462:         product:
1463:           type: string
1464:         insuredObject:
1465:           type: object
1466:           additionalProperties: true
1467:         validFrom:
1468:           type: string
1469:         validTo:
1470:           type: string
1471:       required:
1472:       - id
1473:       - policyNumber
1474:       - product
1475:       - insuredObject
1476:       - validFrom
1477:       - validTo
1478:     EventTypeDto:
1479:       type: object
1480:       properties:
1481:         code:
1482:           type: string
1483:         name:
1484:           type: string
1485:         fields:
1486:           type: array
1487:           items:
1488:             $ref: '#/components/schemas/FormFieldDto'
1489:         documents:
1490:           type: array
1491:           items:
1492:             $ref: '#/components/schemas/FormDocumentDto'
1493:       required:
1494:       - code
1495:       - name
1496:       - fields
1497:       - documents
1498:     FormFieldDto:
1499:       type: object
1500:       properties:
1501:         code:
1502:           type: string
1503:         title:
1504:           type: string
1505:         kind:
1506:           type: string
1507:           enum:
1508:           - CORE
1509:           - DETAIL
1510:         valueType:
1511:           type: string
1512:           enum:
1513:           - STRING
1514:           - BOOLEAN
1515:           - NUMBER
1516:           - LIST
1517:         required:
1518:           type: boolean
1519:       required:
1520:       - code
1521:       - title
1522:       - kind
1523:       - valueType
1524:       - required
1525:     FormDocumentDto:
1526:       type: object
1527:       properties:
1528:         documentType:
1529:           type: string
1530:         name:
1531:           type: string
1532:         minCount:
1533:           type: integer
1534:           format: int32
1535:         allowedMimeTypes:
1536:           type: array
1537:           items:
1538:             type: string
1539:         maxSizeBytes:
1540:           type: integer
1541:           format: int64
1542:       required:
1543:       - documentType
1544:       - name
1545:       - minCount
1546:       - allowedMimeTypes
1547:       - maxSizeBytes
1548:     ClaimListItem:
1549:       type: object
1550:       properties:
1551:         id:
1552:           type: integer
1553:           format: int64
1554:         claimNumber:
1555:           type: string
1556:         status:
1557:           type: string
1558:           enum:
1559:           - DRAFT
1560:           - SUBMITTED
1561:           - NEEDS_INFO
1562:           - IN_ANALYSIS
1563:           - QUEUED
1564:           - ASSIGNED
1565:           - IN_REVIEW
1566:           - COMPLETED
1567:           - CANCELLED
1568:         statusTitle:
1569:           type: string
1570:         isFinal:
1571:           type: boolean
1572:         eventTypeName:
1573:           anyOf:
1574:           - type: string
1575:           - type: 'null'
1576:         eventAt:
1577:           anyOf:
1578:           - type: string
1579:           - type: 'null'
1580:         createdAt:
1581:           type: string
1582:         updatedAt:
1583:           type: string
1584:         actionRequired:
1585:           type: boolean
1586:         actionMessage:
1587:           anyOf:
1588:           - type: string
1589:           - type: 'null'
1590:       required:
1591:       - id
1592:       - claimNumber
1593:       - status
1594:       - statusTitle
1595:       - isFinal
1596:       - eventTypeName
1597:       - eventAt
1598:       - createdAt
1599:       - updatedAt
1600:       - actionRequired
1601:       - actionMessage
1602:     ClaimDetails:
1603:       type: object
1604:       properties:
1605:         id:
1606:           type: integer
1607:           format: int64
1608:         claimNumber:
1609:           type: string
1610:         status:
1611:           type: string
1612:           enum:
1613:           - DRAFT
1614:           - SUBMITTED
1615:           - NEEDS_INFO
1616:           - IN_ANALYSIS
1617:           - QUEUED
1618:           - ASSIGNED
1619:           - IN_REVIEW
1620:           - COMPLETED
1621:           - CANCELLED
1622:         statusTitle:
1623:           type: string
1624:         isFinal:
1625:           type: boolean
1626:         policyId:
1627:           anyOf:
1628:           - type: integer
1629:             format: int64
1630:           - type: 'null'
1631:         policyNumber:
1632:           anyOf:
1633:           - type: string
1634:           - type: 'null'
1635:         eventType:
1636:           anyOf:
1637:           - type: string
1638:           - type: 'null'
1639:         eventTypeName:
1640:           anyOf:
1641:           - type: string
1642:           - type: 'null'
1643:         eventAt:
1644:           anyOf:
1645:           - type: string
1646:           - type: 'null'
1647:         eventLocation:
1648:           anyOf:
1649:           - type: string
1650:           - type: 'null'
1651:         description:
1652:           anyOf:
1653:           - type: string
1654:           - type: 'null'
1655:         contactPhone:
1656:           anyOf:
1657:           - type: string
1658:           - type: 'null'
1659:         participants:
1660:           type: array
1661:           items:
1662:             $ref: '#/components/schemas/ParticipantDto'
1663:         details:
1664:           type: object
1665:           additionalProperties: true
1666:         createdAt:
1667:           type: string
1668:         updatedAt:
1669:           type: string
1670:         submittedAt:
1671:           anyOf:
1672:           - type: string
1673:           - type: 'null'
1674:         openInfoRequest:
1675:           anyOf:
1676:           - $ref: '#/components/schemas/InfoRequestDto'
1677:           - type: 'null'
1678:         files:
1679:           type: array
1680:           items:
1681:             $ref: '#/components/schemas/ClaimFileDto'
1682:       required:
1683:       - id
1684:       - claimNumber
1685:       - status
1686:       - statusTitle
1687:       - isFinal
1688:       - policyId
1689:       - policyNumber
1690:       - eventType
1691:       - eventTypeName
1692:       - eventAt
1693:       - eventLocation
1694:       - description
1695:       - contactPhone
1696:       - participants
1697:       - details
1698:       - createdAt
1699:       - updatedAt
1700:       - submittedAt
1701:       - openInfoRequest
1702:       - files
1703:     ParticipantDto:
1704:       type: object
1705:       properties:
1706:         id:
1707:           type: integer
1708:           format: int64
1709:         role:
1710:           type: string
1711:         fullName:
1712:           type: string
1713:         phone:
1714:           anyOf:
1715:           - type: string
1716:           - type: 'null'
1717:         vehicle:
1718:           anyOf:
1719:           - type: object
1720:             additionalProperties: true
1721:           - type: 'null'
1722:         insurer:
1723:           anyOf:
1724:           - type: string
1725:           - type: 'null'
1726:         note:
1727:           anyOf:
1728:           - type: string
1729:           - type: 'null'
1730:       required:
1731:       - id
1732:       - role
1733:       - fullName
1734:       - phone
1735:       - vehicle
1736:       - insurer
1737:       - note
1738:     InfoRequestDto:
1739:       type: object
1740:       properties:
1741:         id:
1742:           type: integer
1743:           format: int64
1744:         message:
1745:           type: string
1746:         status:
1747:           type: string
1748:           enum:
1749:           - OPEN
1750:           - FULFILLED
1751:           - CANCELLED
1752:         dueAt:
1753:           anyOf:
1754:           - type: string
1755:           - type: 'null'
1756:         createdAt:
1757:           type: string
1758:         items:
1759:           type: array
1760:           items:
1761:             $ref: '#/components/schemas/InfoRequestItemDto'
1762:       required:
1763:       - id
1764:       - message
1765:       - status
1766:       - dueAt
1767:       - createdAt
1768:       - items
1769:     InfoRequestItemDto:
1770:       type: object
1771:       properties:
1772:         documentType:
1773:           anyOf:
1774:           - type: string
1775:           - type: 'null'
1776:         documentTypeName:
1777:           anyOf:
1778:           - type: string
1779:           - type: 'null'
1780:         fieldName:
1781:           anyOf:
1782:           - type: string
1783:           - type: 'null'
1784:         minCount:
1785:           type: integer
1786:           format: int32
1787:         comment:
1788:           anyOf:
1789:           - type: string
1790:           - type: 'null'
1791:         issue:
1792:           type: string
1793:           enum:
1794:           - MISSING
1795:           - INVALID_FORMAT
1796:           - LOW_QUALITY
1797:         hint:
1798:           anyOf:
1799:           - type: string
1800:           - type: 'null'
1801:         fileId:
1802:           anyOf:
1803:           - type: integer
1804:             format: int64
1805:           - type: 'null'
1806:         isFulfilled:
1807:           type: boolean
1808:       required:
1809:       - documentType
1810:       - documentTypeName
1811:       - fieldName
1812:       - minCount
1813:       - comment
1814:       - issue
1815:       - hint
1816:       - fileId
1817:       - isFulfilled
1818:     ClaimFileDto:
1819:       type: object
1820:       properties:
1821:         id:
1822:           type: integer
1823:           format: int64
1824:         documentType:
1825:           type: string
1826:         documentTypeName:
1827:           type: string
1828:         originalName:
1829:           type: string
1830:         mimeType:
1831:           type: string
1832:         sizeBytes:
1833:           type: integer
1834:           format: int64
1835:         status:
1836:           type: string
1837:           enum:
1838:           - UPLOADED
1839:           - ACCEPTED
1840:           - REJECTED
1841:           - DUPLICATE
1842:           - REPLACED
1843:           - DELETED
1844:         rejectionReason:
1845:           anyOf:
1846:           - type: string
1847:             enum:
1848:             - UNSUPPORTED_FORMAT
1849:             - CORRUPTED
1850:             - TOO_MANY_PIXELS
1851:             - ACTIVE_CONTENT
1852:             - LOW_QUALITY
1853:           - type: 'null'
1854:         uploadedAt:
1855:           type: string
1856:         hint:
1857:           anyOf:
1858:           - type: string
1859:           - type: 'null'
1860:         duplicateOfFileId:
1861:           anyOf:
1862:           - type: integer
1863:             format: int64
1864:           - type: 'null'
1865:       required:
1866:       - id
1867:       - documentType
1868:       - documentTypeName
1869:       - originalName
1870:       - mimeType
1871:       - sizeBytes
1872:       - status
1873:       - rejectionReason
1874:       - uploadedAt
1875:     CreateClaimRequest:
1876:       type: object
1877:       properties:
1878:         policyId:
1879:           anyOf:
1880:           - type: integer
1881:             format: int64
1882:           - type: 'null'
1883:         eventType:
1884:           anyOf:
1885:           - type: string
1886:           - type: 'null'
1887:         eventAt:
1888:           anyOf:
1889:           - type: string
1890:           - type: 'null'
1891:         eventLocation:
1892:           anyOf:
1893:           - type: string
1894:           - type: 'null'
1895:         description:
1896:           anyOf:
1897:           - type: string
1898:           - type: 'null'
1899:         contactPhone:
1900:           anyOf:
1901:           - type: string
1902:           - type: 'null'
1903:         participants:
1904:           anyOf:
1905:           - type: array
1906:             items:
1907:               $ref: '#/components/schemas/ParticipantInput'
1908:           - type: 'null'
1909:         details:
1910:           anyOf:
1911:           - type: object
1912:             additionalProperties: true
1913:           - type: 'null'
1914:         clientRequestId:
1915:           anyOf:
1916:           - type: string
1917:           - type: 'null'
1918:       required: []
1919:     ParticipantInput:
1920:       type: object
1921:       properties:
1922:         role:
1923:           type: string
1924:         fullName:
1925:           type: string
1926:         phone:
1927:           anyOf:
1928:           - type: string
1929:           - type: 'null'
1930:         vehicle:
1931:           anyOf:
1932:           - type: object
1933:             additionalProperties: true
1934:           - type: 'null'
1935:         insurer:
1936:           anyOf:
1937:           - type: string
1938:           - type: 'null'
1939:         note:
1940:           anyOf:
1941:           - type: string
1942:           - type: 'null'
1943:       required:
1944:       - role
1945:       - fullName
1946:     UpdateClaimRequest:
1947:       type: object
1948:       properties:
1949:         policyId:
1950:           anyOf:
1951:           - type: integer
1952:             format: int64
1953:           - type: 'null'
1954:         eventType:
1955:           anyOf:
1956:           - type: string
1957:           - type: 'null'
1958:         eventAt:
1959:           anyOf:
1960:           - type: string
1961:           - type: 'null'
1962:         eventLocation:
1963:           anyOf:
1964:           - type: string
1965:           - type: 'null'
1966:         description:
1967:           anyOf:
1968:           - type: string
1969:           - type: 'null'
1970:         contactPhone:
1971:           anyOf:
1972:           - type: string
1973:           - type: 'null'
1974:         participants:
1975:           anyOf:
1976:           - type: array
1977:             items:
1978:               $ref: '#/components/schemas/ParticipantInput'
1979:           - type: 'null'
1980:         details:
1981:           anyOf:
1982:           - type: object
1983:             additionalProperties: true
1984:           - type: 'null'
1985:       required: []
1986:     CompletenessDto:
1987:       type: object
1988:       properties:
1989:         complete:
1990:           type: boolean
1991:         missingFields:
1992:           type: array
1993:           items:
1994:             $ref: '#/components/schemas/MissingFieldDto'
1995:         missingDocuments:
1996:           type: array
1997:           items:
1998:             $ref: '#/components/schemas/MissingDocumentDto'
1999:         problemFiles:
2000:           type: array
2001:           items:
2002:             $ref: '#/components/schemas/ProblemFileDto'
2003:       required:
2004:       - complete
2005:       - missingFields
2006:       - missingDocuments
2007:       - problemFiles
2008:     MissingFieldDto:
2009:       type: object
2010:       properties:
2011:         field:
2012:           type: string
2013:         title:
2014:           type: string
2015:       required:
2016:       - field
2017:       - title
2018:     MissingDocumentDto:
2019:       type: object
2020:       properties:
2021:         documentType:
2022:           type: string
2023:         documentTypeName:
2024:           type: string
2025:         required:
2026:           type: integer
2027:           format: int32
2028:         uploaded:
2029:           type: integer
2030:           format: int32
2031:       required:
2032:       - documentType
2033:       - documentTypeName
2034:       - required
2035:       - uploaded
2036:     ProblemFileDto:
2037:       type: object
2038:       properties:
2039:         fileId:
2040:           type: integer
2041:           format: int64
2042:         documentType:
2043:           type: string
2044:         issue:
2045:           type: string
2046:           enum:
2047:           - MISSING
2048:           - INVALID_FORMAT
2049:           - LOW_QUALITY
2050:         reason:
2051:           anyOf:
2052:           - type: string
2053:             enum:
2054:             - UNSUPPORTED_FORMAT
2055:             - CORRUPTED
2056:             - TOO_MANY_PIXELS
2057:             - ACTIVE_CONTENT
2058:             - LOW_QUALITY
2059:           - type: 'null'
2060:       required:
2061:       - fileId
2062:       - documentType
2063:       - issue
2064:       - reason
2065:     TimelineEvent:
2066:       type: object
2067:       properties:
2068:         status:
2069:           type: string
2070:           enum:
2071:           - DRAFT
2072:           - SUBMITTED
2073:           - NEEDS_INFO
2074:           - IN_ANALYSIS
2075:           - QUEUED
2076:           - ASSIGNED
2077:           - IN_REVIEW
2078:           - COMPLETED
2079:           - CANCELLED
2080:         title:
2081:           type: string
2082:         comment:
2083:           anyOf:
2084:           - type: string
2085:           - type: 'null'
2086:         at:
2087:           type: string
2088:       required:
2089:       - status
2090:       - title
2091:       - comment
2092:       - at
2093:     NotificationDto:
2094:       type: object
2095:       properties:
2096:         id:
2097:           type: integer
2098:           format: int64
2099:         claimId:
2100:           anyOf:
2101:           - type: integer
2102:             format: int64
2103:           - type: 'null'
2104:         type:
2105:           type: string
2106:         title:
2107:           type: string
2108:         body:
2109:           type: string
2110:         createdAt:
2111:           type: string
2112:         readAt:
2113:           anyOf:
2114:           - type: string
2115:           - type: 'null'
2116:       required:
2117:       - id
2118:       - claimId
2119:       - type
2120:       - title
2121:       - body
2122:       - createdAt
2123:       - readAt
2124:     NotificationsPage:
2125:       type: object
2126:       properties:
2127:         items:
2128:           type: array
2129:           items:
2130:             $ref: '#/components/schemas/NotificationDto'
2131:         nextBeforeId:
2132:           anyOf:
2133:           - type: integer
2134:             format: int64
2135:           - type: 'null'
2136:       required:
2137:       - items
2138:       - nextBeforeId
2139:     OperatorDto:
2140:       type: object
2141:       properties:
2142:         id:
2143:           type: integer
2144:           format: int64
2145:         fullName:
2146:           type: string
2147:         availability:
2148:           anyOf:
2149:           - type: string
2150:             enum:
2151:             - ONLINE
2152:             - BREAK
2153:             - OFFLINE
2154:           - type: 'null'
2155:         directions:
2156:           type: array
2157:           items:
2158:             type: string
2159:         activeClaims:
2160:           type: integer
2161:           format: int32
2162:         maxActiveClaims:
2163:           type: integer
2164:           format: int32
2165:       required:
2166:       - id
2167:       - fullName
2168:       - availability
2169:       - directions
2170:       - activeClaims
2171:       - maxActiveClaims
2172:     DirectionDto:
2173:       type: object
2174:       properties:
2175:         code:
2176:           type: string
2177:         name:
2178:           type: string
2179:         description:
2180:           anyOf:
2181:           - type: string
2182:           - type: 'null'
2183:       required:
2184:       - code
2185:       - name
2186:       - description
2187:     ClaimCard:
2188:       type: object
2189:       properties:
2190:         id:
2191:           type: integer
2192:           format: int64
2193:         claimNumber:
2194:           type: string
2195:         status:
2196:           type: string
2197:           enum:
2198:           - DRAFT
2199:           - SUBMITTED
2200:           - NEEDS_INFO
2201:           - IN_ANALYSIS
2202:           - QUEUED
2203:           - ASSIGNED
2204:           - IN_REVIEW
2205:           - COMPLETED
2206:           - CANCELLED
2207:         statusTitle:
2208:           type: string
2209:         eventType:
2210:           anyOf:
2211:           - type: string
2212:           - type: 'null'
2213:         eventTypeName:
2214:           anyOf:
2215:           - type: string
2216:           - type: 'null'
2217:         eventAt:
2218:           anyOf:
2219:           - type: string
2220:           - type: 'null'
2221:         eventLocation:
2222:           anyOf:
2223:           - type: string
2224:           - type: 'null'
2225:         description:
2226:           anyOf:
2227:           - type: string
2228:           - type: 'null'
2229:         contactPhone:
2230:           anyOf:
2231:           - type: string
2232:           - type: 'null'
2233:         directionCode:
2234:           anyOf:
2235:           - type: string
2236:           - type: 'null'
2237:         priority:
2238:           anyOf:
2239:           - type: integer
2240:             format: int32
2241:           - type: 'null'
2242:         requiresManualReview:
2243:           type: boolean
2244:         assignedOperator:
2245:           anyOf:
2246:           - $ref: '#/components/schemas/UserDto'
2247:           - type: 'null'
2248:         duplicateOfClaimId:
2249:           anyOf:
2250:           - type: integer
2251:             format: int64
2252:           - type: 'null'
2253:         statusChangedAt:
2254:           type: string
2255:         dueAt:
2256:           anyOf:
2257:           - type: string
2258:           - type: 'null'
2259:         isOverdue:
2260:           type: boolean
2261:         details:
2262:           type: object
2263:           additionalProperties: true
2264:         submittedAt:
2265:           anyOf:
2266:           - type: string
2267:           - type: 'null'
2268:         createdAt:
2269:           type: string
2270:         updatedAt:
2271:           type: string
2272:         version:
2273:           type: integer
2274:           format: int32
2275:         client:
2276:           $ref: '#/components/schemas/UserDto'
2277:         policy:
2278:           anyOf:
2279:           - $ref: '#/components/schemas/PolicyDto'
2280:           - type: 'null'
2281:         participants:
2282:           type: array
2283:           items:
2284:             $ref: '#/components/schemas/ParticipantDto'
2285:         files:
2286:           type: array
2287:           items:
2288:             $ref: '#/components/schemas/OperatorFileDto'
2289:         decisions:
2290:           type: array
2291:           items:
2292:             $ref: '#/components/schemas/DecisionDto'
2293:         history:
2294:           type: array
2295:           items:
2296:             $ref: '#/components/schemas/StatusHistoryDto'
2297:         comments:
2298:           type: array
2299:           items:
2300:             $ref: '#/components/schemas/CommentDto'
2301:         infoRequests:
2302:           type: array
2303:           items:
2304:             $ref: '#/components/schemas/InfoRequestDto'
2305:       required:
2306:       - id
2307:       - claimNumber
2308:       - status
2309:       - statusTitle
2310:       - eventType
2311:       - eventTypeName
2312:       - eventAt
2313:       - eventLocation
2314:       - description
2315:       - contactPhone
2316:       - directionCode
2317:       - priority
2318:       - requiresManualReview
2319:       - assignedOperator
2320:       - duplicateOfClaimId
2321:       - statusChangedAt
2322:       - dueAt
2323:       - isOverdue
2324:       - details
2325:       - submittedAt
2326:       - createdAt
2327:       - updatedAt
2328:       - version
2329:       - client
2330:       - policy
2331:       - participants
2332:       - files
2333:       - decisions
2334:       - history
2335:       - comments
2336:       - infoRequests
2337:     OperatorFileDto:
2338:       type: object
2339:       properties:
2340:         file:
2341:           $ref: '#/components/schemas/ClaimFileDto'
2342:         analysisStatus:
2343:           type: string
2344:           enum:
2345:           - NOT_REQUIRED
2346:           - PENDING
2347:           - DONE
2348:           - FAILED
2349:         analysis:
2350:           anyOf:
2351:           - $ref: '#/components/schemas/ImageAnalysisDto'
2352:           - type: 'null'
2353:         foundInOtherClaim:
2354:           anyOf:
2355:           - $ref: '#/components/schemas/SimilarFileDto'
2356:           - type: 'null'
2357:       required:
2358:       - file
2359:       - analysisStatus
2360:       - analysis
2361:     ImageAnalysisDto:
2362:       type: object
2363:       properties:
2364:         modelVersion:
2365:           type: string
2366:         qualityOk:
2367:           type: boolean
2368:         qualityScore:
2369:           anyOf:
2370:           - type: number
2371:           - type: 'null'
2372:         qualityIssues:
2373:           type: array
2374:           items:
2375:             type: string
2376:         damageDetected:
2377:           anyOf:
2378:           - type: boolean
2379:           - type: 'null'
2380:         damageType:
2381:           anyOf:
2382:           - type: string
2383:           - type: 'null'
2384:         damageConfidence:
2385:           anyOf:
2386:           - type: number
2387:           - type: 'null'
2388:         carPart:
2389:           anyOf:
2390:           - type: string
2391:           - type: 'null'
2392:         damageArea:
2393:           anyOf:
2394:           - {}
2395:           - type: 'null'
2396:         createdAt:
2397:           type: string
2398:       required:
2399:       - modelVersion
2400:       - qualityOk
2401:       - qualityScore
2402:       - qualityIssues
2403:       - damageDetected
2404:       - damageType
2405:       - damageConfidence
2406:       - carPart
2407:       - damageArea
2408:       - createdAt
2409:     SimilarFileDto:
2410:       type: object
2411:       properties:
2412:         claimId:
2413:           type: integer
2414:           format: int64
2415:         claimNumber:
2416:           type: string
2417:         fileId:
2418:           type: integer
2419:           format: int64
2420:         match:
2421:           type: string
2422:           enum:
2423:           - EXACT
2424:           - SIMILAR
2425:       required:
2426:       - claimId
2427:       - claimNumber
2428:       - fileId
2429:       - match
2430:     DecisionDto:
2431:       type: object
2432:       properties:
2433:         id:
2434:           type: integer
2435:           format: int64
2436:         kind:
2437:           type: string
2438:           enum:
2439:           - COMPLETENESS
2440:           - DUPLICATE
2441:           - DAMAGE
2442:           - ROUTING
2443:           - PRIORITY
2444:           - REVIEW_RESULT
2445:         source:
2446:           type: string
2447:           enum:
2448:           - SYSTEM
2449:           - OPERATOR
2450:         action:
2451:           type: string
2452:           enum:
2453:           - SET
2454:           - CONFIRM
2455:           - OVERRIDE
2456:         value: {}
2457:         confidence:
2458:           anyOf:
2459:           - type: number
2460:           - type: 'null'
2461:         reason:
2462:           anyOf:
2463:           - type: string
2464:           - type: 'null'
2465:         ruleVersion:
2466:           anyOf:
2467:           - type: string
2468:           - type: 'null'
2469:         supersedesId:
2470:           anyOf:
2471:           - type: integer
2472:             format: int64
2473:           - type: 'null'
2474:         isCurrent:
2475:           type: boolean
2476:         createdBy:
2477:           anyOf:
2478:           - type: string
2479:           - type: 'null'
2480:         createdAt:
2481:           type: string
2482:       required:
2483:       - id
2484:       - kind
2485:       - source
2486:       - action
2487:       - value
2488:       - confidence
2489:       - reason
2490:       - ruleVersion
2491:       - supersedesId
2492:       - isCurrent
2493:       - createdBy
2494:       - createdAt
2495:     StatusHistoryDto:
2496:       type: object
2497:       properties:
2498:         fromStatus:
2499:           anyOf:
2500:           - type: string
2501:             enum:
2502:             - DRAFT
2503:             - SUBMITTED
2504:             - NEEDS_INFO
2505:             - IN_ANALYSIS
2506:             - QUEUED
2507:             - ASSIGNED
2508:             - IN_REVIEW
2509:             - COMPLETED
2510:             - CANCELLED
2511:           - type: 'null'
2512:         toStatus:
2513:           type: string
2514:           enum:
2515:           - DRAFT
2516:           - SUBMITTED
2517:           - NEEDS_INFO
2518:           - IN_ANALYSIS
2519:           - QUEUED
2520:           - ASSIGNED
2521:           - IN_REVIEW
2522:           - COMPLETED
2523:           - CANCELLED
2524:         actorType:
2525:           type: string
2526:           enum:
2527:           - SYSTEM
2528:           - CLIENT
2529:           - OPERATOR
2530:           - ADMIN
2531:         actorName:
2532:           anyOf:
2533:           - type: string
2534:           - type: 'null'
2535:         reason:
2536:           anyOf:
2537:           - type: string
2538:           - type: 'null'
2539:         clientTitle:
2540:           anyOf:
2541:           - type: string
2542:           - type: 'null'
2543:         clientComment:
2544:           anyOf:
2545:           - type: string
2546:           - type: 'null'
2547:         visibleToClient:
2548:           type: boolean
2549:         at:
2550:           type: string
2551:       required:
2552:       - fromStatus
2553:       - toStatus
2554:       - actorType
2555:       - actorName
2556:       - reason
2557:       - clientTitle
2558:       - clientComment
2559:       - visibleToClient
2560:       - at
2561:     CommentDto:
2562:       type: object
2563:       properties:
2564:         id:
2565:           type: integer
2566:           format: int64
2567:         authorName:
2568:           type: string
2569:         visibility:
2570:           type: string
2571:           enum:
2572:           - INTERNAL
2573:           - CLIENT
2574:         body:
2575:           type: string
2576:         createdAt:
2577:           type: string
2578:       required:
2579:       - id
2580:       - authorName
2581:       - visibility
2582:       - body
2583:       - createdAt
2584:     AvailabilityRequest:
2585:       type: object
2586:       properties:
2587:         availability:
2588:           type: string
2589:           enum:
2590:           - ONLINE
2591:           - BREAK
2592:           - OFFLINE
2593:       required:
2594:       - availability
2595:     ReleaseClaimRequest:
2596:       type: object
2597:       properties:
2598:         reason:
2599:           type: string
2600:       required:
2601:       - reason
2602:     AssignClaimRequest:
2603:       type: object
2604:       properties:
2605:         operatorId:
2606:           type: integer
2607:           format: int64
2608:         reason:
2609:           type: string
2610:       required:
2611:       - operatorId
2612:       - reason
2613:     ConfirmDecisionRequest:
2614:       type: object
2615:       properties:
2616:         kind:
2617:           type: string
2618:           enum:
2619:           - COMPLETENESS
2620:           - DUPLICATE
2621:           - DAMAGE
2622:           - ROUTING
2623:           - PRIORITY
2624:           - REVIEW_RESULT
2625:       required:
2626:       - kind
2627:     OverrideDecisionRequest:
2628:       type: object
2629:       properties:
2630:         kind:
2631:           type: string
2632:           enum:
2633:           - COMPLETENESS
2634:           - DUPLICATE
2635:           - DAMAGE
2636:           - ROUTING
2637:           - PRIORITY
2638:           - REVIEW_RESULT
2639:         reason:
2640:           type: string
2641:         priority:
2642:           anyOf:
2643:           - type: integer
2644:             format: int32
2645:           - type: 'null'
2646:         direction:
2647:           anyOf:
2648:           - type: string
2649:           - type: 'null'
2650:         damageType:
2651:           anyOf:
2652:           - type: string
2653:             enum:
2654:             - SCRATCH
2655:             - DENT
2656:             - BROKEN_GLASS
2657:             - BUMPER_DAMAGE
2658:             - HEADLIGHT_DAMAGE
2659:           - type: 'null'
2660:       required:
2661:       - kind
2662:       - reason
2663:     RequestMaterialsRequest:
2664:       type: object
2665:       properties:
2666:         message:
2667:           type: string
2668:         items:
2669:           type: array
2670:           items:
2671:             $ref: '#/components/schemas/RequestedMaterial'
2672:       required:
2673:       - message
2674:       - items
2675:     RequestedMaterial:
2676:       type: object
2677:       properties:
2678:         documentType:
2679:           anyOf:
2680:           - type: string
2681:           - type: 'null'
2682:         fieldName:
2683:           anyOf:
2684:           - type: string
2685:           - type: 'null'
2686:         fileId:
2687:           anyOf:
2688:           - type: integer
2689:             format: int64
2690:           - type: 'null'
2691:         minCount:
2692:           type: integer
2693:           format: int32
2694:         comment:
2695:           type: string
2696:       required:
2697:       - comment
2698:     ReviewResultRequest:
2699:       type: object
2700:       properties:
2701:         summary:
2702:           type: string
2703:         clientComment:
2704:           type: string
2705:       required:
2706:       - summary
2707:       - clientComment
2708:     CancelClaimRequest:
2709:       type: object
2710:       properties:
2711:         reason:
2712:           type: string
2713:         clientComment:
2714:           type: string
2715:       required:
2716:       - reason
2717:       - clientComment
2718:     DashboardDto:
2719:       type: object
2720:       properties:
2721:         generatedAt:
2722:           type: string
2723:         queues:
2724:           type: array
2725:           items:
2726:             $ref: '#/components/schemas/QueueLoadDto'
2727:         operators:
2728:           type: array
2729:           items:
2730:             $ref: '#/components/schemas/OperatorDto'
2731:         metrics:
2732:           $ref: '#/components/schemas/ProcessingMetricsDto'
2733:         overloadWarning:
2734:           type: boolean
2735:         recommendations:
2736:           type: array
2737:           items:
2738:             $ref: '#/components/schemas/DashboardRecommendation'
2739:         queuedThreshold:
2740:           type: integer
2741:           format: int32
2742:         overdueThreshold:
2743:           type: integer
2744:           format: int32
2745:       required:
2746:       - generatedAt
2747:       - queues
2748:       - operators
2749:       - metrics
2750:       - overloadWarning
2751:       - recommendations
2752:       - queuedThreshold
2753:       - overdueThreshold
2754:     QueueLoadDto:
2755:       type: object
2756:       properties:
2757:         directionCode:
2758:           type: string
2759:         queued:
2760:           type: integer
2761:           format: int64
2762:         queuedUrgent:
2763:           type: integer
2764:           format: int64
2765:         overdue:
2766:           type: integer
2767:           format: int64
2768:         oldestQueuedAt:
2769:           anyOf:
2770:           - type: string
2771:           - type: 'null'
2772:         overloadWarning:
2773:           type: boolean
2774:       required:
2775:       - directionCode
2776:       - queued
2777:       - queuedUrgent
2778:       - overdue
2779:       - oldestQueuedAt
2780:     ProcessingMetricsDto:
2781:       type: object
2782:       properties:
2783:         submittedClaims:
2784:           type: integer
2785:           format: int64
2786:         assignedSamples:
2787:           type: integer
2788:           format: int64
2789:         averageFirstAssignmentSeconds:
2790:           anyOf:
2791:           - type: number
2792:           - type: 'null'
2793:         completedSamples:
2794:           type: integer
2795:           format: int64
2796:         averageCompletionSeconds:
2797:           anyOf:
2798:           - type: number
2799:           - type: 'null'
2800:         needsInfoClaims:
2801:           type: integer
2802:           format: int64
2803:         needsInfoShare:
2804:           anyOf:
2805:           - type: number
2806:           - type: 'null'
2807:       required:
2808:       - submittedClaims
2809:       - assignedSamples
2810:       - averageFirstAssignmentSeconds
2811:       - completedSamples
2812:       - averageCompletionSeconds
2813:       - needsInfoClaims
2814:       - needsInfoShare
2815:     DashboardRecommendation:
2816:       type: object
2817:       properties:
2818:         code:
2819:           type: string
2820:         directionCode:
2821:           type: string
2822:         message:
2823:           type: string
2824:       required:
2825:       - code
2826:       - directionCode
2827:       - message
2828:     Page:
2829:       type: object
2830:       properties:
2831:         items:
2832:           type: array
2833:           items:
2834:             $ref: '#/components/schemas/QueueItem'
2835:         total:
2836:           type: integer
2837:           format: int64
2838:         limit:
2839:           type: integer
2840:           format: int32
2841:         offset:
2842:           type: integer
2843:           format: int64
2844:       required:
2845:       - items
2846:       - total
2847:       - limit
2848:       - offset
2849:     QueueItem:
2850:       type: object
2851:       properties:
2852:         id:
2853:           type: integer
2854:           format: int64
2855:         claimNumber:
2856:           type: string
2857:         status:
2858:           type: string
2859:           enum:
2860:           - DRAFT
2861:           - SUBMITTED
2862:           - NEEDS_INFO
2863:           - IN_ANALYSIS
2864:           - QUEUED
2865:           - ASSIGNED
2866:           - IN_REVIEW
2867:           - COMPLETED
2868:           - CANCELLED
2869:         directionCode:
2870:           anyOf:
2871:           - type: string
2872:           - type: 'null'
2873:         directionName:
2874:           anyOf:
2875:           - type: string
2876:           - type: 'null'
2877:         priority:
2878:           anyOf:
2879:           - type: integer
2880:             format: int32
2881:           - type: 'null'
2882:         requiresManualReview:
2883:           type: boolean
2884:         eventType:
2885:           anyOf:
2886:           - type: string
2887:           - type: 'null'
2888:         eventTypeName:
2889:           anyOf:
2890:           - type: string
2891:           - type: 'null'
2892:         clientName:
2893:           type: string
2894:         policyNumber:
2895:           anyOf:
2896:           - type: string
2897:           - type: 'null'
2898:         assignedOperatorId:
2899:           anyOf:
2900:           - type: integer
2901:             format: int64
2902:           - type: 'null'
2903:         assignedOperatorName:
2904:           anyOf:
2905:           - type: string
2906:           - type: 'null'
2907:         submittedAt:
2908:           anyOf:
2909:           - type: string
2910:           - type: 'null'
2911:         createdAt:
2912:           type: string
2913:         statusChangedAt:
2914:           type: string
2915:         dueAt:
2916:           anyOf:
2917:           - type: string
2918:           - type: 'null'
2919:         isOverdue:
2920:           type: boolean
2921:         filesCount:
2922:           type: integer
2923:           format: int64
2924:         analysesPending:
2925:           type: integer
2926:           format: int64
2927:         hasDuplicate:
2928:           type: boolean
2929:         updatedAt:
2930:           type: string
2931:       required:
2932:       - id
2933:       - claimNumber
2934:       - status
2935:       - directionCode
2936:       - directionName
2937:       - priority
2938:       - requiresManualReview
2939:       - eventType
2940:       - eventTypeName
2941:       - clientName
2942:       - policyNumber
2943:       - assignedOperatorId
2944:       - assignedOperatorName
2945:       - submittedAt
2946:       - createdAt
2947:       - statusChangedAt
2948:       - dueAt
2949:       - isOverdue
2950:       - filesCount
2951:       - analysesPending
2952:       - hasDuplicate
2953:       - updatedAt
2954:   securitySchemes:
2955:     MobileBearer:
2956:       type: http
2957:       scheme: bearer
2958:       bearerFormat: JWT
2959:       description: JWT мобильного входа
2960:     OperatorBearer:
2961:       type: http
2962:       scheme: bearer
2963:       bearerFormat: JWT
2964:       description: JWT веб-входа; для dashboard и assign требуется ADMIN
````

## File: docs/OPERATOR_ACTIONS.md
````markdown
 1: # Шаг 6: действия оператора
 2: 
 3: Все пути ниже начинаются с `/api/operator/claims/{id}`. Запросы защищены JWT оператора; ответы при успехе — `200` и обновлённый `ClaimCard`. DTO — `core/api/operator/OperatorActions.kt`, пути — `OperatorApi`.
 4: 
 5: | Метод и путь | Тело | Условия |
 6: |---|---|---|
 7: | POST `/request-materials` | `message`, `items` | Только назначенный оператор, IN_REVIEW → NEEDS_INFO |
 8: | PUT `/review-result` | `summary`, `clientComment` | Только назначенный оператор, IN_REVIEW; сохраняет REVIEW_RESULT без смены статуса |
 9: | POST `/complete` | Нет | Только назначенный оператор; IN_REVIEW → COMPLETED; нужен итог текущего раунда рассмотрения |
10: | POST `/cancel` | `reason`, `clientComment` | Назначенный оператор или администратор; разрешённые переходы проверяет FSM |
11: 
12: `summary` и `reason` — внутренние тексты. Клиент получает `message` запроса и `clientComment` при завершении/закрытии. Строки обязательны, после trim — 1–4000 символов. Итог описывает проверку материалов, а не выплату.
13: 
14: ## Запрос уточнений
15: 
16: ```json
17: {
18:   "message": "Уточните обстоятельства и приложите снимки",
19:   "items": [
20:     {"fieldName": "description", "comment": "Укажите, как появилось повреждение"},
21:     {"documentType": "DAMAGE_PHOTO", "minCount": 1, "comment": "Добавьте общий вид автомобиля"},
22:     {"documentType": "DAMAGE_PHOTO", "fileId": 42, "comment": "Замените этот снимок более чётким"}
23:   ]
24: }
25: ```
26: 
27: - `fieldName` или `documentType`: ровно одно. Имена полей берутся из формы выбранного типа события. `fileId` относится к этому же обращению и типу документа.
28: - Без `fileId` количество `minCount` означает **новые принятые файлы после запроса**, старые фото не засчитываются. С `fileId` требуется замена именно этого файла через `replacesFileId`; `minCount = 1`.
29: - Для поля требуется ответ клиента через PATCH после запроса (можно подтвердить прежнее значение). Пустой ответ не засчитывается. Разрешено менять только запрошенные поля.
30: - 1–30 пунктов; дубли пунктов и запрос, превышающий лимит вложений, отклоняются с 400. Один файл не засчитывается одновременно как замена и дополнительное фото.
31: - Повторный submit без выполнения пунктов возвращает 409 и сохраняет запрос. После submit запрос остаётся OPEN до проверки фото. Если ML отверг новую фотографию, обращение возвращается в NEEDS_INFO с тем же запросом.
32: - Недоступность анализа не блокирует ручное рассмотрение: при принятом формате файла сохраняется существующий сценарий FAILED → ручная проверка.
33: 
34: ## Итог и закрытие
35: 
36: ```json
37: {"summary":"Материалы проверены специалистом","clientComment":"Рассмотрение материалов завершено"}
38: ```
39: 
40: Повторное сохранение создаёт новое решение с `supersedesId`; прежний итог остаётся в истории. После нового раунда уточнений требуется новый итог. Повторное завершение или неподходящий статус — 409. Действие другого оператора — 403, клиентский токен — 401, чужой файл в запросе — 400 без раскрытия сведений о нём.
41: 
42: Закрытие без обработки требует отдельного текста для клиента и внутренней причины. Оператор может закрыть свои ASSIGNED, IN_REVIEW, NEEDS_INFO. Администратор дополнительно может закрыть QUEUED и IN_ANALYSIS. DRAFT сотрудникам недоступен. Закрытие отменяет открытый запрос уточнений.
43: 
44: При переходе в NEEDS_INFO, COMPLETED или CANCELLED освобождается активное место оператора; если автоназначение включено и оператор ONLINE, ему предлагается следующее обращение. Историческое назначение сохраняется в журнале. При повторном выходе в QUEUED старое назначение снимается, чтобы обращение оставалось доступным общей очереди; автоназначение может вернуть его прежнему оператору. Все записи действия и переход статуса выполняются в транзакции.
45: 
46: ## Организация кода
47: 
48: - `operator/actions/OperatorActionRoutes` — HTTP.
49: - `operator/actions/OperatorActionsService` — транзакции действий, права, результат и переходы.
50: - `operator/actions/MaterialsRequestValidator` — проверка параметров запроса.
51: - `claims/ManualMaterialsRepository` — запись/поиск ручного запроса.
52: - `claims/ManualMaterialsChecker` — выполнение пунктов запроса при отправке и маршрутизации.
53: - `ClaimIntake`, `ClaimStatusService`, `ClaimDecisionWriter`, `AutoAssigner` — общие существующие компоненты.
54: 
55: Новые миграции не требуются: используется схема V7. Уведомления (шаг 7) пока не реализованы; клиент читает карточку и временную шкалу.
56: 
57: ## Postman
58: 
59: Войдите оператором, возьмите обращение и начните рассмотрение. В отдельной папке «6. Действия оператора» укажите `actionClaimId`. По умолчанию запросы пропускаются в Runner, пока `runOperatorActions` не равен `true`. Запускайте действия по одному: запрос уточнений, завершение и отмена — разные ветви сценария. Для завершения сначала выполните PUT `/review-result`.
````

## File: docs/S3_STORAGE.md
````markdown
 1: # Вложения в Cloud.ru Object Storage
 2: 
 3: Сервер загружает, читает и удаляет объекты через `FileStorage`. PostgreSQL хранит ключ вида
 4: `claims/{claimId}/{uuid}.{ext}` и метаданные. Клиент и оператор продолжают скачивать вложения
 5: через авторизованные маршруты бэкенда. OpenAPI и коллекция Postman подходят без изменений.
 6: 
 7: ## Конфигурация
 8: 
 9: Создайте закрытый бакет и сервисный аккаунт. Ключу нужны операции `GetObject`, `PutObject`
10: и `DeleteObject` для объектов этого бакета. В Cloud.ru задайте роли только на нужный бакет и
11: ограничьте их политикой доступа до этих операций. Публичный доступ к бакету оставьте выключенным.
12: 
13: Задайте параметры в общем `backend/.env` по шаблону `.env.example`. Docker Compose читает `.env` автоматически.
14: 
15: | Переменная | Значение |
16: | --- | --- |
17: | `STORAGE_PROVIDER` | `s3`. Если не задана, используется `local`. |
18: | `S3_ENDPOINT` | `https://s3.cloud.ru` |
19: | `S3_REGION` | `ru-central-1` |
20: | `S3_BUCKET` | Имя закрытого бакета. |
21: | `S3_ACCESS_KEY_ID` | `<tenant_id>:<key_id>` из Cloud.ru. |
22: | `S3_SECRET_ACCESS_KEY` | Key Secret сервисного аккаунта. |
23: | `S3_PATH_STYLE` | `true` для адресации бакета по пути. |
24: | `S3_TIMEOUT_SECONDS` | Таймаут запроса в секундах. По умолчанию `30`. |
25: | `S3_CONNECT_TIMEOUT_SECONDS` | Таймаут соединения в секундах. По умолчанию `5`. |
26: | `POSTGRES_HOST_PORT` | `15432`, если порт `5432` занят. Внутренний порт в Docker остаётся `5432`. |
27: 
28: `S3_ACCESS_KEY_ID` состоит из ID тенанта и ID ключа сервисного аккаунта, разделённых двоеточием
29: (`<tenant_id>:<key_id>`). В `S3_SECRET_ACCESS_KEY` запишите секретную часть той же пары.
30: Сервер подписывает ею запросы в бакет. Храните значения в `.env`, который игнорируется Git.
31: [Ключ для S3 API](https://cloud.ru/docs/s3e/ug/topics/api__api-key) ·
32: [SDK для Java](https://cloud.ru/docs/s3e/ug/topics/tools__sdk-java) ·
33: [Политика бакета](https://cloud.ru/docs/s3e/ug/topics/security__bucketpolicy)
34: 
35: Для IntelliJ передайте параметры S3 в окружение конфигурации `ApplicationKt`.
36: `DB_URL` должен указывать на выбранный порт PostgreSQL.
37: 
38: ## Запуск в Docker
39: 
40: В каталоге `backend` выполните команды.
41: 
42: ```sh
43: ./gradlew :server:buildFatJar
44: docker compose --profile app up -d --build
45: curl -fsS http://127.0.0.1:8080/health
46: ```
47: 
48: Для ранее созданного демоокружения задайте `COMPOSE_PROJECT_NAME=tinsurance-s3` в `.env`.
49: Compose выберет его контейнеры и том PostgreSQL. При переключении рабочей базы на S3 заранее
50: скопируйте её вложения в бакет с сохранением ключей из `claim_files.storage_key`.
51: 
52: Встроенная проверка качества фото читает объекты через тот же `FileStorage`. Если включён
53: внешний `ML_URL`, его сервису нужен доступ на чтение из этого бакета по `storage_key`:
54: см. [ML_CONTRACT.md](ML_CONTRACT.md).
````

## File: gradle/libs.versions.toml
````toml
 1: [versions]
 2: agp = "9.1.1"
 3: android-compileSdk = "37"
 4: android-minSdk = "24"
 5: android-targetSdk = "37"
 6: androidx-activity = "1.13.0"
 7: androidx-appcompat = "1.8.0"
 8: androidx-core = "1.19.1"
 9: androidx-espresso = "3.7.0"
10: androidx-lifecycle = "2.11.0"
11: androidx-testExt = "1.3.0"
12: composeMultiplatform = "1.12.1"
13: junit = "4.13.2"
14: kotlin = "2.4.20"
15: ktor = "3.6.0"
16: logback = "1.6.5"
17: material3 = "1.12.0-alpha03"
18: exposed = "1.5.1"
19: postgresql = "42.7.14"
20: hikari = "7.1.0"
21: flyway = "13.10.0"
22: embeddedPostgres = "2.2.2"
23: embeddedPostgresBinaries = "16.15.0"
24: bcrypt = "0.10.2"
25: kotlinxSerialization = "1.11.0"
26: 
27: awsSdk = "2.57.13"
28: 
29: [libraries]
30: aws-s3 = { module = "software.amazon.awssdk:s3", version.ref = "awsSdk" }
31: aws-urlConnection = { module = "software.amazon.awssdk:url-connection-client", version.ref = "awsSdk" }
32: kotlin-test = { module = "org.jetbrains.kotlin:kotlin-test", version.ref = "kotlin" }
33: kotlin-testJunit = { module = "org.jetbrains.kotlin:kotlin-test-junit", version.ref = "kotlin" }
34: junit = { module = "junit:junit", version.ref = "junit" }
35: androidx-core-ktx = { module = "androidx.core:core-ktx", version.ref = "androidx-core" }
36: androidx-testExt-junit = { module = "androidx.test.ext:junit", version.ref = "androidx-testExt" }
37: androidx-espresso-core = { module = "androidx.test.espresso:espresso-core", version.ref = "androidx-espresso" }
38: androidx-appcompat = { module = "androidx.appcompat:appcompat", version.ref = "androidx-appcompat" }
39: androidx-activity-compose = { module = "androidx.activity:activity-compose", version.ref = "androidx-activity" }
40: compose-uiTooling = { module = "org.jetbrains.compose.ui:ui-tooling", version.ref = "composeMultiplatform" }
41: androidx-lifecycle-viewmodelCompose = { module = "org.jetbrains.androidx.lifecycle:lifecycle-viewmodel-compose", version.ref = "androidx-lifecycle" }
42: androidx-lifecycle-runtimeCompose = { module = "org.jetbrains.androidx.lifecycle:lifecycle-runtime-compose", version.ref = "androidx-lifecycle" }
43: compose-runtime = { module = "org.jetbrains.compose.runtime:runtime", version.ref = "composeMultiplatform" }
44: compose-foundation = { module = "org.jetbrains.compose.foundation:foundation", version.ref = "composeMultiplatform" }
45: compose-material3 = { module = "org.jetbrains.compose.material3:material3", version.ref = "material3" }
46: compose-ui = { module = "org.jetbrains.compose.ui:ui", version.ref = "composeMultiplatform" }
47: compose-components-resources = { module = "org.jetbrains.compose.components:components-resources", version.ref = "composeMultiplatform" }
48: compose-uiToolingPreview = { module = "org.jetbrains.compose.ui:ui-tooling-preview", version.ref = "composeMultiplatform" }
49: logback = { module = "ch.qos.logback:logback-classic", version.ref = "logback" }
50: ktor-serverCore = { module = "io.ktor:ktor-server-core-jvm", version.ref = "ktor" }
51: ktor-serverNetty = { module = "io.ktor:ktor-server-netty-jvm", version.ref = "ktor" }
52: ktor-clientContentNegotiation = { module = "io.ktor:ktor-client-content-negotiation-jvm", version.ref = "ktor" }
53: ktor-serverTestHost = { module = "io.ktor:ktor-server-test-host-jvm", version.ref = "ktor" }
54: ktor-serverConfigYaml = { module = "io.ktor:ktor-server-config-yaml-jvm", version.ref = "ktor" }
55: ktor-serverContentNegotiation = { module = "io.ktor:ktor-server-content-negotiation-jvm", version.ref = "ktor" }
56: ktor-serverStatusPages = { module = "io.ktor:ktor-server-status-pages-jvm", version.ref = "ktor" }
57: ktor-serverCallLogging = { module = "io.ktor:ktor-server-call-logging-jvm", version.ref = "ktor" }
58: ktor-serverAuth = { module = "io.ktor:ktor-server-auth-jvm", version.ref = "ktor" }
59: ktor-serverAuthJwt = { module = "io.ktor:ktor-server-auth-jwt-jvm", version.ref = "ktor" }
60: ktor-serverRateLimit = { module = "io.ktor:ktor-server-rate-limit-jvm", version.ref = "ktor" }
61: ktor-serverBodyLimit = { module = "io.ktor:ktor-server-body-limit-jvm", version.ref = "ktor" }
62: ktor-serverCors = { module = "io.ktor:ktor-server-cors-jvm", version.ref = "ktor" }
63: ktor-serializationKotlinxJson = { module = "io.ktor:ktor-serialization-kotlinx-json-jvm", version.ref = "ktor" }
64: bcrypt = { module = "at.favre.lib:bcrypt", version.ref = "bcrypt" }
65: kotlinx-serializationJson = { module = "org.jetbrains.kotlinx:kotlinx-serialization-json", version.ref = "kotlinxSerialization" }
66: exposed-core = { module = "org.jetbrains.exposed:exposed-core", version.ref = "exposed" }
67: exposed-jdbc = { module = "org.jetbrains.exposed:exposed-jdbc", version.ref = "exposed" }
68: exposed-javaTime = { module = "org.jetbrains.exposed:exposed-java-time", version.ref = "exposed" }
69: exposed-json = { module = "org.jetbrains.exposed:exposed-json", version.ref = "exposed" }
70: postgresql = { module = "org.postgresql:postgresql", version.ref = "postgresql" }
71: hikari = { module = "com.zaxxer:HikariCP", version.ref = "hikari" }
72: flyway-core = { module = "org.flywaydb:flyway-core", version.ref = "flyway" }
73: flyway-postgresql = { module = "org.flywaydb:flyway-database-postgresql", version.ref = "flyway" }
74: embeddedPostgres = { module = "io.zonky.test:embedded-postgres", version.ref = "embeddedPostgres" }
75: embeddedPostgres-binariesBom = { module = "io.zonky.test.postgres:embedded-postgres-binaries-bom", version.ref = "embeddedPostgresBinaries" }
76: 
77: [plugins]
78: androidApplication = { id = "com.android.application", version.ref = "agp" }
79: androidMultiplatformLibrary = { id = "com.android.kotlin.multiplatform.library", version.ref = "agp" }
80: composeMultiplatform = { id = "org.jetbrains.compose", version.ref = "composeMultiplatform" }
81: composeCompiler = { id = "org.jetbrains.kotlin.plugin.compose", version.ref = "kotlin" }
82: kotlinJvm = { id = "org.jetbrains.kotlin.jvm", version.ref = "kotlin" }
83: kotlinMultiplatform = { id = "org.jetbrains.kotlin.multiplatform", version.ref = "kotlin" }
84: kotlinSerialization = { id = "org.jetbrains.kotlin.plugin.serialization", version.ref = "kotlin" }
85: ktor = { id = "io.ktor.plugin", version.ref = "ktor" }
````

## File: server/src/main/kotlin/ru/tinsurance/server/analysis/AnalysisConfig.kt
````kotlin
 1: package ru.tinsurance.server.analysis
 2: 
 3: import io.ktor.server.config.*
 4: import ru.tinsurance.server.common.minutes
 5: import ru.tinsurance.server.common.seconds
 6: import ru.tinsurance.server.common.string
 7: import ru.tinsurance.server.common.stringOrNull
 8: import java.time.Duration
 9: 
10: data class AnalysisConfig(
11:     /** адрес ML-сервиса; null — локальная проверка качества без классификации повреждений */
12:     val mlUrl: String?,
13:     /** раздел 6.5: ML-сервис не ответил за 10 с — задача повторяется */
14:     val timeout: Duration,
15:     val modelVersion: String,
16:     /** раздел 6.5: паузы между повторами 30 / 90 / 270 с, потом — «анализ недоступен» */
17:     val retryDelays: List<Duration>,
18:     /** сколько обращение ждёт анализ фото, прежде чем уйти оператору без него */
19:     val maxWait: Duration,
20:     /** как часто задача ROUTE_CLAIM перепроверяет, закончен ли анализ (завершение анализа будит её раньше) */
21:     val routeRecheck: Duration,
22: ) {
23:     fun retryDelay(attempt: Int): Duration = retryDelays.getOrElse(attempt - 1) { retryDelays.last() }
24: 
25:     companion object {
26:         fun from(config: ApplicationConfig) = AnalysisConfig(
27:             mlUrl = config.stringOrNull("analysis.mlUrl")?.trim(),
28:             timeout = config.seconds("analysis.timeoutSeconds", 10),
29:             modelVersion = config.string("analysis.modelVersion", "latest"),
30:             retryDelays = config.string("analysis.retryDelaysSeconds", "30,90,270")
31:                 .split(',').map { Duration.ofSeconds(it.trim().toLong()) },
32:             maxWait = config.minutes("analysis.maxWaitMinutes", 15),
33:             routeRecheck = config.seconds("analysis.routeRecheckSeconds", 30),
34:         )
35:     }
36: }
````

## File: server/src/main/kotlin/ru/tinsurance/server/analysis/AnalyzeImageHandler.kt
````kotlin
  1: package ru.tinsurance.server.analysis
  2: 
  3: import kotlinx.serialization.json.add
  4: import kotlinx.serialization.json.buildJsonObject
  5: import kotlinx.serialization.json.put
  6: import kotlinx.serialization.json.putJsonArray
  7: import org.jetbrains.exposed.v1.core.JoinType
  8: import org.jetbrains.exposed.v1.core.and
  9: import org.jetbrains.exposed.v1.core.eq
 10: import org.jetbrains.exposed.v1.jdbc.Database
 11: import org.jetbrains.exposed.v1.jdbc.select
 12: import org.jetbrains.exposed.v1.jdbc.selectAll
 13: import org.jetbrains.exposed.v1.jdbc.update
 14: import ru.tinsurance.api.AnalysisStatus
 15: import ru.tinsurance.api.ClaimStatus
 16: import ru.tinsurance.api.FileStatus
 17: import ru.tinsurance.api.RejectionReason
 18: import ru.tinsurance.server.claims.Actor
 19: import ru.tinsurance.server.claims.AuditEntity
 20: import ru.tinsurance.server.claims.AuditWriter
 21: import ru.tinsurance.server.claims.ClaimRepository
 22: import ru.tinsurance.server.common.tx
 23: import ru.tinsurance.server.db.ClaimFiles
 24: import ru.tinsurance.server.db.Claims
 25: import ru.tinsurance.server.jobs.*
 26: import java.time.OffsetDateTime
 27: 
 28: /**
 29:  * Задача ANALYZE_IMAGE: фото → ML-сервис (или локальная проверка) → image_analyses.
 30:  * Непригодное фото, пока клиент может его заменить, отклоняется с подсказкой.
 31:  * Если анализ так и не удался — FAILED, и обращение уходит оператору без него.
 32:  */
 33: class AnalyzeImageHandler(
 34:     private val db: Database,
 35:     private val analyzer: ImageAnalyzer,
 36:     private val config: AnalysisConfig,
 37: ) : JobHandler {
 38:     override val type = JobType.ANALYZE_IMAGE
 39: 
 40:     private class Target(val request: AnalysisRequest, val fileStatus: FileStatus, val analysisStatus: AnalysisStatus)
 41: 
 42:     override suspend fun handle(job: Job): JobOutcome {
 43:         val target = db.tx { load(job.long("fileId")) } ?: return JobOutcome.Done
 44:         // файл заменили или уже проанализировали
 45:         if (target.fileStatus != FileStatus.ACCEPTED || target.analysisStatus != AnalysisStatus.PENDING) return JobOutcome.Done
 46: 
 47:         val result = try {
 48:             analyzer.analyze(target.request)
 49:         } catch (e: AnalyzerUnavailableException) {
 50:             return JobOutcome.Retry(e.message.orEmpty(), config.retryDelay(job.attempts))
 51:         } catch (e: AnalyzerRejectedException) {
 52:             return JobOutcome.Failed(e.message.orEmpty())
 53:         }
 54:         db.tx { save(target.request, result) }
 55:         return JobOutcome.Done
 56:     }
 57: 
 58:     override suspend fun giveUp(job: Job, error: String) {
 59:         val fileId = job.long("fileId")
 60:         db.tx {
 61:             val claimId = ClaimFiles.select(ClaimFiles.claimId).where { ClaimFiles.id eq fileId }.singleOrNull()?.get(ClaimFiles.claimId)
 62:                 ?: return@tx
 63:             setAnalysisStatus(fileId, AnalysisStatus.FAILED)
 64:             AuditWriter.record(claimId, AuditEntity.FILE, fileId, "ANALYSIS_FAILED", Actor.SYSTEM, buildJsonObject { put("error", error.take(300)) })
 65:             JobQueue.wakeUp(this, JobType.ROUTE_CLAIM, "claimId", claimId)
 66:         }
 67:     }
 68: 
 69:     private fun load(fileId: Long): Target? =
 70:         ClaimFiles.join(Claims, JoinType.INNER, ClaimFiles.claimId, Claims.id)
 71:             .selectAll()
 72:             .where { ClaimFiles.id eq fileId }
 73:             .singleOrNull()
 74:             ?.let {
 75:                 Target(
 76:                     request = AnalysisRequest(fileId, it[ClaimFiles.claimId], it[ClaimFiles.storageKey], it[ClaimFiles.documentType], it[Claims.eventType]),
 77:                     fileStatus = it[ClaimFiles.status],
 78:                     analysisStatus = it[ClaimFiles.analysisStatus],
 79:                 )
 80:             }
 81: 
 82:     /** Блокировка обращения упорядочивает анализ с отправкой и маршрутизацией: статус читается актуальный. */
 83:     private fun org.jetbrains.exposed.v1.jdbc.JdbcTransaction.save(request: AnalysisRequest, result: AnalysisResult) {
 84:         val claimStatus = ClaimRepository.findForUpdate(request.claimId)?.get(Claims.status) ?: return
 85:         ImageAnalysisRepository.insert(request.fileId, result, OffsetDateTime.now())
 86:         setAnalysisStatus(request.fileId, AnalysisStatus.DONE)
 87:         // пока клиент может заменить фото, непригодное отклоняется; у оператора — только показывается в карточке
 88:         if (!result.qualityAcceptable && claimStatus in REPLACEABLE) reject(request, result)
 89:         JobQueue.wakeUp(this, JobType.ROUTE_CLAIM, "claimId", request.claimId)
 90:     }
 91: 
 92:     private fun reject(request: AnalysisRequest, result: AnalysisResult) {
 93:         ClaimFiles.update({ (ClaimFiles.id eq request.fileId) and (ClaimFiles.status eq FileStatus.ACCEPTED) }) {
 94:             it[status] = FileStatus.REJECTED
 95:             it[rejectionReason] = RejectionReason.LOW_QUALITY
 96:         }
 97:         AuditWriter.record(request.claimId, AuditEntity.FILE, request.fileId, "FILE_REJECTED", Actor.SYSTEM, buildJsonObject {
 98:             put("reason", RejectionReason.LOW_QUALITY.name)
 99:             putJsonArray("issues") { result.qualityIssues.forEach { add(it) } }
100:             put("modelVersion", result.modelVersion)
101:         })
102:     }
103: 
104:     private fun setAnalysisStatus(fileId: Long, status: AnalysisStatus) {
105:         ClaimFiles.update({ (ClaimFiles.id eq fileId) and (ClaimFiles.analysisStatus eq AnalysisStatus.PENDING) }) {
106:             it[analysisStatus] = status
107:         }
108:     }
109: 
110:     private companion object {
111:         val REPLACEABLE = setOf(ClaimStatus.DRAFT, ClaimStatus.NEEDS_INFO, ClaimStatus.SUBMITTED, ClaimStatus.IN_ANALYSIS)
112:     }
113: }
````

## File: server/src/main/kotlin/ru/tinsurance/server/analysis/HttpImageAnalyzer.kt
````kotlin
 1: package ru.tinsurance.server.analysis
 2: 
 3: import kotlinx.coroutines.future.await
 4: import kotlinx.serialization.json.*
 5: import java.io.IOException
 6: import java.net.URI
 7: import java.net.http.HttpClient
 8: import java.net.http.HttpRequest
 9: import java.net.http.HttpResponse
10: import java.net.http.HttpTimeoutException
11: import java.time.Duration
12: 
13: /**
14:  * Клиент ML Image Service: POST {mlUrl}/analyze (раздел 6.2 требований).
15:  * Сервис читает файл сам по storage_key.
16:  * Ошибки делятся на «повторить позже» (недоступен, перегружен, нет ответа за 10 с) и «повтор не поможет».
17:  */
18: class HttpImageAnalyzer(
19:     baseUrl: String,
20:     private val timeout: Duration,
21:     private val modelVersion: String,
22: ) : ImageAnalyzer {
23:     private val endpoint = URI(baseUrl.trimEnd('/') + "/analyze")
24:     private val client = HttpClient.newBuilder().connectTimeout(timeout).build()
25: 
26:     override suspend fun analyze(request: AnalysisRequest): AnalysisResult {
27:         val body = buildJsonObject {
28:             put("document_id", request.fileId.toString())
29:             put("claim_id", request.claimId.toString())
30:             put("storage_key", request.storageKey)
31:             put("model_version", modelVersion)
32:             put("document_type", request.documentType)
33:             request.eventType?.let { put("event_type", it) }
34:         }
35:         val httpRequest = HttpRequest.newBuilder(endpoint)
36:             .timeout(timeout)
37:             .header("Content-Type", "application/json")
38:             .POST(HttpRequest.BodyPublishers.ofString(body.toString()))
39:             .build()
40: 
41:         val response = try {
42:             client.sendAsync(httpRequest, HttpResponse.BodyHandlers.ofString()).await()
43:         } catch (e: HttpTimeoutException) {
44:             throw AnalyzerUnavailableException("ML-сервис не ответил за ${timeout.seconds} с")
45:         } catch (e: IOException) {
46:             throw AnalyzerUnavailableException("ML-сервис недоступен: ${e.message}")
47:         }
48: 
49:         val status = response.statusCode()
50:         val json = runCatching { Json.parseToJsonElement(response.body()) as? JsonObject }.getOrNull()
51:         return when {
52:             status == 200 && json != null -> MlResponse.parse(json)
53:             // раздел 6.2: 422 с телом — фото непригодно, это тоже результат анализа
54:             status == 422 && json != null && MlResponse.hasQuality(json) -> MlResponse.parse(json)
55:             status == 429 || status == 503 || status >= 500 ->
56:                 throw AnalyzerUnavailableException("ML-сервис ответил $status")
57:             else -> throw AnalyzerRejectedException("ML-сервис ответил $status: ${response.body().take(300)}")
58:         }
59:     }
60: }
````

## File: server/src/main/kotlin/ru/tinsurance/server/analysis/ImageAnalysisRepository.kt
````kotlin
 1: package ru.tinsurance.server.analysis
 2: 
 3: import org.jetbrains.exposed.v1.core.ResultRow
 4: import org.jetbrains.exposed.v1.core.SortOrder
 5: import org.jetbrains.exposed.v1.core.inList
 6: import org.jetbrains.exposed.v1.jdbc.insert
 7: import org.jetbrains.exposed.v1.jdbc.selectAll
 8: import ru.tinsurance.api.operator.ImageAnalysisDto
 9: import ru.tinsurance.server.common.iso
10: import ru.tinsurance.server.db.ImageAnalyses
11: import java.time.OffsetDateTime
12: 
13: /** Результаты анализа фото. Вызывается внутри транзакции. */
14: object ImageAnalysisRepository {
15: 
16:     /** Последний анализ каждого файла. */
17:     fun latestByFile(fileIds: Collection<Long>): Map<Long, ResultRow> =
18:         if (fileIds.isEmpty()) emptyMap()
19:         else ImageAnalyses.selectAll()
20:             .where { ImageAnalyses.fileId inList fileIds }
21:             .orderBy(ImageAnalyses.id to SortOrder.ASC)
22:             .associateBy { it[ImageAnalyses.fileId] }
23: 
24:     fun insert(fileId: Long, result: AnalysisResult, at: OffsetDateTime) {
25:         ImageAnalyses.insert {
26:             it[ImageAnalyses.fileId] = fileId
27:             it[modelVersion] = result.modelVersion
28:             it[qualityOk] = result.qualityAcceptable
29:             it[qualityScore] = result.qualityScore
30:             it[qualityIssues] = result.qualityIssues
31:             it[damageType] = result.damageType
32:             it[damageConfidence] = result.damageConfidence
33:             it[damageDetected] = when {
34:                 "NO_DAMAGE_VISIBLE" in result.qualityIssues -> false
35:                 result.damageType != null -> true
36:                 else -> null
37:             }
38:             it[carPart] = result.carPart
39:             it[damageArea] = result.damageArea
40:             it[rawResult] = result.raw
41:             it[createdAt] = at
42:         }
43:     }
44: }
45: 
46: fun ResultRow.toImageAnalysisDto() = ImageAnalysisDto(
47:     modelVersion = this[ImageAnalyses.modelVersion],
48:     qualityOk = this[ImageAnalyses.qualityOk],
49:     qualityScore = this[ImageAnalyses.qualityScore],
50:     qualityIssues = this[ImageAnalyses.qualityIssues],
51:     damageDetected = this[ImageAnalyses.damageDetected],
52:     damageType = this[ImageAnalyses.damageType],
53:     damageConfidence = this[ImageAnalyses.damageConfidence],
54:     carPart = this[ImageAnalyses.carPart],
55:     damageArea = this[ImageAnalyses.damageArea],
56:     createdAt = this[ImageAnalyses.createdAt].iso(),
57: )
````

## File: server/src/main/kotlin/ru/tinsurance/server/analysis/ImageAnalyzer.kt
````kotlin
 1: package ru.tinsurance.server.analysis
 2: 
 3: import kotlinx.serialization.json.JsonElement
 4: import kotlinx.serialization.json.JsonObject
 5: 
 6: /** Что отправляется на анализ. Данных клиента здесь нет. */
 7: data class AnalysisRequest(
 8:     val fileId: Long,
 9:     val claimId: Long,
10:     /** путь файла в хранилище: claims/{claimId}/{uuid}.jpg */
11:     val storageKey: String,
12:     val documentType: String,
13:     val eventType: String?,
14: )
15: 
16: /** Результат анализа одного фото — поля раздела 6.2 требований. */
17: data class AnalysisResult(
18:     val modelVersion: String,
19:     val qualityScore: Float?,
20:     val qualityAcceptable: Boolean,
21:     /** BLURRY, LOW_LIGHT, OVEREXPOSED, LOW_RESOLUTION, NO_DAMAGE_VISIBLE */
22:     val qualityIssues: List<String>,
23:     /** SCRATCH, DENT, BROKEN_GLASS, BUMPER_DAMAGE, HEADLIGHT_DAMAGE; null — вид не определён */
24:     val damageType: String?,
25:     val damageConfidence: Float?,
26:     val carPart: String? = null,
27:     val damageArea: JsonElement? = null,
28:     /** ответ целиком — сохраняется в image_analyses.raw_result */
29:     val raw: JsonObject,
30: )
31: 
32: /** Сервис недоступен или не ответил вовремя — задачу стоит повторить. */
33: class AnalyzerUnavailableException(message: String) : Exception(message)
34: 
35: /** Сервис отказался анализировать файл — повтор не поможет. */
36: class AnalyzerRejectedException(message: String) : Exception(message)
37: 
38: fun interface ImageAnalyzer {
39:     suspend fun analyze(request: AnalysisRequest): AnalysisResult
40: }
````

## File: server/src/main/kotlin/ru/tinsurance/server/analysis/LocalImageAnalyzer.kt
````kotlin
  1: package ru.tinsurance.server.analysis
  2: 
  3: import ru.tinsurance.server.files.FileStorage
  4: import kotlinx.coroutines.Dispatchers
  5: import kotlinx.coroutines.withContext
  6: import kotlinx.serialization.json.buildJsonObject
  7: import kotlinx.serialization.json.put
  8: import kotlinx.serialization.json.putJsonArray
  9: import kotlinx.serialization.json.add
 10: import java.io.ByteArrayInputStream
 11: import java.io.IOException
 12: import java.nio.file.NoSuchFileException
 13: import javax.imageio.ImageIO
 14: import kotlin.math.ceil
 15: import kotlin.math.max
 16: import kotlin.math.min
 17: 
 18: /**
 19:  * Локальная проверка качества фото, пока нет ML-сервиса (ML_URL не задан): размытость, яркость, разрешение
 20:  * по порогам раздела 6.3 требований. Вид повреждения не определяет — такие обращения уходят на ручную проверку.
 21:  */
 22: class LocalImageAnalyzer(private val storage: FileStorage) : ImageAnalyzer {
 23: 
 24:     override suspend fun analyze(request: AnalysisRequest): AnalysisResult {
 25:         val bytes = withContext(Dispatchers.IO) {
 26:             try {
 27:                 storage.open(request.storageKey).use { it.readBytes() }
 28:             } catch (_: NoSuchFileException) {
 29:                 throw AnalyzerRejectedException("Файл не найден в хранилище")
 30:             } catch (_: IOException) {
 31:                 throw AnalyzerUnavailableException("Не удалось прочитать файл из хранилища")
 32:             }
 33:         }
 34:         return withContext(Dispatchers.Default) { measure(bytes) }
 35:     }
 36: 
 37:     private fun measure(bytes: ByteArray): AnalysisResult {
 38:         val input = ImageIO.createImageInputStream(ByteArrayInputStream(bytes))
 39:             ?: throw AnalyzerRejectedException("Не удалось прочитать изображение")
 40:         val (width, height, gray) = input.use { stream ->
 41:             val reader = ImageIO.getImageReaders(stream).asSequence().firstOrNull()
 42:                 ?: throw AnalyzerRejectedException("Неизвестный формат изображения")
 43:             try {
 44:                 reader.input = stream
 45:                 val w = reader.getWidth(0)
 46:                 val h = reader.getHeight(0)
 47:                 // метрики считаются по уменьшенной копии (длинная сторона до ANALYSIS_SIDE px) — быстро и без лишней памяти
 48:                 val step = max(1, ceil(max(w, h) / ANALYSIS_SIDE.toDouble()).toInt())
 49:                 val image = reader.read(0, reader.defaultReadParam.apply { setSourceSubsampling(step, step, 0, 0) })
 50:                 Triple(w, h, Grayscale.of(image))
 51:             } catch (e: AnalyzerRejectedException) {
 52:                 throw e
 53:             } catch (e: Exception) {
 54:                 throw AnalyzerRejectedException("Не удалось прочитать изображение: ${e.message}")
 55:             } finally {
 56:                 reader.dispose()
 57:             }
 58:         }
 59: 
 60:         val brightness = gray.mean()
 61:         val sharpness = gray.laplacianVariance()
 62:         val minSide = min(width, height)
 63:         val issues = buildList {
 64:             if (sharpness < BLUR_THRESHOLD) add("BLURRY")
 65:             if (brightness < DARK_THRESHOLD) add("LOW_LIGHT")
 66:             if (brightness > BRIGHT_THRESHOLD) add("OVEREXPOSED")
 67:             if (minSide < MIN_RESOLUTION) add("LOW_RESOLUTION")
 68:         }
 69:         // оценка 0…1: резкость важнее всего, затем экспозиция и разрешение
 70:         val score = 0.5 * min(1.0, sharpness / (2 * BLUR_THRESHOLD)) +
 71:             0.3 * exposureScore(brightness) +
 72:             0.2 * min(1.0, minSide / MIN_RESOLUTION.toDouble())
 73: 
 74:         return AnalysisResult(
 75:             modelVersion = MODEL_VERSION,
 76:             qualityScore = score.toFloat(),
 77:             qualityAcceptable = issues.isEmpty(),
 78:             qualityIssues = issues,
 79:             damageType = null,
 80:             damageConfidence = null,
 81:             raw = buildJsonObject {
 82:                 put("model_version", MODEL_VERSION)
 83:                 put("analyzer", "local")
 84:                 put("laplacian_variance", sharpness)
 85:                 put("mean_brightness", brightness)
 86:                 put("width", width)
 87:                 put("height", height)
 88:                 putJsonArray("issues") { issues.forEach { add(it) } }
 89:             },
 90:         )
 91:     }
 92: 
 93:     private fun exposureScore(brightness: Double): Double = when {
 94:         brightness < DARK_THRESHOLD -> brightness / DARK_THRESHOLD
 95:         brightness > BRIGHT_THRESHOLD -> (255 - brightness) / (255.0 - BRIGHT_THRESHOLD)
 96:         else -> 1.0
 97:     }.coerceIn(0.0, 1.0)
 98: 
 99:     companion object {
100:         const val MODEL_VERSION = "local-quality-1"
101:         /** раздел 6.3: Laplacian variance < 100 — размыто */
102:         const val BLUR_THRESHOLD = 100.0
103:         /** раздел 6.3: средняя яркость < 40 — темно, > 230 — пересвет */
104:         const val DARK_THRESHOLD = 40.0
105:         const val BRIGHT_THRESHOLD = 230.0
106:         /** раздел 6.3: меньшая сторона < 480 px */
107:         const val MIN_RESOLUTION = 480
108:         private const val ANALYSIS_SIDE = 1024
109:     }
110: }
111: 
112: /** Яркость пикселей 0…255. */
113: internal class Grayscale(val width: Int, val height: Int, private val values: DoubleArray) {
114:     operator fun get(x: Int, y: Int) = values[y * width + x]
115: 
116:     fun mean(): Double = values.average()
117: 
118:     /** Дисперсия лапласиана (ядро 4-соседей) — стандартная мера резкости: у размытого снимка мало перепадов. */
119:     fun laplacianVariance(): Double {
120:         if (width < 3 || height < 3) return 0.0
121:         var sum = 0.0
122:         var sumSq = 0.0
123:         var n = 0
124:         for (y in 1 until height - 1) for (x in 1 until width - 1) {
125:             val l = this[x - 1, y] + this[x + 1, y] + this[x, y - 1] + this[x, y + 1] - 4 * this[x, y]
126:             sum += l
127:             sumSq += l * l
128:             n++
129:         }
130:         val mean = sum / n
131:         return sumSq / n - mean * mean
132:     }
133: 
134:     companion object {
135:         fun of(image: java.awt.image.BufferedImage): Grayscale {
136:             val w = image.width
137:             val h = image.height
138:             val values = DoubleArray(w * h)
139:             for (y in 0 until h) for (x in 0 until w) {
140:                 val rgb = image.getRGB(x, y)
141:                 values[y * w + x] = 0.299 * (rgb shr 16 and 0xFF) + 0.587 * (rgb shr 8 and 0xFF) + 0.114 * (rgb and 0xFF)
142:             }
143:             return Grayscale(w, h, values)
144:         }
145:     }
146: }
````

## File: server/src/main/kotlin/ru/tinsurance/server/analysis/MlResponse.kt
````kotlin
 1: package ru.tinsurance.server.analysis
 2: 
 3: import kotlinx.serialization.json.*
 4: 
 5: /** Разбор ответа ML-сервиса в формате раздела 6.2. */
 6: object MlResponse {
 7: 
 8:     fun parse(body: JsonObject): AnalysisResult {
 9:         val quality = body["quality"] as? JsonObject
10:             ?: throw AnalyzerRejectedException("В ответе ML-сервиса нет блока quality")
11:         val damage = body["damage"] as? JsonObject
12:         return AnalysisResult(
13:             modelVersion = body.string("model_version") ?: "unknown",
14:             qualityScore = quality.float("score"),
15:             qualityAcceptable = quality["acceptable"]?.jsonPrimitive?.booleanOrNull
16:                 ?: throw AnalyzerRejectedException("В ответе ML-сервиса нет quality.acceptable"),
17:             qualityIssues = (quality["issues"] as? JsonArray)?.mapNotNull { it.jsonPrimitive.contentOrNull } ?: emptyList(),
18:             damageType = damage?.string("type"),
19:             damageConfidence = damage?.float("confidence"),
20:             carPart = damage?.string("car_part"),
21:             damageArea = damage?.get("area")?.takeIf { it !is JsonNull },
22:             raw = body,
23:         )
24:     }
25: 
26:     fun hasQuality(body: JsonObject) = body["quality"] is JsonObject
27: 
28:     private fun JsonObject.string(key: String) = (get(key) as? JsonPrimitive)?.contentOrNull
29:     private fun JsonObject.float(key: String) = (get(key) as? JsonPrimitive)?.floatOrNull?.coerceIn(0f, 1f)
30: }
````

## File: server/src/main/kotlin/ru/tinsurance/server/analysis/QualityHints.kt
````kotlin
 1: package ru.tinsurance.server.analysis
 2: 
 3: import ru.tinsurance.server.db.ImageAnalyses
 4: 
 5: /** Подсказки клиенту по проблемам качества фото. */
 6: object QualityHints {
 7:     private const val DEFAULT = "Сфотографируйте повреждение крупнее и при хорошем освещении"
 8: 
 9:     private val byIssue = mapOf(
10:         "BLURRY" to "Снимок размыт — держите телефон неподвижно и дождитесь фокусировки",
11:         "LOW_LIGHT" to "Слишком темно — снимите при хорошем освещении",
12:         "OVEREXPOSED" to "Засвечено — уберите блики, не снимайте против солнца",
13:         "LOW_RESOLUTION" to "Мало деталей — снимите в полном разрешении камеры",
14:         "NO_DAMAGE_VISIBLE" to "Повреждение не видно — сфотографируйте его крупнее",
15:     )
16: 
17:     fun forIssues(issues: List<String>): String =
18:         issues.mapNotNull { byIssue[it] }.distinct().joinToString(". ").ifEmpty { DEFAULT }
19: 
20:     /** Проблемы качества из последнего анализа каждого файла. Внутри транзакции. */
21:     fun issuesByFile(fileIds: Collection<Long>): Map<Long, List<String>> =
22:         ImageAnalysisRepository.latestByFile(fileIds).mapValues { it.value[ImageAnalyses.qualityIssues] }
23: }
````

## File: server/src/main/kotlin/ru/tinsurance/server/assignment/AssignmentConfig.kt
````kotlin
 1: package ru.tinsurance.server.assignment
 2: 
 3: import io.ktor.server.config.*
 4: import ru.tinsurance.server.common.boolean
 5: import ru.tinsurance.server.common.int
 6: 
 7: data class AssignmentConfig(
 8:     val autoAssign: Boolean,
 9:     /** Лимит обращений в работе, если у оператора не задан свой. */
10:     val defaultMaxActiveClaims: Int,
11: ) {
12:     companion object {
13:         fun from(config: ApplicationConfig) = AssignmentConfig(
14:             autoAssign = config.boolean("assignment.autoAssign", true),
15:             defaultMaxActiveClaims = config.int("assignment.defaultMaxActiveClaims", 5),
16:         )
17:     }
18: }
````

## File: server/src/main/kotlin/ru/tinsurance/server/assignment/AssignmentRoutes.kt
````kotlin
 1: package ru.tinsurance.server.assignment
 2: 
 3: import io.ktor.server.request.*
 4: import io.ktor.server.response.*
 5: import io.ktor.server.routing.*
 6: import ru.tinsurance.api.OperatorApi
 7: import ru.tinsurance.api.operator.AssignClaimRequest
 8: import ru.tinsurance.api.operator.AvailabilityRequest
 9: import ru.tinsurance.api.operator.ReleaseClaimRequest
10: import ru.tinsurance.server.auth.actor
11: import ru.tinsurance.server.auth.user
12: import ru.tinsurance.server.common.longParam
13: 
14: /** Вызывается внутри authenticate(AUTH_OPERATOR). */
15: fun Route.assignmentRoutes(assignments: AssignmentService) {
16:     get(OperatorApi.OPERATORS) { call.respond(assignments.operators(call.user.actor)) }
17:     put(OperatorApi.ME_AVAILABILITY) {
18:         call.respond(assignments.setAvailability(call.user.actor, call.receive<AvailabilityRequest>()))
19:     }
20:     post(OperatorApi.CLAIM_TAKE) { call.respond(assignments.take(call.user.actor, call.longParam("id"))) }
21:     post(OperatorApi.CLAIM_START_REVIEW) { call.respond(assignments.startReview(call.user.actor, call.longParam("id"))) }
22:     post(OperatorApi.CLAIM_RELEASE) {
23:         call.respond(assignments.release(call.user.actor, call.longParam("id"), call.receive<ReleaseClaimRequest>()))
24:     }
25:     post(OperatorApi.CLAIM_ASSIGN) {
26:         call.respond(assignments.assign(call.user.actor, call.longParam("id"), call.receive<AssignClaimRequest>()))
27:     }
28: }
````

## File: server/src/main/kotlin/ru/tinsurance/server/assignment/AssignmentService.kt
````kotlin
  1: package ru.tinsurance.server.assignment
  2: 
  3: import org.jetbrains.exposed.v1.core.ResultRow
  4: import org.jetbrains.exposed.v1.jdbc.Database
  5: import ru.tinsurance.api.ActorType
  6: import ru.tinsurance.api.ClaimStatus
  7: import ru.tinsurance.api.UserDto
  8: import ru.tinsurance.api.operator.*
  9: import ru.tinsurance.server.claims.Actor
 10: import ru.tinsurance.server.claims.ClaimRepository
 11: import ru.tinsurance.server.claims.ClaimStatusService
 12: import ru.tinsurance.server.common.ConflictException
 13: import ru.tinsurance.server.common.ForbiddenException
 14: import ru.tinsurance.server.common.NotFoundException
 15: import ru.tinsurance.server.common.ValidationException
 16: import ru.tinsurance.server.common.tx
 17: import ru.tinsurance.server.db.Claims
 18: import ru.tinsurance.server.operator.ClaimCardQueries
 19: import ru.tinsurance.server.users.UserRepository
 20: 
 21: /**
 22:  * Работа оператора с назначением: смена, «Взять в работу», начало рассмотрения, возврат в очередь;
 23:  * администратор назначает и переназначает. Двойной захват исключён блокировкой строки обращения.
 24:  */
 25: class AssignmentService(
 26:     private val db: Database,
 27:     private val operators: OperatorRepository,
 28:     private val autoAssigner: AutoAssigner,
 29: ) {
 30: 
 31:     suspend fun operators(actor: Actor): List<OperatorDto> = db.tx {
 32:         requireAdmin(actor)
 33:         operators.list()
 34:     }
 35: 
 36:     /** На смене (ONLINE) оператор сразу получает обращения из очереди своих направлений. */
 37:     suspend fun setAvailability(actor: Actor, request: AvailabilityRequest): UserDto = db.tx {
 38:         val operatorId = requireOperator(actor)
 39:         operators.setAvailability(operatorId, request.availability)
 40:         autoAssigner.fillOperator(operatorId)
 41:         UserRepository.get(operatorId)
 42:     }
 43: 
 44:     suspend fun take(actor: Actor, claimId: Long): ClaimCard = db.tx {
 45:         val operatorId = requireOperator(actor)
 46:         val claim = lockClaim(claimId)
 47:         when (claim[Claims.status]) {
 48:             ClaimStatus.QUEUED -> Unit
 49:             ClaimStatus.ASSIGNED, ClaimStatus.IN_REVIEW -> throw ConflictException("Обращение уже взял другой оператор")
 50:             else -> throw ConflictException("Обращение не в очереди")
 51:         }
 52:         claim[Claims.directionCode]?.let { direction ->
 53:             if (direction !in operators.directions(operatorId)) {
 54:                 throw ForbiddenException("Обращения направления $direction рассматривают операторы этого направления")
 55:             }
 56:         }
 57:         val load = operators.lockActive(operatorId) ?: throw ForbiddenException("Недостаточно прав")
 58:         if (!load.hasCapacity) throw ConflictException("Достигнут лимит обращений в работе: ${load.maxActiveClaims}")
 59:         ClaimAssigner.assign(claimId, operatorId, actor, reason = null)
 60:         ClaimCardQueries.card(claimId)
 61:     }
 62: 
 63:     suspend fun startReview(actor: Actor, claimId: Long): ClaimCard = db.tx {
 64:         val operatorId = requireOperator(actor)
 65:         val claim = lockClaim(claimId)
 66:         if (claim[Claims.status] != ClaimStatus.ASSIGNED) throw ConflictException("Начать рассмотрение можно только назначенного обращения")
 67:         if (claim[Claims.assignedOperatorId] != operatorId) throw ForbiddenException("Обращение назначено другому оператору")
 68:         ClaimStatusService.transition(claimId, ClaimStatus.ASSIGNED, ClaimStatus.IN_REVIEW, actor)
 69:         ClaimCardQueries.card(claimId)
 70:     }
 71: 
 72:     /** Возврат в очередь: обращение сразу предлагается другому оператору на смене. */
 73:     suspend fun release(actor: Actor, claimId: Long, request: ReleaseClaimRequest): ClaimCard = db.tx {
 74:         val reason = requireReason(request.reason)
 75:         val claim = lockClaim(claimId)
 76:         val status = claim[Claims.status]
 77:         if (status !in OperatorRepository.IN_WORK) throw ConflictException("Обращение не в работе")
 78:         val assignee = claim[Claims.assignedOperatorId]
 79:         if (actor.type != ActorType.ADMIN && assignee != actor.id) throw ForbiddenException("Обращение назначено другому оператору")
 80: 
 81:         ClaimAssigner.release(claimId, status, assignee, actor, reason)
 82:         autoAssigner.assignQueued(claimId, exclude = assignee)
 83:         ClaimCardQueries.card(claimId)
 84:     }
 85: 
 86:     /** Администратор: из очереди — назначить, из работы — передать другому оператору. */
 87:     suspend fun assign(actor: Actor, claimId: Long, request: AssignClaimRequest): ClaimCard = db.tx {
 88:         requireAdmin(actor)
 89:         val reason = requireReason(request.reason)
 90:         val claim = lockClaim(claimId)
 91:         operators.lockActive(request.operatorId) ?: throw ValidationException("Оператор не найден")
 92:         when (claim[Claims.status]) {
 93:             ClaimStatus.QUEUED -> ClaimAssigner.assign(claimId, request.operatorId, actor, reason)
 94:             ClaimStatus.ASSIGNED, ClaimStatus.IN_REVIEW -> {
 95:                 val current = claim[Claims.assignedOperatorId]
 96:                 if (current == request.operatorId) throw ValidationException("Обращение уже назначено этому оператору")
 97:                 ClaimAssigner.reassign(claimId, current, request.operatorId, actor, reason)
 98:             }
 99:             else -> throw ConflictException("Назначить можно обращение из очереди или в работе")
100:         }
101:         ClaimCardQueries.card(claimId)
102:     }
103: 
104:     private fun lockClaim(claimId: Long): ResultRow =
105:         ClaimRepository.findForUpdate(claimId)?.takeIf { it[Claims.status] != ClaimStatus.DRAFT }
106:             ?: throw NotFoundException("Обращение не найдено")
107: 
108:     private fun requireOperator(actor: Actor): Long {
109:         if (actor.type != ActorType.OPERATOR) throw ForbiddenException("Действие доступно оператору")
110:         return actor.id!!
111:     }
112: 
113:     private fun requireAdmin(actor: Actor) {
114:         if (actor.type != ActorType.ADMIN) throw ForbiddenException("Действие доступно администратору")
115:     }
116: 
117:     private fun requireReason(reason: String): String =
118:         reason.trim().takeIf { it.isNotEmpty() } ?: throw ValidationException("Укажите причину — она попадёт в журнал")
119: }
````

## File: server/src/main/kotlin/ru/tinsurance/server/assignment/AutoAssigner.kt
````kotlin
 1: package ru.tinsurance.server.assignment
 2: 
 3: import org.jetbrains.exposed.v1.core.SortOrder
 4: import org.jetbrains.exposed.v1.core.and
 5: import org.jetbrains.exposed.v1.core.eq
 6: import org.jetbrains.exposed.v1.core.inList
 7: import org.jetbrains.exposed.v1.core.isNull
 8: import org.jetbrains.exposed.v1.core.vendors.ForUpdateOption
 9: import org.jetbrains.exposed.v1.jdbc.select
10: import ru.tinsurance.api.ClaimStatus
11: import ru.tinsurance.api.OperatorAvailability
12: import ru.tinsurance.server.claims.Actor
13: import ru.tinsurance.server.claims.ClaimRepository
14: import ru.tinsurance.server.db.Claims
15: 
16: /**
17:  * Автоназначение: обращение из очереди получает оператор направления на смене с наименьшей нагрузкой;
18:  * вернувшееся после дозагрузки — прежний оператор, если он на смене и работает с направлением.
19:  * Вызывается внутри транзакции.
20:  */
21: class AutoAssigner(private val operators: OperatorRepository, private val enabled: Boolean) {
22: 
23:     /** Назначить обращение из очереди; [exclude] — оператор, который только что его вернул. */
24:     fun assignQueued(claimId: Long, exclude: Long? = null): Long? {
25:         if (!enabled) return null
26:         val claim = ClaimRepository.findForUpdate(claimId) ?: return null
27:         val direction = claim[Claims.directionCode]
28:         if (claim[Claims.status] != ClaimStatus.QUEUED || direction == null) return null
29: 
30:         val previous = ClaimAssigner.previousOperator(claimId)?.takeIf { direction in operators.directions(it) }
31:         val candidates = (listOfNotNull(previous) + operators.onlineWithCapacity(direction).map { it.id })
32:             .distinct()
33:             .filter { it != exclude }
34:         val operatorId = candidates.firstOrNull { canTakeMore(it) } ?: return null
35:         val reason = if (operatorId == previous) "Возврат прежнему оператору" else "Автоназначение: наименьшая нагрузка"
36:         ClaimAssigner.assign(claimId, operatorId, Actor.SYSTEM, reason)
37:         return operatorId
38:     }
39: 
40:     /** Оператор вышел на смену или освободился — назначить ему обращения из очереди его направлений. */
41:     fun fillOperator(operatorId: Long): Int {
42:         if (!enabled) return 0
43:         val operator = operators.lockActive(operatorId) ?: return 0
44:         if (operator.availability != OperatorAvailability.ONLINE || !operator.hasCapacity) return 0
45:         val directions = operators.directions(operatorId)
46:         if (directions.isEmpty()) return 0
47: 
48:         val claims = Claims.select(Claims.id)
49:             .where {
50:                 (Claims.status eq ClaimStatus.QUEUED) and Claims.assignedOperatorId.isNull() and
51:                     (Claims.directionCode inList directions)
52:             }
53:             .orderBy(Claims.priority to SortOrder.DESC_NULLS_LAST, Claims.statusChangedAt to SortOrder.ASC)
54:             .limit(operator.maxActiveClaims - operator.activeClaims)
55:             .forUpdate(ForUpdateOption.PostgreSQL.ForUpdate(ForUpdateOption.PostgreSQL.MODE.SKIP_LOCKED))
56:             .map { it[Claims.id] }
57:         claims.forEach { ClaimAssigner.assign(it, operatorId, Actor.SYSTEM, "Автоназначение: оператор вышел на смену") }
58:         return claims.size
59:     }
60: 
61:     /** Периодическая проверка: обращения, которые никому не достались, и освободившиеся операторы. */
62:     fun sweep(): Int = if (!enabled) 0 else operators.online().sumOf { fillOperator(it) }
63: 
64:     private fun canTakeMore(operatorId: Long): Boolean {
65:         val operator = operators.lockActive(operatorId) ?: return false
66:         return operator.availability == OperatorAvailability.ONLINE && operator.hasCapacity
67:     }
68: }
````

## File: server/src/main/kotlin/ru/tinsurance/server/assignment/ClaimAssigner.kt
````kotlin
 1: package ru.tinsurance.server.assignment
 2: 
 3: import kotlinx.serialization.json.buildJsonObject
 4: import kotlinx.serialization.json.jsonObject
 5: import kotlinx.serialization.json.jsonPrimitive
 6: import kotlinx.serialization.json.longOrNull
 7: import kotlinx.serialization.json.put
 8: import org.jetbrains.exposed.v1.core.SortOrder
 9: import org.jetbrains.exposed.v1.core.and
10: import org.jetbrains.exposed.v1.core.eq
11: import org.jetbrains.exposed.v1.core.inList
12: import org.jetbrains.exposed.v1.jdbc.select
13: import org.jetbrains.exposed.v1.jdbc.update
14: import ru.tinsurance.api.ClaimStatus
15: import ru.tinsurance.server.claims.Actor
16: import ru.tinsurance.server.claims.AuditEntity
17: import ru.tinsurance.server.claims.AuditWriter
18: import ru.tinsurance.server.claims.ClaimStatusService
19: import ru.tinsurance.server.claims.ClaimRepository
20: import ru.tinsurance.server.db.AuditLog
21: import ru.tinsurance.server.db.Claims
22: import java.time.OffsetDateTime
23: 
24: /** Назначение обращения оператору и снятие назначения, с записью в историю и журнал. Внутри транзакции. */
25: object ClaimAssigner {
26:     private const val ASSIGN = "ASSIGN"
27:     private const val REASSIGN = "REASSIGN"
28:     private const val RELEASE = "RELEASE"
29: 
30:     /** QUEUED → ASSIGNED. Исполнитель записывается до смены статуса: этого требует CHECK в БД. */
31:     fun assign(claimId: Long, operatorId: Long, actor: Actor, reason: String?, at: OffsetDateTime = OffsetDateTime.now()) {
32:         setAssignee(claimId, operatorId)
33:         ClaimStatusService.transition(claimId, ClaimStatus.QUEUED, ClaimStatus.ASSIGNED, actor, reason, at = at)
34:         AuditWriter.record(claimId, AuditEntity.CLAIM, claimId, ASSIGN, actor, operatorJson(operatorId), comment = reason, at = at)
35:     }
36: 
37:     /** Другой оператор без смены статуса — только администратором. */
38:     fun reassign(claimId: Long, from: Long?, to: Long, actor: Actor, reason: String, at: OffsetDateTime = OffsetDateTime.now()) {
39:         setAssignee(claimId, to)
40:         AuditWriter.record(
41:             claimId, AuditEntity.CLAIM, claimId, REASSIGN, actor,
42:             newValue = operatorJson(to), oldValue = from?.let(::operatorJson), comment = reason, at = at,
43:         )
44:     }
45: 
46:     /** ASSIGNED или IN_REVIEW → QUEUED, исполнитель снимается. */
47:     fun release(claimId: Long, from: ClaimStatus, operatorId: Long?, actor: Actor, reason: String, at: OffsetDateTime = OffsetDateTime.now()) {
48:         ClaimStatusService.transition(claimId, from, ClaimStatus.QUEUED, actor, reason, at = at)
49:         setAssignee(claimId, null)
50:         AuditWriter.record(claimId, AuditEntity.CLAIM, claimId, RELEASE, actor, oldValue = operatorId?.let(::operatorJson), comment = reason, at = at)
51:     }
52: 
53:     /** Кому обращение было назначено последним — к нему оно возвращается после дозагрузки материалов. */
54:     fun previousOperator(claimId: Long): Long? =
55:         AuditLog.select(AuditLog.newValue)
56:             .where { (AuditLog.claimId eq claimId) and (AuditLog.action inList listOf(ASSIGN, REASSIGN)) }
57:             .orderBy(AuditLog.id, SortOrder.DESC)
58:             .limit(1)
59:             .singleOrNull()
60:             ?.get(AuditLog.newValue)?.jsonObject?.get("operatorId")?.jsonPrimitive?.longOrNull
61: 
62:     fun clearForRouting(claimId: Long, at: OffsetDateTime) {
63:         val previous = ClaimRepository.findForUpdate(claimId)?.get(Claims.assignedOperatorId) ?: return
64:         setAssignee(claimId, null)
65:         AuditWriter.record(claimId, AuditEntity.CLAIM, claimId, RELEASE, Actor.SYSTEM,
66:             oldValue = operatorJson(previous), comment = "Повторная маршрутизация после уточнений", at = at)
67:     }
68: 
69:     private fun setAssignee(claimId: Long, operatorId: Long?) {
70:         Claims.update({ Claims.id eq claimId }) { it[assignedOperatorId] = operatorId }
71:     }
72: 
73:     private fun operatorJson(operatorId: Long) = buildJsonObject { put("operatorId", operatorId) }
74: }
````

## File: server/src/main/kotlin/ru/tinsurance/server/assignment/OperatorRepository.kt
````kotlin
 1: package ru.tinsurance.server.assignment
 2: 
 3: import org.jetbrains.exposed.v1.core.*
 4: import org.jetbrains.exposed.v1.jdbc.select
 5: import org.jetbrains.exposed.v1.jdbc.selectAll
 6: import org.jetbrains.exposed.v1.jdbc.update
 7: import ru.tinsurance.api.ClaimStatus
 8: import ru.tinsurance.api.OperatorAvailability
 9: import ru.tinsurance.api.Role
10: import ru.tinsurance.api.operator.OperatorDto
11: import ru.tinsurance.server.db.Claims
12: import ru.tinsurance.server.db.OperatorDirections
13: import ru.tinsurance.server.db.Users
14: 
15: /** Оператор с текущей нагрузкой. */
16: data class OperatorLoad(val id: Long, val availability: OperatorAvailability?, val activeClaims: Int, val maxActiveClaims: Int) {
17:     val hasCapacity get() = activeClaims < maxActiveClaims
18: }
19: 
20: /** Операторы, их направления и нагрузка. Вызывается внутри транзакции. */
21: class OperatorRepository(private val defaultMaxActiveClaims: Int) {
22: 
23:     /** Блокирует строку оператора: параллельные назначения ему считают нагрузку по очереди. */
24:     fun lockActive(operatorId: Long): OperatorLoad? =
25:         Users.selectAll()
26:             .where { (Users.id eq operatorId) and (Users.role eq Role.OPERATOR) and (Users.isActive eq true) }
27:             .forUpdate()
28:             .singleOrNull()
29:             ?.let { load(it, activeClaims(listOf(operatorId))[operatorId] ?: 0) }
30: 
31:     /** Операторы направления на смене со свободными местами — сначала наименее загруженные. */
32:     fun onlineWithCapacity(direction: String): List<OperatorLoad> {
33:         val rows = Users.join(OperatorDirections, JoinType.INNER, Users.id, OperatorDirections.operatorId)
34:             .select(Users.id, Users.availability, Users.maxActiveClaims)
35:             .where {
36:                 (Users.role eq Role.OPERATOR) and (Users.isActive eq true) and
37:                     (Users.availability eq OperatorAvailability.ONLINE) and (OperatorDirections.directionCode eq direction)
38:             }
39:             .toList()
40:         val active = activeClaims(rows.map { it[Users.id] })
41:         return rows.map { load(it, active[it[Users.id]] ?: 0) }
42:             .filter { it.hasCapacity }
43:             .sortedWith(compareBy({ it.activeClaims }, { it.id }))
44:     }
45: 
46:     fun online(): List<Long> =
47:         Users.select(Users.id)
48:             .where { (Users.role eq Role.OPERATOR) and (Users.isActive eq true) and (Users.availability eq OperatorAvailability.ONLINE) }
49:             .map { it[Users.id] }
50: 
51:     fun directions(operatorId: Long): List<String> =
52:         OperatorDirections.select(OperatorDirections.directionCode)
53:             .where { OperatorDirections.operatorId eq operatorId }
54:             .map { it[OperatorDirections.directionCode] }
55: 
56:     fun setAvailability(operatorId: Long, availability: OperatorAvailability) {
57:         Users.update({ Users.id eq operatorId }) { it[Users.availability] = availability }
58:     }
59: 
60:     fun list(): List<OperatorDto> {
61:         val rows = Users.selectAll()
62:             .where { (Users.role eq Role.OPERATOR) and (Users.isActive eq true) }
63:             .orderBy(Users.fullName)
64:             .toList()
65:         val ids = rows.map { it[Users.id] }
66:         val active = activeClaims(ids)
67:         val directions = OperatorDirections.selectAll().where { OperatorDirections.operatorId inList ids }
68:             .groupBy({ it[OperatorDirections.operatorId] }) { it[OperatorDirections.directionCode] }
69:         return rows.map {
70:             val load = load(it, active[it[Users.id]] ?: 0)
71:             OperatorDto(load.id, it[Users.fullName], load.availability, directions[load.id].orEmpty(), load.activeClaims, load.maxActiveClaims)
72:         }
73:     }
74: 
75:     private fun activeClaims(operatorIds: List<Long>): Map<Long, Int> =
76:         if (operatorIds.isEmpty()) emptyMap()
77:         else Claims.select(Claims.assignedOperatorId, Claims.id.count())
78:             .where { (Claims.assignedOperatorId inList operatorIds) and (Claims.status inList IN_WORK) }
79:             .groupBy(Claims.assignedOperatorId)
80:             .associate { it[Claims.assignedOperatorId]!! to it[Claims.id.count()].toInt() }
81: 
82:     private fun load(row: ResultRow, active: Int) = OperatorLoad(
83:         id = row[Users.id],
84:         availability = row[Users.availability],
85:         activeClaims = active,
86:         maxActiveClaims = row[Users.maxActiveClaims]?.toInt() ?: defaultMaxActiveClaims,
87:     )
88: 
89:     companion object {
90:         val IN_WORK = listOf(ClaimStatus.ASSIGNED, ClaimStatus.IN_REVIEW)
91:     }
92: }
````

## File: server/src/main/kotlin/ru/tinsurance/server/auth/AuthRoutes.kt
````kotlin
 1: package ru.tinsurance.server.auth
 2: 
 3: import io.ktor.http.*
 4: import io.ktor.server.auth.*
 5: import io.ktor.server.plugins.ratelimit.*
 6: import io.ktor.server.request.*
 7: import io.ktor.server.response.*
 8: import io.ktor.server.routing.*
 9: import ru.tinsurance.api.MobileLoginRequest
10: import ru.tinsurance.api.OperatorLoginRequest
11: import ru.tinsurance.api.RefreshRequest
12: 
13: /** Вход, обновление токена и выход — с лимитом частоты запросов с одного адреса. */
14: fun Route.authRoutes(auth: AuthService, channel: Channel, loginPath: String, refreshPath: String, logoutPath: String) =
15:     rateLimit(AUTH_RATE_LIMIT) {
16:         post(loginPath) {
17:             val userAgent = call.request.userAgent()
18:             call.respond(
19:                 when (channel) {
20:                     Channel.MOBILE -> auth.loginMobile(call.receive<MobileLoginRequest>(), userAgent)
21:                     Channel.WEB -> auth.loginOperator(call.receive<OperatorLoginRequest>(), userAgent)
22:                 }
23:             )
24:         }
25:         post(refreshPath) {
26:             call.respond(auth.refresh(call.receive<RefreshRequest>().refreshToken, channel, call.request.userAgent()))
27:         }
28:         authenticate(channel.authProvider) {
29:             post(logoutPath) {
30:                 auth.logout(call.user.sessionId)
31:                 call.respond(HttpStatusCode.NoContent)
32:             }
33:         }
34:     }
````

## File: server/src/main/kotlin/ru/tinsurance/server/auth/AuthService.kt
````kotlin
  1: package ru.tinsurance.server.auth
  2: 
  3: import org.jetbrains.exposed.v1.core.ResultRow
  4: import org.jetbrains.exposed.v1.jdbc.Database
  5: import ru.tinsurance.api.AuthResponse
  6: import ru.tinsurance.api.MobileLoginRequest
  7: import ru.tinsurance.api.OperatorLoginRequest
  8: import ru.tinsurance.api.UserDto
  9: import ru.tinsurance.server.common.UnauthorizedException
 10: import ru.tinsurance.server.common.ValidationException
 11: import ru.tinsurance.server.common.normalizePhone
 12: import ru.tinsurance.server.common.tx
 13: import ru.tinsurance.server.db.AuthSessions
 14: import ru.tinsurance.server.db.Users
 15: import ru.tinsurance.server.users.UserRepository
 16: import ru.tinsurance.server.users.toUserDto
 17: import java.time.OffsetDateTime
 18: 
 19: class AuthService(
 20:     private val db: Database,
 21:     private val tokens: TokenService,
 22:     private val throttle: LoginThrottle,
 23: ) {
 24: 
 25:     suspend fun loginMobile(request: MobileLoginRequest, userAgent: String?): AuthResponse {
 26:         if (request.device.installationId.isBlank()) throw ValidationException("Не указан installationId устройства")
 27:         val phone = normalizePhone(request.phone)
 28:         return withThrottle("MOBILE:$phone") {
 29:             db.tx {
 30:                 val user = verified(UserRepository.findActiveClientByPhone(phone), request.password, "Неверный телефон или пароль")
 31:                 val deviceId = DeviceRepository.upsert(user[Users.id], request.device, OffsetDateTime.now())
 32:                 startSession(user, Channel.MOBILE, deviceId, userAgent)
 33:             }
 34:         }
 35:     }
 36: 
 37:     suspend fun loginOperator(request: OperatorLoginRequest, userAgent: String?): AuthResponse {
 38:         val email = request.email.trim().lowercase()
 39:         return withThrottle("WEB:$email") {
 40:             db.tx {
 41:                 val user = verified(UserRepository.findActiveStaffByEmail(email), request.password, "Неверный email или пароль")
 42:                 startSession(user, Channel.WEB, deviceId = null, userAgent)
 43:             }
 44:         }
 45:     }
 46: 
 47:     /** Ротация: старый refresh-токен отзывается, выдаётся новая пара. */
 48:     suspend fun refresh(refreshToken: String, channel: Channel, userAgent: String?): AuthResponse = db.tx {
 49:         val now = OffsetDateTime.now()
 50:         val session = SessionRepository.findActiveForUpdate(tokens.hash(refreshToken), channel, now)
 51:             ?: throw UnauthorizedException("Сессия истекла, войдите заново")
 52:         val user = UserRepository.findActive(session[AuthSessions.userId])
 53:             ?: throw UnauthorizedException("Пользователь заблокирован")
 54:         SessionRepository.revoke(session[AuthSessions.id], now)
 55:         startSession(user, channel, session[AuthSessions.deviceId], userAgent)
 56:     }
 57: 
 58:     suspend fun logout(sessionId: Long) = db.tx { SessionRepository.revoke(sessionId, OffsetDateTime.now()) }
 59: 
 60:     /** После выхода, смены refresh-токена или блокировки access-токен перестаёт работать сразу. */
 61:     suspend fun isSessionActive(principal: UserPrincipal): Boolean = db.tx {
 62:         SessionRepository.isActive(principal.sessionId, principal.userId, OffsetDateTime.now())
 63:     }
 64: 
 65:     suspend fun me(userId: Long): UserDto = db.tx { UserRepository.get(userId) }
 66: 
 67:     private suspend fun <T> withThrottle(key: String, block: suspend () -> T): T {
 68:         throttle.checkAllowed(key)
 69:         val result = try {
 70:             block()
 71:         } catch (e: UnauthorizedException) {
 72:             throttle.onFailure(key)
 73:             throw e
 74:         }
 75:         throttle.onSuccess(key)
 76:         return result
 77:     }
 78: 
 79:     /** Несуществующий пользователь проверяется так же долго, как существующий. */
 80:     private fun verified(user: ResultRow?, password: String, error: String): ResultRow {
 81:         if (!PasswordHasher.verify(password, user?.get(Users.passwordHash))) throw UnauthorizedException(error)
 82:         return user!!
 83:     }
 84: 
 85:     private fun startSession(user: ResultRow, channel: Channel, deviceId: Long?, userAgent: String?): AuthResponse {
 86:         val now = OffsetDateTime.now()
 87:         val refreshToken = tokens.newRefreshToken()
 88:         val sessionId = SessionRepository.create(
 89:             user[Users.id], channel, deviceId, tokens.hash(refreshToken), userAgent,
 90:             expiresAt = now.plus(tokens.config.refreshTtl(channel)), at = now,
 91:         )
 92:         UserRepository.touchLastSeen(user[Users.id], now)
 93:         return AuthResponse(
 94:             accessToken = tokens.accessToken(user[Users.id], user[Users.role].name, sessionId, channel),
 95:             accessTokenExpiresIn = tokens.config.accessTokenTtl.seconds,
 96:             refreshToken = refreshToken,
 97:             user = user.toUserDto(),
 98:         )
 99:     }
100: }
````

## File: server/src/main/kotlin/ru/tinsurance/server/auth/DeviceRepository.kt
````kotlin
 1: package ru.tinsurance.server.auth
 2: 
 3: import org.jetbrains.exposed.v1.core.and
 4: import org.jetbrains.exposed.v1.core.eq
 5: import org.jetbrains.exposed.v1.jdbc.insert
 6: import org.jetbrains.exposed.v1.jdbc.select
 7: import org.jetbrains.exposed.v1.jdbc.update
 8: import ru.tinsurance.api.DeviceInfo
 9: import ru.tinsurance.server.db.UserDevices
10: import java.time.OffsetDateTime
11: 
12: /** Устройства клиентов — для push-уведомлений. Вызывается внутри транзакции. */
13: object DeviceRepository {
14: 
15:     fun upsert(userId: Long, device: DeviceInfo, at: OffsetDateTime): Long {
16:         // push-токен принадлежит одному устройству: если он был у другой записи — снимаем его там
17:         device.pushToken?.let { token -> UserDevices.update({ UserDevices.pushToken eq token }) { it[pushToken] = null } }
18: 
19:         val existingId = UserDevices.select(UserDevices.id)
20:             .where { (UserDevices.userId eq userId) and (UserDevices.installationId eq device.installationId) }
21:             .singleOrNull()?.get(UserDevices.id)
22:         if (existingId != null) {
23:             UserDevices.update({ UserDevices.id eq existingId }) {
24:                 it[platform] = device.platform
25:                 it[pushToken] = device.pushToken
26:                 it[appVersion] = device.appVersion
27:                 it[osVersion] = device.osVersion
28:                 it[isActive] = true
29:                 it[lastSeenAt] = at
30:             }
31:             return existingId
32:         }
33:         return UserDevices.insert {
34:             it[UserDevices.userId] = userId
35:             it[installationId] = device.installationId
36:             it[platform] = device.platform
37:             it[pushToken] = device.pushToken
38:             it[appVersion] = device.appVersion
39:             it[osVersion] = device.osVersion
40:             it[isActive] = true
41:             it[createdAt] = at
42:             it[lastSeenAt] = at
43:         }[UserDevices.id]
44:     }
45: }
````

## File: server/src/main/kotlin/ru/tinsurance/server/auth/LoginThrottle.kt
````kotlin
 1: package ru.tinsurance.server.auth
 2: 
 3: import ru.tinsurance.server.common.ApiException
 4: import ru.tinsurance.server.common.int
 5: import ru.tinsurance.server.common.minutes
 6: import io.ktor.http.*
 7: import io.ktor.server.config.*
 8: import java.time.Duration
 9: import java.time.Instant
10: import java.util.concurrent.ConcurrentHashMap
11: 
12: class TooManyAttemptsException(val retryAfterSeconds: Long) :
13:     ApiException(HttpStatusCode.TooManyRequests, "TOO_MANY_ATTEMPTS", "Слишком много неудачных попыток входа. Попробуйте через $retryAfterSeconds с")
14: 
15: data class LoginThrottleConfig(
16:     val maxFailures: Int,
17:     val window: Duration,
18:     val lock: Duration,
19: ) {
20:     companion object {
21:         fun from(config: ApplicationConfig) = LoginThrottleConfig(
22:             maxFailures = config.int("security.maxFailedLogins", 5),
23:             window = config.minutes("security.failedLoginWindowMinutes", 15),
24:             lock = config.minutes("security.loginLockMinutes", 5),
25:         )
26:     }
27: }
28: 
29: /**
30:  * Защита от перебора пароля одного логина: после maxFailures неудач за window вход блокируется на lock.
31:  * Хранится в памяти процесса — достаточно для одного экземпляра сервера.
32:  */
33: class LoginThrottle(private val config: LoginThrottleConfig, private val now: () -> Instant = Instant::now) {
34: 
35:     private class State {
36:         val failures = ArrayDeque<Instant>()
37:         var lockedUntil: Instant? = null
38:     }
39: 
40:     private val states = ConcurrentHashMap<String, State>()
41: 
42:     fun checkAllowed(key: String) {
43:         val state = states[key] ?: return
44:         synchronized(state) {
45:             val until = state.lockedUntil ?: return
46:             val left = Duration.between(now(), until).seconds
47:             if (left > 0) throw TooManyAttemptsException(left)
48:             state.lockedUntil = null
49:         }
50:     }
51: 
52:     fun onFailure(key: String) {
53:         cleanupIfLarge()
54:         val state = states.computeIfAbsent(key) { State() }
55:         synchronized(state) {
56:             val t = now()
57:             state.failures.addLast(t)
58:             while (state.failures.isNotEmpty() && state.failures.first() < t - config.window) state.failures.removeFirst()
59:             if (state.failures.size >= config.maxFailures) {
60:                 state.lockedUntil = t + config.lock
61:                 state.failures.clear()
62:             }
63:         }
64:     }
65: 
66:     fun onSuccess(key: String) {
67:         states.remove(key)
68:     }
69: 
70:     /** Не даём таблице расти бесконечно от перебора случайных логинов. */
71:     private fun cleanupIfLarge() {
72:         if (states.size < MAX_TRACKED) return
73:         val t = now()
74:         states.entries.removeIf { (_, s) ->
75:             synchronized(s) {
76:                 (s.lockedUntil == null || s.lockedUntil!! < t) && (s.failures.lastOrNull()?.let { it < t - config.window } ?: true)
77:             }
78:         }
79:     }
80: 
81:     private companion object {
82:         const val MAX_TRACKED = 10_000
83:     }
84: }
````

## File: server/src/main/kotlin/ru/tinsurance/server/auth/Security.kt
````kotlin
 1: package ru.tinsurance.server.auth
 2: 
 3: import ru.tinsurance.api.ErrorResponse
 4: import ru.tinsurance.api.Role
 5: import ru.tinsurance.server.claims.Actor
 6: import io.ktor.http.*
 7: import io.ktor.server.application.*
 8: import io.ktor.server.auth.*
 9: import io.ktor.server.auth.jwt.*
10: import io.ktor.server.plugins.*
11: import io.ktor.server.plugins.ratelimit.*
12: import io.ktor.server.response.*
13: import io.ktor.server.routing.*
14: import kotlin.time.Duration.Companion.minutes
15: 
16: const val AUTH_MOBILE = "mobile"
17: const val AUTH_OPERATOR = "operator"
18: 
19: data class UserPrincipal(val userId: Long, val role: Role, val sessionId: Long)
20: 
21: /** Лимит частоты для /auth/… — от перебора паролей по многим логинам с одного адреса. */
22: val AUTH_RATE_LIMIT = RateLimitName("auth")
23: 
24: /** [sessionActive] — проверка по БД: подпись JWT сама по себе не знает о выходе пользователя. */
25: fun Application.configureSecurity(
26:     tokens: TokenService,
27:     authRequestsPerMinute: Int,
28:     sessionActive: suspend (UserPrincipal) -> Boolean,
29: ) {
30:     install(RateLimit) {
31:         register(AUTH_RATE_LIMIT) {
32:             rateLimiter(limit = authRequestsPerMinute, refillPeriod = 1.minutes)
33:             requestKey { call -> call.request.origin.remoteAddress }
34:         }
35:     }
36:     install(Authentication) {
37:         jwt(AUTH_MOBILE) {
38:             verifier(tokens.verifier(Channel.MOBILE))
39:             validate { credential -> credential.toPrincipal(setOf(Role.CLIENT))?.takeIf { sessionActive(it) } }
40:             challenge { _, _ -> call.respondUnauthorized() }
41:         }
42:         jwt(AUTH_OPERATOR) {
43:             verifier(tokens.verifier(Channel.WEB))
44:             validate { credential -> credential.toPrincipal(setOf(Role.OPERATOR, Role.ADMIN))?.takeIf { sessionActive(it) } }
45:             challenge { _, _ -> call.respondUnauthorized() }
46:         }
47:     }
48: }
49: 
50: private fun JWTCredential.toPrincipal(allowed: Set<Role>): UserPrincipal? {
51:     val role = payload.getClaim(TokenService.CLAIM_ROLE).asString()
52:         ?.let { runCatching { Role.valueOf(it) }.getOrNull() } ?: return null
53:     if (role !in allowed) return null
54:     return UserPrincipal(
55:         userId = payload.subject?.toLongOrNull() ?: return null,
56:         role = role,
57:         sessionId = payload.getClaim(TokenService.CLAIM_SESSION).asLong() ?: return null,
58:     )
59: }
60: 
61: private suspend fun ApplicationCall.respondUnauthorized() =
62:     respond(HttpStatusCode.Unauthorized, ErrorResponse("UNAUTHORIZED", "Требуется вход"))
63: 
64: val UserPrincipal.actor get() = Actor.user(role, userId)
65: 
66: val RoutingCall.user: UserPrincipal
67:     get() = principal<UserPrincipal>() ?: error("Маршрут не защищён authenticate()")
````

## File: server/src/main/kotlin/ru/tinsurance/server/auth/SessionRepository.kt
````kotlin
 1: package ru.tinsurance.server.auth
 2: 
 3: import org.jetbrains.exposed.v1.core.JoinType
 4: import org.jetbrains.exposed.v1.core.ResultRow
 5: import org.jetbrains.exposed.v1.core.and
 6: import org.jetbrains.exposed.v1.core.eq
 7: import org.jetbrains.exposed.v1.core.greater
 8: import org.jetbrains.exposed.v1.core.isNull
 9: import org.jetbrains.exposed.v1.core.less
10: import org.jetbrains.exposed.v1.core.or
11: import org.jetbrains.exposed.v1.jdbc.deleteWhere
12: import org.jetbrains.exposed.v1.jdbc.insert
13: import org.jetbrains.exposed.v1.jdbc.select
14: import org.jetbrains.exposed.v1.jdbc.selectAll
15: import org.jetbrains.exposed.v1.jdbc.update
16: import ru.tinsurance.server.db.AuthSessions
17: import ru.tinsurance.server.db.Users
18: import java.time.OffsetDateTime
19: 
20: /** Сессии входа: в БД хранится только хэш refresh-токена. Вызывается внутри транзакции. */
21: object SessionRepository {
22: 
23:     fun create(userId: Long, channel: Channel, deviceId: Long?, refreshHash: String, userAgent: String?, expiresAt: OffsetDateTime, at: OffsetDateTime): Long =
24:         AuthSessions.insert {
25:             it[AuthSessions.userId] = userId
26:             it[clientType] = channel.clientType
27:             it[AuthSessions.deviceId] = deviceId
28:             it[refreshTokenHash] = refreshHash
29:             it[AuthSessions.userAgent] = userAgent?.take(500)
30:             it[createdAt] = at
31:             it[lastUsedAt] = at
32:             it[AuthSessions.expiresAt] = expiresAt
33:         }[AuthSessions.id]
34: 
35:     fun findActiveForUpdate(refreshHash: String, channel: Channel, now: OffsetDateTime): ResultRow? =
36:         AuthSessions.selectAll()
37:             .where {
38:                 (AuthSessions.refreshTokenHash eq refreshHash) and (AuthSessions.clientType eq channel.clientType) and
39:                     AuthSessions.revokedAt.isNull() and (AuthSessions.expiresAt greater now)
40:             }
41:             .forUpdate()
42:             .singleOrNull()
43: 
44:     fun revoke(sessionId: Long, at: OffsetDateTime) {
45:         AuthSessions.update({ (AuthSessions.id eq sessionId) and AuthSessions.revokedAt.isNull() }) {
46:             it[revokedAt] = at
47:             it[lastUsedAt] = at
48:         }
49:     }
50: 
51:     /** Удаляет сессии, истёкшие или отозванные раньше [before]; возвращает их число. */
52:     fun deleteStale(before: OffsetDateTime): Int =
53:         AuthSessions.deleteWhere { (AuthSessions.expiresAt less before) or (AuthSessions.revokedAt less before) }
54: 
55:     /** Сессия не отозвана, не истекла, пользователь не заблокирован. */
56:     fun isActive(sessionId: Long, userId: Long, now: OffsetDateTime): Boolean =
57:         AuthSessions.join(Users, JoinType.INNER, AuthSessions.userId, Users.id)
58:             .select(AuthSessions.id)
59:             .where {
60:                 (AuthSessions.id eq sessionId) and (AuthSessions.userId eq userId) and AuthSessions.revokedAt.isNull() and
61:                     (AuthSessions.expiresAt greater now) and (Users.isActive eq true)
62:             }
63:             .any()
64: }
````

## File: server/src/main/kotlin/ru/tinsurance/server/auth/Tokens.kt
````kotlin
  1: package ru.tinsurance.server.auth
  2: 
  3: import at.favre.lib.crypto.bcrypt.BCrypt
  4: import com.auth0.jwt.JWT
  5: import com.auth0.jwt.JWTVerifier
  6: import com.auth0.jwt.algorithms.Algorithm
  7: import ru.tinsurance.server.common.AppMode
  8: import ru.tinsurance.server.common.stringOrNull
  9: import io.ktor.server.config.*
 10: import org.slf4j.LoggerFactory
 11: import java.security.MessageDigest
 12: import java.security.SecureRandom
 13: import java.time.Duration
 14: import java.time.Instant
 15: import java.util.Base64
 16: import java.util.Date
 17: 
 18: /** Откуда вход: у каждого канала своя аудитория JWT, провайдер аутентификации и срок жизни сессии. */
 19: enum class Channel(val clientType: String, val audience: String, val authProvider: String) {
 20:     MOBILE("MOBILE", "tstrah-mobile", AUTH_MOBILE),
 21:     WEB("WEB", "tstrah-operator", AUTH_OPERATOR),
 22: }
 23: 
 24: data class JwtConfig(
 25:     val secret: String,
 26:     val issuer: String,
 27:     val accessTokenTtl: Duration,
 28:     val mobileRefreshTtl: Duration,
 29:     val webRefreshTtl: Duration,
 30: ) {
 31:     fun refreshTtl(channel: Channel) = if (channel == Channel.MOBILE) mobileRefreshTtl else webRefreshTtl
 32: 
 33:     companion object {
 34:         private const val MIN_SECRET_LENGTH = 32
 35: 
 36:         /** PROD: без JWT_SECRET сервер не стартует. DEV: без секрета — случайный до перезапуска. */
 37:         fun from(config: ApplicationConfig, mode: AppMode): JwtConfig {
 38:             val secret = config.stringOrNull("jwt.secret") ?: when (mode) {
 39:                 AppMode.PROD -> error("JWT_SECRET не задан. В режиме prod он обязателен (не короче $MIN_SECRET_LENGTH символов)")
 40:                 AppMode.DEV -> {
 41:                     LoggerFactory.getLogger(JwtConfig::class.java)
 42:                         .warn("JWT_SECRET не задан — используется случайный секрет до перезапуска (режим dev)")
 43:                     ByteArray(48).also(SecureRandom()::nextBytes).let { Base64.getEncoder().encodeToString(it) }
 44:                 }
 45:             }
 46:             require(secret.length >= MIN_SECRET_LENGTH) { "JWT_SECRET должен быть не короче $MIN_SECRET_LENGTH символов" }
 47:             return JwtConfig(
 48:                 secret = secret,
 49:                 issuer = config.property("jwt.issuer").getString(),
 50:                 accessTokenTtl = Duration.ofMinutes(config.property("jwt.accessTokenTtlMinutes").getString().toLong()),
 51:                 mobileRefreshTtl = Duration.ofDays(config.property("jwt.mobileRefreshTtlDays").getString().toLong()),
 52:                 webRefreshTtl = Duration.ofHours(config.property("jwt.webRefreshTtlHours").getString().toLong()),
 53:             )
 54:         }
 55:     }
 56: }
 57: 
 58: class TokenService(val config: JwtConfig) {
 59:     private val algorithm = Algorithm.HMAC256(config.secret)
 60:     private val random = SecureRandom()
 61: 
 62:     fun verifier(channel: Channel): JWTVerifier =
 63:         JWT.require(algorithm).withIssuer(config.issuer).withAudience(channel.audience).build()
 64: 
 65:     fun accessToken(userId: Long, role: String, sessionId: Long, channel: Channel): String =
 66:         JWT.create()
 67:             .withIssuer(config.issuer)
 68:             .withAudience(channel.audience)
 69:             .withSubject(userId.toString())
 70:             .withClaim(CLAIM_ROLE, role)
 71:             .withClaim(CLAIM_SESSION, sessionId)
 72:             .withExpiresAt(Date.from(Instant.now().plus(config.accessTokenTtl)))
 73:             .sign(algorithm)
 74: 
 75:     /** Случайная строка; в БД хранится только её SHA-256. */
 76:     fun newRefreshToken(): String {
 77:         val bytes = ByteArray(32).also(random::nextBytes)
 78:         return Base64.getUrlEncoder().withoutPadding().encodeToString(bytes)
 79:     }
 80: 
 81:     fun hash(refreshToken: String): String =
 82:         MessageDigest.getInstance("SHA-256").digest(refreshToken.toByteArray())
 83:             .joinToString("") { "%02x".format(it) }
 84: 
 85:     companion object {
 86:         const val CLAIM_ROLE = "role"
 87:         const val CLAIM_SESSION = "sid"
 88:     }
 89: }
 90: 
 91: object PasswordHasher {
 92:     private const val COST = 10
 93: 
 94:     // Сверяемся с этим хешем, если пользователь не найден: ответ занимает столько же времени,
 95:     // и по задержке нельзя понять, существует ли такой телефон/email.
 96:     private val dummyHash = hash("dummy-password-for-timing")
 97: 
 98:     fun hash(password: String): String =
 99:         BCrypt.withDefaults().hashToString(COST, password.toCharArray())
100: 
101:     fun verify(password: String, hash: String?): Boolean {
102:         val result = BCrypt.verifyer().verify(password.toCharArray(), hash ?: dummyHash)
103:         return hash != null && result.verified
104:     }
105: }
````

## File: server/src/main/kotlin/ru/tinsurance/server/claims/Actor.kt
````kotlin
 1: package ru.tinsurance.server.claims
 2: 
 3: import ru.tinsurance.api.ActorType
 4: import ru.tinsurance.api.Role
 5: 
 6: data class Actor(val type: ActorType, val id: Long?) {
 7:     companion object {
 8:         val SYSTEM = Actor(ActorType.SYSTEM, null)
 9:         fun client(id: Long) = Actor(ActorType.CLIENT, id)
10:         fun user(role: Role, id: Long) = Actor(ActorType.valueOf(role.name), id)
11:     }
12: }
````

## File: server/src/main/kotlin/ru/tinsurance/server/claims/AuditWriter.kt
````kotlin
 1: package ru.tinsurance.server.claims
 2: 
 3: import kotlinx.serialization.json.JsonElement
 4: import org.jetbrains.exposed.v1.jdbc.insert
 5: import ru.tinsurance.server.db.AuditLog
 6: import java.time.OffsetDateTime
 7: 
 8: enum class AuditEntity { CLAIM, FILE, DECISION }
 9: 
10: /** Журнал действий (audit_log). Вызывается внутри транзакции. */
11: object AuditWriter {
12: 
13:     fun record(
14:         claimId: Long,
15:         entity: AuditEntity,
16:         entityId: Long,
17:         action: String,
18:         actor: Actor,
19:         newValue: JsonElement? = null,
20:         oldValue: JsonElement? = null,
21:         comment: String? = null,
22:         at: OffsetDateTime = OffsetDateTime.now(),
23:     ) {
24:         AuditLog.insert {
25:             it[AuditLog.claimId] = claimId
26:             it[entityType] = entity.name
27:             it[AuditLog.entityId] = entityId
28:             it[AuditLog.action] = action
29:             it[AuditLog.oldValue] = oldValue
30:             it[AuditLog.newValue] = newValue
31:             it[actorType] = actor.type
32:             it[actorId] = actor.id
33:             it[AuditLog.comment] = comment
34:             it[createdAt] = at
35:         }
36:     }
37: }
````

## File: server/src/main/kotlin/ru/tinsurance/server/claims/ClaimDecisionWriter.kt
````kotlin
 1: package ru.tinsurance.server.claims
 2: 
 3: import kotlinx.serialization.json.JsonElement
 4: import kotlinx.serialization.json.JsonObject
 5: import org.jetbrains.exposed.v1.core.ResultRow
 6: import org.jetbrains.exposed.v1.core.and
 7: import org.jetbrains.exposed.v1.core.eq
 8: import org.jetbrains.exposed.v1.jdbc.insert
 9: import org.jetbrains.exposed.v1.jdbc.selectAll
10: import org.jetbrains.exposed.v1.jdbc.update
11: import ru.tinsurance.api.DecisionAction
12: import ru.tinsurance.api.DecisionKind
13: import ru.tinsurance.api.DecisionSource
14: import ru.tinsurance.server.db.ClaimDecisions
15: import java.time.OffsetDateTime
16: 
17: /**
18:  * Решения по обращению (claim_decisions) только добавляются: новое решение того же вида становится действующим,
19:  * предыдущее остаётся в истории со ссылкой supersedes_id. Вызывается внутри транзакции.
20:  */
21: object ClaimDecisionWriter {
22: 
23:     fun current(claimId: Long, kind: DecisionKind): ResultRow? =
24:         ClaimDecisions.selectAll()
25:             .where { (ClaimDecisions.claimId eq claimId) and (ClaimDecisions.kind eq kind) and (ClaimDecisions.isCurrent eq true) }
26:             .singleOrNull()
27: 
28:     fun setBySystem(
29:         claimId: Long, kind: DecisionKind, value: JsonObject, confidence: Float?, reason: String, ruleVersion: String,
30:         at: OffsetDateTime,
31:     ): Long = replaceCurrent(claimId, kind, at) { previous ->
32:         NewDecision(DecisionSource.SYSTEM, DecisionAction.SET, value, confidence, reason, ruleVersion, previous, createdBy = null)
33:     }
34: 
35:     /** Сотрудник согласен с действующим решением: значение то же, причина не нужна. */
36:     fun confirm(current: ResultRow, staffId: Long, at: OffsetDateTime): Long =
37:         replaceCurrent(current[ClaimDecisions.claimId], current[ClaimDecisions.kind], at) { previous ->
38:             NewDecision(
39:                 DecisionSource.OPERATOR, DecisionAction.CONFIRM, current[ClaimDecisions.value],
40:                 current[ClaimDecisions.confidence], reason = null, ruleVersion = current[ClaimDecisions.ruleVersion],
41:                 supersedesId = previous, createdBy = staffId,
42:             )
43:         }
44: 
45:     /** Сотрудник задаёт своё значение: OVERRIDE, если было решение системы, иначе SET. Причина обязательна. */
46:     fun overrideBy(claimId: Long, kind: DecisionKind, value: JsonObject, reason: String, staffId: Long, at: OffsetDateTime): Long =
47:         replaceCurrent(claimId, kind, at) { previous ->
48:             NewDecision(
49:                 DecisionSource.OPERATOR, if (previous != null) DecisionAction.OVERRIDE else DecisionAction.SET,
50:                 value, confidence = null, reason = reason, ruleVersion = null, supersedesId = previous, createdBy = staffId,
51:             )
52:         }
53: 
54:     private class NewDecision(
55:         val source: DecisionSource, val action: DecisionAction, val value: JsonElement, val confidence: Float?,
56:         val reason: String?, val ruleVersion: String?, val supersedesId: Long?, val createdBy: Long?,
57:     )
58: 
59:     private fun replaceCurrent(claimId: Long, kind: DecisionKind, at: OffsetDateTime, build: (previous: Long?) -> NewDecision): Long {
60:         val previous = current(claimId, kind)?.get(ClaimDecisions.id)
61:         previous?.let { id -> ClaimDecisions.update({ ClaimDecisions.id eq id }) { it[isCurrent] = false } }
62:         val d = build(previous)
63:         return ClaimDecisions.insert {
64:             it[ClaimDecisions.claimId] = claimId
65:             it[ClaimDecisions.kind] = kind
66:             it[decisionSource] = d.source
67:             it[action] = d.action
68:             it[value] = d.value
69:             it[confidence] = d.confidence
70:             it[reason] = d.reason
71:             it[ruleVersion] = d.ruleVersion
72:             it[supersedesId] = d.supersedesId
73:             it[isCurrent] = true
74:             it[createdBy] = d.createdBy
75:             it[createdAt] = at
76:         }[ClaimDecisions.id]
77:     }
78: }
````

## File: server/src/main/kotlin/ru/tinsurance/server/claims/ClaimInput.kt
````kotlin
 1: package ru.tinsurance.server.claims
 2: 
 3: import kotlinx.serialization.json.JsonObject
 4: import kotlinx.serialization.json.add
 5: import kotlinx.serialization.json.buildJsonObject
 6: import kotlinx.serialization.json.put
 7: import kotlinx.serialization.json.putJsonArray
 8: import kotlinx.serialization.json.addJsonObject
 9: import ru.tinsurance.api.ClaimField
10: import ru.tinsurance.api.ParticipantInput
11: import ru.tinsurance.api.mobile.CreateClaimRequest
12: import ru.tinsurance.api.mobile.UpdateClaimRequest
13: import ru.tinsurance.server.common.iso
14: import ru.tinsurance.server.common.normalizePhone
15: import ru.tinsurance.server.common.parseDateTime
16: import java.time.OffsetDateTime
17: 
18: /** Поля обращения от клиента — общие для создания и изменения. null — не задано. */
19: data class ClaimInput(
20:     val policyId: Long? = null,
21:     val eventType: String? = null,
22:     val eventAt: OffsetDateTime? = null,
23:     val eventLocation: String? = null,
24:     val description: String? = null,
25:     val contactPhone: String? = null,
26:     val participants: List<ParticipantInput>? = null,
27:     val details: JsonObject? = null,
28: ) {
29:     fun normalized() = copy(
30:         eventLocation = eventLocation?.trim(),
31:         description = description?.trim(),
32:         contactPhone = contactPhone?.let(::normalizePhone),
33:     )
34: 
35:     /** Изменённые поля в виде JSON для журнала; ключи совпадают с именами полей API. */
36:     fun changes(): JsonObject = buildJsonObject {
37:         policyId?.let { put(ClaimField.POLICY.apiName, it) }
38:         eventType?.let { put(ClaimField.EVENT_TYPE.apiName, it) }
39:         eventAt?.let { put(ClaimField.EVENT_AT.apiName, it.iso()) }
40:         eventLocation?.let { put(ClaimField.EVENT_LOCATION.apiName, it) }
41:         description?.let { put(ClaimField.DESCRIPTION.apiName, it) }
42:         contactPhone?.let { put(ClaimField.CONTACT_PHONE.apiName, it) }
43:         participants?.let { list ->
44:             putJsonArray(ClaimField.PARTICIPANTS) {
45:                 list.forEach { p -> addJsonObject { put("role", p.role); put("fullName", p.fullName.trim()) } }
46:             }
47:         }
48:         details?.forEach { (key, value) -> put(key, value) }
49:     }
50: 
51:     companion object {
52:         fun from(r: CreateClaimRequest) = ClaimInput(
53:             r.policyId, r.eventType, r.eventAt?.let { parseDateTime(it, "eventAt") },
54:             r.eventLocation, r.description, r.contactPhone, r.participants, r.details,
55:         )
56: 
57:         fun from(r: UpdateClaimRequest) = ClaimInput(
58:             r.policyId, r.eventType, r.eventAt?.let { parseDateTime(it, "eventAt") },
59:             r.eventLocation, r.description, r.contactPhone, r.participants, r.details,
60:         )
61:     }
62: }
````

## File: server/src/main/kotlin/ru/tinsurance/server/claims/ClaimInputValidator.kt
````kotlin
 1: package ru.tinsurance.server.claims
 2: 
 3: import kotlinx.serialization.json.*
 4: import org.jetbrains.exposed.v1.core.ResultRow
 5: import ru.tinsurance.api.FieldKind
 6: import ru.tinsurance.api.FieldValueType
 7: import ru.tinsurance.api.ParticipantInput
 8: import ru.tinsurance.server.common.ValidationException
 9: import ru.tinsurance.server.db.Claims
10: import java.time.Duration
11: import java.time.OffsetDateTime
12: 
13: object ClaimInputValidator {
14:     private const val MAX_PARTICIPANTS = 20
15:     private val PARTICIPANT_ROLES = setOf("APPLICANT_DRIVER", "OTHER_DRIVER", "VICTIM", "WITNESS")
16:     /** Допуск на расхождение часов телефона и сервера. */
17:     private val EVENT_CLOCK_SKEW: Duration = Duration.ofMinutes(5)
18: 
19:     /** Размеры и участники — без БД, до транзакции. */
20:     fun validate(input: ClaimInput) {
21:         checkLength("eventLocation", input.eventLocation, 500)
22:         checkLength("description", input.description, 4000)
23:         checkLength("contactPhone", input.contactPhone, 32)
24:         input.participants?.let(::validateParticipants)
25:         input.details?.forEach { (key, value) ->
26:             if (value is JsonPrimitive && value.isString) checkLength(key, value.content, 2000)
27:         }
28:     }
29: 
30:     /** Полис клиента и тип события существуют. Внутри транзакции. */
31:     fun checkReferences(clientId: Long, input: ClaimInput) {
32:         input.policyId?.let { if (!PolicyRepository.isOwnedBy(it, clientId)) throw ValidationException("Полис не найден") }
33:         input.eventType?.let { if (!ClaimRepository.eventTypeExists(it)) throw ValidationException("Неизвестный тип события: $it") }
34:     }
35: 
36:     /** Только ключи, предусмотренные для типа события, и значения нужного вида. Внутри транзакции. */
37:     fun validateDetails(eventType: String?, details: JsonObject) {
38:         if (details.isEmpty()) return
39:         val type = eventType ?: throw ValidationException("Дополнительные сведения зависят от типа события — сначала укажите eventType")
40:         val rules = ClaimRules.fields(type).filter { it.kind == FieldKind.DETAIL }.associateBy { it.code }
41:         details.forEach { (key, value) ->
42:             val rule = rules[key] ?: throw ValidationException("Поле «$key» не предусмотрено для типа события $type")
43:             if (!matches(value, rule.valueType)) {
44:                 throw ValidationException("Поле «${rule.title}»: ожидается значение типа ${rule.valueType}")
45:             }
46:         }
47:     }
48: 
49:     /** Дата события не в будущем и в периоде действия полиса. Внутри транзакции. */
50:     fun validateEventDate(claim: ResultRow) {
51:         val eventAt = claim[Claims.eventAt]!!
52:         if (eventAt.isAfter(OffsetDateTime.now().plus(EVENT_CLOCK_SKEW))) {
53:             throw ValidationException("Дата события не может быть в будущем")
54:         }
55:         val policy = PolicyRepository.get(claim[Claims.policyId]!!)
56:         val eventDate = eventAt.toLocalDate()
57:         if (eventDate < policy.validFrom || eventDate > policy.validTo) {
58:             throw ValidationException(
59:                 "Дата события вне периода действия полиса ${policy.number} (${policy.validFrom} — ${policy.validTo})"
60:             )
61:         }
62:     }
63: 
64:     private fun validateParticipants(list: List<ParticipantInput>) {
65:         if (list.size > MAX_PARTICIPANTS) throw ValidationException("Участников не больше $MAX_PARTICIPANTS")
66:         list.forEach { p ->
67:             checkLength("participants.fullName", p.fullName, 200)
68:             checkLength("participants.phone", p.phone, 32)
69:             checkLength("participants.insurer", p.insurer, 200)
70:             checkLength("participants.note", p.note, 1000)
71:             checkLength("participants.vehicle", p.vehicle?.toString(), 2000)
72:         }
73:         list.forEach { p ->
74:             if (p.role !in PARTICIPANT_ROLES) throw ValidationException("Роль участника: одна из ${PARTICIPANT_ROLES.joinToString()}")
75:             if (p.fullName.isBlank()) throw ValidationException("Укажите имя участника")
76:         }
77:     }
78: 
79:     private fun matches(value: JsonElement, type: FieldValueType): Boolean = value is JsonNull || when (type) {
80:         FieldValueType.BOOLEAN -> value is JsonPrimitive && !value.isString && value.booleanOrNull != null
81:         FieldValueType.NUMBER -> value is JsonPrimitive && !value.isString && value.doubleOrNull != null
82:         FieldValueType.STRING -> value is JsonPrimitive && value.isString
83:         FieldValueType.LIST -> true
84:     }
85: 
86:     private fun checkLength(field: String, value: String?, max: Int) {
87:         if (value != null && value.length > max) throw ValidationException("Поле «$field»: не длиннее $max символов")
88:     }
89: }
````

## File: server/src/main/kotlin/ru/tinsurance/server/claims/ClaimIntake.kt
````kotlin
 1: package ru.tinsurance.server.claims
 2: 
 3: import kotlinx.serialization.json.*
 4: import ru.tinsurance.api.ClaimStatus
 5: import ru.tinsurance.api.DecisionKind
 6: import ru.tinsurance.api.InfoRequestStatus
 7: import ru.tinsurance.server.jobs.JobQueue
 8: import ru.tinsurance.server.jobs.JobType
 9: import java.time.OffsetDateTime
10: 
11: /**
12:  * Приём обращения: решение о комплектности, запрос материалов, переход к анализу.
13:  * Вызывается при отправке клиентом и фоновым воркером. Внутри транзакции.
14:  */
15: object ClaimIntake {
16:     const val COMPLETENESS_RULES_VERSION = "completeness-v2"
17: 
18:     fun recordCompleteness(claimId: Long, result: CompletenessResult, at: OffsetDateTime) {
19:         ClaimDecisionWriter.setBySystem(
20:             claimId, DecisionKind.COMPLETENESS,
21:             value = completenessJson(result),
22:             confidence = null,
23:             reason = if (result.complete) "Комплект полный" else "Не хватает: ${result.summary()}",
24:             ruleVersion = COMPLETENESS_RULES_VERSION,
25:             at = at,
26:         )
27:     }
28: 
29:     /** Комплект полный: SUBMITTED → IN_ANALYSIS и задача ROUTE_CLAIM, которая дождётся анализа фото. */
30:     fun startAnalysis(claimId: Long, at: OffsetDateTime) {
31:         if (ManualMaterialsRepository.open(claimId) == null) {
32:             InfoRequestRepository.closeOpen(claimId, InfoRequestStatus.FULFILLED, at)
33:         }
34:         ClaimStatusService.transition(
35:             claimId, ClaimStatus.SUBMITTED, ClaimStatus.IN_ANALYSIS, Actor.SYSTEM,
36:             reason = "Комплект материалов полный", at = at,
37:         )
38:         JobQueue.enqueue(
39:             JobType.ROUTE_CLAIM,
40:             buildJsonObject { put("claimId", claimId) },
41:             dedupKey = "ROUTE_CLAIM:claim:$claimId",
42:         )
43:     }
44: 
45:     /** Не хватает материалов: новый запрос с актуальным перечнем, обращение возвращается клиенту. */
46:     fun requestMaterials(claimId: Long, from: ClaimStatus, result: CompletenessResult, dueDays: Long, at: OffsetDateTime) {
47:         if (ManualMaterialsRepository.open(claimId) != null) {
48:             ClaimStatusService.transition(claimId, from, ClaimStatus.NEEDS_INFO, Actor.SYSTEM,
49:                 clientComment = "Дополните материалы по запросу оператора. ${result.summary()}", at = at)
50:             return
51:         }
52:         InfoRequestRepository.closeOpen(claimId, InfoRequestStatus.CANCELLED, at)
53:         InfoRequestRepository.createFromCompleteness(claimId, result, dueDays, at)
54:         val missing = "Не хватает: ${result.summary()}"
55:         ClaimStatusService.transition(
56:             claimId, from, ClaimStatus.NEEDS_INFO, Actor.SYSTEM,
57:             reason = missing, clientComment = missing, at = at,
58:         )
59:     }
60: 
61:     fun returnForManualMaterials(claimId: Long, at: OffsetDateTime): Boolean {
62:         val missing = ManualMaterialsChecker.unfulfilled(claimId)
63:         if (missing.isEmpty()) return false
64:         ClaimStatusService.transition(claimId, ClaimStatus.IN_ANALYSIS, ClaimStatus.NEEDS_INFO,
65:             Actor.SYSTEM, clientComment = "Выполните запрос оператора: ${missing.joinToString("; ")}", at = at)
66:         return true
67:     }
68: 
69:     private fun completenessJson(result: CompletenessResult) = buildJsonObject {
70:         put("complete", result.complete)
71:         putJsonArray("missingFields") { result.missingFields.forEach { add(it.code) } }
72:         putJsonArray("missingDocuments") {
73:             result.missingDocuments.forEach { d ->
74:                 addJsonObject {
75:                     put("documentType", d.documentType)
76:                     put("required", d.required)
77:                     put("uploaded", d.uploaded)
78:                 }
79:             }
80:         }
81:         putJsonArray("problemFiles") {
82:             result.problemFiles.forEach { f -> addJsonObject { put("fileId", f.fileId); put("issue", f.issue.name) } }
83:         }
84:     }
85: }
````

## File: server/src/main/kotlin/ru/tinsurance/server/claims/ClaimRepository.kt
````kotlin
 1: package ru.tinsurance.server.claims
 2: 
 3: import kotlinx.serialization.json.JsonObject
 4: import org.jetbrains.exposed.v1.core.ResultRow
 5: import org.jetbrains.exposed.v1.core.and
 6: import org.jetbrains.exposed.v1.core.eq
 7: import org.jetbrains.exposed.v1.core.plus
 8: import org.jetbrains.exposed.v1.core.isNull
 9: import org.jetbrains.exposed.v1.core.neq
10: import org.jetbrains.exposed.v1.jdbc.select
11: import org.jetbrains.exposed.v1.jdbc.insert
12: import org.jetbrains.exposed.v1.jdbc.selectAll
13: import org.jetbrains.exposed.v1.jdbc.update
14: import ru.tinsurance.api.ClaimStatus
15: import ru.tinsurance.server.common.NotFoundException
16: import ru.tinsurance.server.db.Claims
17: import ru.tinsurance.server.db.EventTypes
18: import java.time.OffsetDateTime
19: import kotlin.uuid.Uuid
20: 
21: /** Вызывается внутри транзакции. */
22: object ClaimRepository {
23: 
24:     /** Обращение клиента; чужое — 404, как несуществующее. */
25:     fun findOwned(clientId: Long, claimId: Long, forUpdate: Boolean = false): ResultRow {
26:         val query = Claims.selectAll().where { (Claims.id eq claimId) and (Claims.clientId eq clientId) }
27:         return (if (forUpdate) query.forUpdate() else query).singleOrNull()
28:             ?: throw NotFoundException("Обращение не найдено")
29:     }
30: 
31:     fun findForUpdate(claimId: Long): ResultRow? =
32:         Claims.selectAll().where { Claims.id eq claimId }.forUpdate().singleOrNull()
33: 
34:     fun isOwnedBy(claimId: Long, clientId: Long): Boolean =
35:         Claims.selectAll().where { (Claims.id eq claimId) and (Claims.clientId eq clientId) }.any()
36: 
37:     /** Черновики оператору не видны. */
38:     fun isVisibleToOperator(claimId: Long): Boolean =
39:         Claims.selectAll().where { (Claims.id eq claimId) and (Claims.status neq ClaimStatus.DRAFT) }.any()
40: 
41:     fun status(claimId: Long): ClaimStatus =
42:         Claims.select(Claims.status).where { Claims.id eq claimId }.single()[Claims.status]
43: 
44:     fun findByRequestId(requestId: Uuid): ResultRow? =
45:         Claims.selectAll().where { Claims.clientRequestId eq requestId }.singleOrNull()
46: 
47:     fun eventTypeExists(code: String): Boolean =
48:         !EventTypes.selectAll().where { EventTypes.code eq code }.empty()
49: 
50:     /** [input] уже проверен и нормализован. */
51:     fun insertDraft(clientId: Long, input: ClaimInput, requestId: Uuid?, at: OffsetDateTime): Long =
52:         Claims.insert {
53:             it[Claims.clientId] = clientId
54:             it[policyId] = input.policyId
55:             it[eventType] = input.eventType
56:             it[eventAt] = input.eventAt
57:             it[eventLocation] = input.eventLocation
58:             it[description] = input.description
59:             it[contactPhone] = input.contactPhone
60:             it[eventDetails] = input.details ?: JsonObject(emptyMap())
61:             it[status] = ClaimStatus.DRAFT
62:             it[statusChangedAt] = at
63:             it[requiresManualReview] = false
64:             it[clientRequestId] = requestId
65:             it[version] = 0
66:             it[createdAt] = at
67:             it[updatedAt] = at
68:         }[Claims.id]
69: 
70:     /** Меняет только заданные поля; [details] — уже объединённые с прежними. */
71:     fun update(claimId: Long, input: ClaimInput, details: JsonObject?) {
72:         Claims.update({ Claims.id eq claimId }) {
73:             input.policyId?.let { v -> it[policyId] = v }
74:             input.eventType?.let { v -> it[eventType] = v }
75:             input.eventAt?.let { v -> it[eventAt] = v }
76:             input.eventLocation?.let { v -> it[eventLocation] = v }
77:             input.description?.let { v -> it[description] = v }
78:             input.contactPhone?.let { v -> it[contactPhone] = v }
79:             details?.let { v -> it[eventDetails] = v }
80:             it[version] = Claims.version + 1
81:         }
82:     }
83: 
84:     fun markDuplicateOf(claimId: Long, otherClaimId: Long) {
85:         Claims.update({ (Claims.id eq claimId) and Claims.duplicateOfClaimId.isNull() }) {
86:             it[duplicateOfClaimId] = otherClaimId
87:         }
88:     }
89: }
````

## File: server/src/main/kotlin/ru/tinsurance/server/claims/ClaimRules.kt
````kotlin
 1: package ru.tinsurance.server.claims
 2: 
 3: import org.jetbrains.exposed.v1.core.JoinType
 4: import org.jetbrains.exposed.v1.core.eq
 5: import org.jetbrains.exposed.v1.jdbc.selectAll
 6: import ru.tinsurance.api.ClaimField
 7: import ru.tinsurance.api.FieldKind
 8: import ru.tinsurance.api.FieldValueType
 9: import ru.tinsurance.server.db.DocumentTypes
10: import ru.tinsurance.server.db.EventTypeFields
11: import ru.tinsurance.server.db.RequiredDocuments
12: 
13: /** Минимум для регистрации обращения: без этих полей оно остаётся черновиком (их же требует CHECK в БД). */
14: val CORE_FIELDS = listOf(ClaimField.POLICY, ClaimField.EVENT_TYPE, ClaimField.EVENT_AT)
15: 
16: data class FieldRule(val code: String, val title: String, val kind: FieldKind, val valueType: FieldValueType, val required: Boolean)
17: 
18: data class DocumentRule(val documentType: String, val name: String, val minCount: Int, val allowedMimeTypes: List<String>, val maxSizeBytes: Long)
19: 
20: /** Правила по типу события из справочников. Вызывается внутри транзакции. */
21: object ClaimRules {
22: 
23:     fun fields(eventType: String): List<FieldRule> =
24:         EventTypeFields.selectAll()
25:             .where { EventTypeFields.eventType eq eventType }
26:             .orderBy(EventTypeFields.sortOrder)
27:             .map {
28:                 FieldRule(
29:                     code = it[EventTypeFields.fieldCode],
30:                     title = it[EventTypeFields.title],
31:                     kind = it[EventTypeFields.kind],
32:                     valueType = it[EventTypeFields.valueType],
33:                     required = it[EventTypeFields.required],
34:                 )
35:             }
36: 
37:     fun documents(eventType: String): List<DocumentRule> =
38:         RequiredDocuments
39:             .join(DocumentTypes, JoinType.INNER, RequiredDocuments.documentType, DocumentTypes.code)
40:             .selectAll()
41:             .where { RequiredDocuments.eventType eq eventType }
42:             .orderBy(RequiredDocuments.documentType)
43:             .map {
44:                 DocumentRule(
45:                     documentType = it[RequiredDocuments.documentType],
46:                     name = it[DocumentTypes.name],
47:                     minCount = it[RequiredDocuments.minCount].toInt(),
48:                     allowedMimeTypes = it[DocumentTypes.allowedMimeTypes],
49:                     maxSizeBytes = it[DocumentTypes.maxSizeBytes],
50:                 )
51:             }
52: }
````

## File: server/src/main/kotlin/ru/tinsurance/server/claims/ClaimsConfig.kt
````kotlin
 1: package ru.tinsurance.server.claims
 2: 
 3: import io.ktor.server.config.*
 4: import ru.tinsurance.server.common.long
 5: 
 6: data class ClaimsConfig(
 7:     /** Сколько дней у клиента на дозагрузку материалов. */
 8:     val infoRequestDueDays: Long,
 9: ) {
10:     companion object {
11:         val DEFAULT = ClaimsConfig(infoRequestDueDays = 7)
12: 
13:         fun from(config: ApplicationConfig) = ClaimsConfig(
14:             infoRequestDueDays = config.long("claims.infoRequestDueDays", DEFAULT.infoRequestDueDays),
15:         )
16:     }
17: }
````

## File: server/src/main/kotlin/ru/tinsurance/server/claims/ClaimStatusService.kt
````kotlin
  1: package ru.tinsurance.server.claims
  2: 
  3: import kotlinx.serialization.json.JsonPrimitive
  4: import org.jetbrains.exposed.v1.core.Coalesce
  5: import org.jetbrains.exposed.v1.core.and
  6: import org.jetbrains.exposed.v1.core.eq
  7: import org.jetbrains.exposed.v1.core.plus
  8: import org.jetbrains.exposed.v1.javatime.timestampWithTimeZoneLiteral
  9: import org.jetbrains.exposed.v1.jdbc.insert
 10: import org.jetbrains.exposed.v1.jdbc.select
 11: import org.jetbrains.exposed.v1.jdbc.update
 12: import ru.tinsurance.api.ClaimStatus
 13: import ru.tinsurance.server.common.ConflictException
 14: import ru.tinsurance.server.common.ValidationException
 15: import ru.tinsurance.server.db.ClaimStatusHistory
 16: import ru.tinsurance.server.db.ClaimStatuses
 17: import ru.tinsurance.server.db.Claims
 18: import ru.tinsurance.server.notifications.StatusNotifications
 19: import java.time.OffsetDateTime
 20: 
 21: /** Единственное место, где меняется статус обращения. Вызывается внутри транзакции. */
 22: object ClaimStatusService {
 23: 
 24:     fun recordCreated(claimId: Long, actor: Actor, at: OffsetDateTime = OffsetDateTime.now()) {
 25:         insertHistory(claimId, from = null, to = ClaimStatus.DRAFT, actor, visible = true, at = at)
 26:         AuditWriter.record(claimId, AuditEntity.CLAIM, claimId, "CREATE", actor, at = at)
 27:     }
 28: 
 29:     /**
 30:      * [visibleToClient] null — как задано для статуса в справочнике; [reason] внутренний,
 31:      * клиент видит [clientTitle] и [clientComment].
 32:      */
 33:     fun transition(
 34:         claimId: Long,
 35:         from: ClaimStatus,
 36:         to: ClaimStatus,
 37:         actor: Actor,
 38:         reason: String? = null,
 39:         visibleToClient: Boolean? = null,
 40:         clientTitle: String? = null,
 41:         clientComment: String? = null,
 42:         at: OffsetDateTime = OffsetDateTime.now(),
 43:     ) {
 44:         ClaimTransitions.check(from, to, actor.type)
 45:         if (ClaimTransitions.requiresReason(to, actor.type) && reason.isNullOrBlank()) {
 46:             throw ValidationException("Для этого действия нужно указать причину — она попадёт в журнал")
 47:         }
 48:         updateStatus(claimId, from, to, at)
 49:         insertHistory(
 50:             claimId, from, to, actor,
 51:             visible = visibleToClient ?: isVisibleToClient(to),
 52:             reason = reason, clientTitle = clientTitle, clientComment = clientComment, at = at,
 53:         )
 54:         if (visibleToClient ?: isVisibleToClient(to)) {
 55:             StatusNotifications.create(claimId, to, clientTitle, clientComment, at)
 56:         }
 57:         AuditWriter.record(
 58:             claimId, AuditEntity.CLAIM, claimId, "STATUS_CHANGE", actor,
 59:             newValue = JsonPrimitive(to.name), oldValue = JsonPrimitive(from.name), comment = reason, at = at,
 60:         )
 61:     }
 62: 
 63:     /** `where status = from` защищает от гонки: если статус уже сменили, ничего не обновится. */
 64:     private fun updateStatus(claimId: Long, from: ClaimStatus, to: ClaimStatus, at: OffsetDateTime) {
 65:         val updated = Claims.update({ (Claims.id eq claimId) and (Claims.status eq from) }) {
 66:             it[status] = to
 67:             it[statusChangedAt] = at
 68:             it[version] = Claims.version + 1
 69:             if (from.isFinal) it[closedAt] = null
 70:             when (to) {
 71:                 // повторная отправка после дозагрузки не сдвигает обращение в конец очереди
 72:                 ClaimStatus.SUBMITTED -> it[submittedAt] = Coalesce(Claims.submittedAt, timestampWithTimeZoneLiteral(at))
 73:                 ClaimStatus.ASSIGNED -> it[assignedAt] = at
 74:                 ClaimStatus.COMPLETED, ClaimStatus.CANCELLED -> it[closedAt] = at
 75:                 else -> Unit
 76:             }
 77:         }
 78:         if (updated == 0) throw ConflictException("Статус обращения уже изменился, обновите данные")
 79:     }
 80: 
 81:     private fun isVisibleToClient(status: ClaimStatus): Boolean =
 82:         ClaimStatuses.select(ClaimStatuses.visibleToClient).where { ClaimStatuses.code eq status }.single()[ClaimStatuses.visibleToClient]
 83: 
 84:     private fun insertHistory(
 85:         claimId: Long, from: ClaimStatus?, to: ClaimStatus, actor: Actor, visible: Boolean,
 86:         reason: String? = null, clientTitle: String? = null, clientComment: String? = null, at: OffsetDateTime,
 87:     ) {
 88:         ClaimStatusHistory.insert {
 89:             it[ClaimStatusHistory.claimId] = claimId
 90:             it[fromStatus] = from
 91:             it[toStatus] = to
 92:             it[actorType] = actor.type
 93:             it[actorId] = actor.id
 94:             it[ClaimStatusHistory.reason] = reason
 95:             it[ClaimStatusHistory.clientTitle] = clientTitle
 96:             it[ClaimStatusHistory.clientComment] = clientComment
 97:             it[visibleToClient] = visible
 98:             it[createdAt] = at
 99:         }
100:     }
101: }
````

## File: server/src/main/kotlin/ru/tinsurance/server/claims/ClaimSubmission.kt
````kotlin
 1: package ru.tinsurance.server.claims
 2: 
 3: import io.ktor.http.*
 4: import ru.tinsurance.api.ClaimStatus
 5: import ru.tinsurance.server.common.ApiException
 6: import ru.tinsurance.server.common.ConflictException
 7: import ru.tinsurance.server.db.Claims
 8: import java.time.OffsetDateTime
 9: 
10: /**
11:  * Отправка обращения клиентом. Неполный комплект выявляется сразу: SUBMITTED → NEEDS_INFO с перечнем
12:  * недостающего, полный — SUBMITTED → IN_ANALYSIS. Вызывается внутри транзакции.
13:  */
14: class ClaimSubmission(private val config: ClaimsConfig) {
15: 
16:     fun submit(clientId: Long, claimId: Long) {
17:         val claim = ClaimRepository.findOwned(clientId, claimId, forUpdate = true)
18:         val status = claim[Claims.status]
19:         if (status != ClaimStatus.DRAFT && status != ClaimStatus.NEEDS_INFO) throw ConflictException("Обращение уже отправлено")
20: 
21:         ManualMaterialsChecker.requireFulfilled(claimId)
22:         val result = CompletenessChecker.check(claim)
23:         if (result.missingCoreFields.isNotEmpty()) {
24:             throw ApiException(
25:                 HttpStatusCode.BadRequest, "INCOMPLETE_DRAFT",
26:                 "Перед отправкой заполните: ${result.missingCoreFields.joinToString { it.title }}",
27:             )
28:         }
29:         ClaimInputValidator.validateEventDate(claim)
30: 
31:         val now = OffsetDateTime.now()
32:         ClaimStatusService.transition(
33:             claimId, status, ClaimStatus.SUBMITTED, Actor.client(clientId),
34:             clientTitle = if (status == ClaimStatus.NEEDS_INFO) "Получены дополнительные материалы" else null,
35:             at = now,
36:         )
37:         ClaimIntake.recordCompleteness(claimId, result, now)
38:         if (result.complete) {
39:             ClaimIntake.startAnalysis(claimId, now)
40:         } else {
41:             ClaimIntake.requestMaterials(claimId, ClaimStatus.SUBMITTED, result, config.infoRequestDueDays, now)
42:         }
43:     }
44: }
````

## File: server/src/main/kotlin/ru/tinsurance/server/claims/ClaimTransitions.kt
````kotlin
 1: package ru.tinsurance.server.claims
 2: 
 3: import io.ktor.http.*
 4: import ru.tinsurance.api.ActorType
 5: import ru.tinsurance.api.ActorType.*
 6: import ru.tinsurance.api.ClaimStatus
 7: import ru.tinsurance.api.ClaimStatus.*
 8: import ru.tinsurance.server.common.ApiException
 9: 
10: class IllegalTransitionException(message: String) : ApiException(HttpStatusCode.Conflict, "ILLEGAL_TRANSITION", message)
11: 
12: /**
13:  * Граф переходов статусов — копия таблицы status_transitions: код отказывает понятной ошибкой до запроса,
14:  * триггер БД остаётся страховкой. Совпадение графов проверяет ClaimTransitionsTest.
15:  */
16: object ClaimTransitions {
17:     val allowed: Map<Pair<ClaimStatus, ClaimStatus>, Set<ActorType>> = mapOf(
18:         (DRAFT to SUBMITTED) to setOf(CLIENT),
19:         (DRAFT to CANCELLED) to setOf(CLIENT),
20:         (NEEDS_INFO to SUBMITTED) to setOf(CLIENT),
21:         (SUBMITTED to NEEDS_INFO) to setOf(SYSTEM),
22:         (SUBMITTED to IN_ANALYSIS) to setOf(SYSTEM),
23:         (IN_ANALYSIS to NEEDS_INFO) to setOf(SYSTEM),
24:         (IN_ANALYSIS to QUEUED) to setOf(SYSTEM, ADMIN),
25:         (QUEUED to ASSIGNED) to setOf(SYSTEM, OPERATOR, ADMIN),
26:         (ASSIGNED to QUEUED) to setOf(OPERATOR, ADMIN),
27:         (ASSIGNED to IN_REVIEW) to setOf(OPERATOR),
28:         (IN_REVIEW to NEEDS_INFO) to setOf(OPERATOR),
29:         (IN_REVIEW to QUEUED) to setOf(OPERATOR, ADMIN),
30:         (IN_REVIEW to COMPLETED) to setOf(OPERATOR),
31:         (NEEDS_INFO to CANCELLED) to setOf(CLIENT, SYSTEM, OPERATOR, ADMIN),
32:         (QUEUED to CANCELLED) to setOf(OPERATOR, ADMIN),
33:         (ASSIGNED to CANCELLED) to setOf(OPERATOR, ADMIN),
34:         (IN_REVIEW to CANCELLED) to setOf(OPERATOR, ADMIN),
35:         (IN_ANALYSIS to CANCELLED) to setOf(ADMIN),
36:         (NEEDS_INFO to QUEUED) to setOf(ADMIN),
37:         (COMPLETED to IN_REVIEW) to setOf(ADMIN),
38:         (CANCELLED to QUEUED) to setOf(ADMIN),
39:     )
40: 
41:     /** Для этих переходов причина обязательна (её же требует CHECK в claim_status_history). */
42:     fun requiresReason(to: ClaimStatus, actor: ActorType) =
43:         actor == ADMIN || (to == CANCELLED && actor != CLIENT)
44: 
45:     fun check(from: ClaimStatus, to: ClaimStatus, actor: ActorType) {
46:         val actors = allowed[from to to] ?: throw IllegalTransitionException("Переход $from → $to не предусмотрен")
47:         if (actor !in actors) throw IllegalTransitionException("$actor не может выполнить переход $from → $to")
48:     }
49: }
````

## File: server/src/main/kotlin/ru/tinsurance/server/claims/ClaimUpdater.kt
````kotlin
 1: package ru.tinsurance.server.claims
 2: 
 3: import kotlinx.serialization.json.JsonArray
 4: import kotlinx.serialization.json.JsonNull
 5: import kotlinx.serialization.json.JsonObject
 6: import kotlinx.serialization.json.buildJsonObject
 7: import kotlinx.serialization.json.put
 8: import org.jetbrains.exposed.v1.core.ResultRow
 9: import ru.tinsurance.api.ClaimField
10: import ru.tinsurance.api.ClaimStatus
11: import ru.tinsurance.server.common.ConflictException
12: import ru.tinsurance.server.common.iso
13: import ru.tinsurance.server.db.Claims
14: import java.time.OffsetDateTime
15: 
16: /**
17:  * Изменение обращения клиентом. В черновике — любые поля; после запроса уточнений — только запрошенные,
18:  * и каждое изменение пишется в журнал со старым и новым значением. Вызывается внутри транзакции.
19:  */
20: object ClaimUpdater {
21: 
22:     fun update(clientId: Long, claimId: Long, input: ClaimInput) {
23:         val claim = ClaimRepository.findOwned(clientId, claimId, forUpdate = true)
24:         val status = claim[Claims.status]
25:         if (status != ClaimStatus.DRAFT && status != ClaimStatus.NEEDS_INFO) {
26:             throw ConflictException("После отправки обращение можно только дополнить по запросу")
27:         }
28:         ClaimInputValidator.checkReferences(clientId, input)
29: 
30:         val newValues = input.changes()
31:         if (newValues.isEmpty()) return
32:         if (status == ClaimStatus.NEEDS_INFO) checkRequested(claimId, newValues.keys)
33: 
34:         val mergedDetails = input.details?.let { JsonObject(claim[Claims.eventDetails] + it) }
35:         mergedDetails?.let { ClaimInputValidator.validateDetails(input.eventType ?: claim[Claims.eventType], it) }
36:         val oldValues = oldValues(claim, newValues.keys)
37: 
38:         ClaimRepository.update(claimId, input, mergedDetails)
39:         input.participants?.let { ParticipantRepository.replace(claimId, it) }
40:         AuditWriter.record(
41:             claimId, AuditEntity.CLAIM, claimId, "UPDATE", Actor.client(clientId),
42:             newValue = newValues, oldValue = oldValues,
43:             comment = if (status == ClaimStatus.NEEDS_INFO) "Уточнение по запросу" else null,
44:             at = OffsetDateTime.now(),
45:         )
46:     }
47: 
48:     private fun checkRequested(claimId: Long, changed: Set<String>) {
49:         val requested = InfoRequestRepository.requestedFields(claimId)
50:         val notRequested = changed - requested
51:         if (notRequested.isNotEmpty()) {
52:             throw ConflictException(
53:                 "После отправки можно изменить только запрошенные поля" +
54:                     (if (requested.isEmpty()) "" else ": ${requested.joinToString()}") +
55:                     ". Не запрошены: ${notRequested.joinToString()}"
56:             )
57:         }
58:     }
59: 
60:     private fun oldValues(claim: ResultRow, keys: Set<String>) = buildJsonObject {
61:         keys.forEach { key ->
62:             when (key) {
63:                 ClaimField.POLICY.apiName -> put(key, claim[Claims.policyId])
64:                 ClaimField.EVENT_TYPE.apiName -> put(key, claim[Claims.eventType])
65:                 ClaimField.EVENT_AT.apiName -> put(key, claim[Claims.eventAt]?.iso())
66:                 ClaimField.EVENT_LOCATION.apiName -> put(key, claim[Claims.eventLocation])
67:                 ClaimField.DESCRIPTION.apiName -> put(key, claim[Claims.description])
68:                 ClaimField.CONTACT_PHONE.apiName -> put(key, claim[Claims.contactPhone])
69:                 ClaimField.PARTICIPANTS -> put(key, JsonArray(ParticipantRepository.list(claim[Claims.id]).map { p ->
70:                     buildJsonObject { put("role", p.role); put("fullName", p.fullName) }
71:                 }))
72:                 else -> put(key, claim[Claims.eventDetails][key] ?: JsonNull)
73:             }
74:         }
75:     }
76: }
````

## File: server/src/main/kotlin/ru/tinsurance/server/claims/CompletenessChecker.kt
````kotlin
 1: package ru.tinsurance.server.claims
 2: 
 3: import kotlinx.serialization.json.JsonNull
 4: import kotlinx.serialization.json.JsonObject
 5: import kotlinx.serialization.json.JsonPrimitive
 6: import org.jetbrains.exposed.v1.core.ResultRow
 7: import ru.tinsurance.api.ClaimField
 8: import ru.tinsurance.api.FieldKind
 9: import ru.tinsurance.api.MaterialIssue
10: import ru.tinsurance.api.RejectionReason
11: import ru.tinsurance.server.analysis.QualityHints
12: import ru.tinsurance.server.db.Claims
13: import ru.tinsurance.server.files.FileRepository
14: import ru.tinsurance.server.files.hint
15: 
16: /** Чего не хватает обращению. Учитываются только принятые файлы. Вызывается внутри транзакции. */
17: object CompletenessChecker {
18: 
19:     fun check(claim: ResultRow): CompletenessResult {
20:         val missingFields = missingCoreFields(claim)
21:         val eventType = claim[Claims.eventType] ?: return CompletenessResult(missingFields, emptyList(), emptyList())
22:         val claimId = claim[Claims.id]
23: 
24:         ClaimRules.fields(eventType).filter { it.required && !isFilled(claim, it) }
25:             .forEach { missingFields += MissingField(it.code, it.title) }
26: 
27:         val documentRules = ClaimRules.documents(eventType)
28:         val accepted = FileRepository.acceptedCountByType(claimId)
29:         val missingDocuments = documentRules.mapNotNull { rule ->
30:             val have = accepted[rule.documentType] ?: 0
31:             if (have >= rule.minCount) null else MissingDocument(rule.documentType, rule.name, rule.minCount, have)
32:         }
33:         val problemFiles = problemFiles(claimId, documentRules.filter { r -> missingDocuments.any { it.documentType == r.documentType } })
34:         return CompletenessResult(missingFields, missingDocuments, problemFiles)
35:     }
36: 
37:     private fun missingCoreFields(claim: ResultRow): MutableList<MissingField> = buildList {
38:         if (claim[Claims.policyId] == null) add(ClaimField.POLICY.missing())
39:         if (claim[Claims.eventType] == null) add(ClaimField.EVENT_TYPE.missing())
40:         if (claim[Claims.eventAt] == null) add(ClaimField.EVENT_AT.missing())
41:     }.toMutableList()
42: 
43:     /** Отклонённые и не заменённые файлы недостающих типов — с подсказкой, что сделать. */
44:     private fun problemFiles(claimId: Long, rules: List<DocumentRule>): List<ProblemFile> {
45:         if (rules.isEmpty()) return emptyList()
46:         val rejected = FileRepository.rejectedNotReplaced(claimId, rules.map { it.documentType })
47:         val qualityIssues = QualityHints.issuesByFile(rejected.filter { it.reason == RejectionReason.LOW_QUALITY }.map { it.id })
48:         return rejected.map { file ->
49:             val rule = rules.first { it.documentType == file.documentType }
50:             val lowQuality = file.reason == RejectionReason.LOW_QUALITY
51:             ProblemFile(
52:                 fileId = file.id,
53:                 documentType = rule.documentType,
54:                 issue = if (lowQuality) MaterialIssue.LOW_QUALITY else MaterialIssue.INVALID_FORMAT,
55:                 reason = file.reason,
56:                 hint = if (lowQuality) QualityHints.forIssues(qualityIssues[file.id].orEmpty())
57:                 else "Загрузите ${formats(rule.allowedMimeTypes)} размером до ${rule.maxSizeBytes / (1024 * 1024)} МБ",
58:             )
59:         }
60:     }
61: 
62:     private fun isFilled(claim: ResultRow, rule: FieldRule): Boolean = when (rule.kind) {
63:         FieldKind.CORE -> when (rule.code) {
64:             ClaimField.EVENT_LOCATION.apiName -> !claim[Claims.eventLocation].isNullOrBlank()
65:             ClaimField.DESCRIPTION.apiName -> !claim[Claims.description].isNullOrBlank()
66:             ClaimField.CONTACT_PHONE.apiName -> !claim[Claims.contactPhone].isNullOrBlank()
67:             ClaimField.PARTICIPANTS -> ParticipantRepository.exists(claim[Claims.id])
68:             else -> error("event_type_fields: неизвестное CORE-поле '${rule.code}'")
69:         }
70:         FieldKind.DETAIL -> isDetailFilled(claim[Claims.eventDetails], rule.code)
71:     }
72: 
73:     private fun isDetailFilled(details: JsonObject, key: String): Boolean {
74:         val value = details[key] ?: return false
75:         return value !is JsonNull && !(value is JsonPrimitive && value.isString && value.content.isBlank())
76:     }
77: 
78:     private fun ClaimField.missing() = MissingField(apiName, title)
79: 
80:     private fun formats(mimeTypes: List<String>) = mimeTypes.joinToString(", ") { it.substringAfter('/').uppercase() }
81: }
````

## File: server/src/main/kotlin/ru/tinsurance/server/claims/CompletenessResult.kt
````kotlin
 1: package ru.tinsurance.server.claims
 2: 
 3: import ru.tinsurance.api.MaterialIssue
 4: import ru.tinsurance.api.RejectionReason
 5: import ru.tinsurance.api.mobile.CompletenessDto
 6: import ru.tinsurance.api.mobile.MissingDocumentDto
 7: import ru.tinsurance.api.mobile.MissingFieldDto
 8: import ru.tinsurance.api.mobile.ProblemFileDto
 9: 
10: data class MissingField(val code: String, val title: String)
11: 
12: data class MissingDocument(val documentType: String, val name: String, val required: Int, val uploaded: Int)
13: 
14: data class ProblemFile(val fileId: Long, val documentType: String, val issue: MaterialIssue, val reason: RejectionReason?, val hint: String)
15: 
16: data class CompletenessResult(
17:     val missingFields: List<MissingField>,
18:     val missingDocuments: List<MissingDocument>,
19:     /** Отклонённые файлы тех типов, которых не хватает: клиенту нужно их заменить. */
20:     val problemFiles: List<ProblemFile>,
21: ) {
22:     val complete get() = missingFields.isEmpty() && missingDocuments.isEmpty()
23:     val missingCoreFields get() = missingFields.filter { f -> CORE_FIELDS.any { it.apiName == f.code } }
24: 
25:     fun summary(): String = buildList {
26:         missingFields.forEach { add(it.title) }
27:         missingDocuments.forEach { add("${it.name} (${it.uploaded} из ${it.required})") }
28:     }.joinToString(", ")
29: 
30:     fun toDto() = CompletenessDto(
31:         complete = complete,
32:         missingFields = missingFields.map { MissingFieldDto(it.code, it.title) },
33:         missingDocuments = missingDocuments.map { MissingDocumentDto(it.documentType, it.name, it.required, it.uploaded) },
34:         problemFiles = problemFiles.map { ProblemFileDto(it.fileId, it.documentType, it.issue, it.reason) },
35:     )
36: }
````

## File: server/src/main/kotlin/ru/tinsurance/server/claims/DirectionRepository.kt
````kotlin
 1: package ru.tinsurance.server.claims
 2: 
 3: import org.jetbrains.exposed.v1.core.eq
 4: import org.jetbrains.exposed.v1.jdbc.selectAll
 5: import ru.tinsurance.api.operator.DirectionDto
 6: import ru.tinsurance.server.db.Directions
 7: 
 8: /** Направления обработки. Вызывается внутри транзакции. */
 9: object DirectionRepository {
10: 
11:     fun list(): List<DirectionDto> =
12:         Directions.selectAll().orderBy(Directions.code)
13:             .map { DirectionDto(it[Directions.code], it[Directions.name], it[Directions.description]) }
14: 
15:     fun exists(code: String): Boolean = !Directions.selectAll().where { Directions.code eq code }.empty()
16: }
````

## File: server/src/main/kotlin/ru/tinsurance/server/claims/InfoRequestRepository.kt
````kotlin
  1: package ru.tinsurance.server.claims
  2: 
  3: import org.jetbrains.exposed.v1.core.JoinType
  4: import org.jetbrains.exposed.v1.core.and
  5: import org.jetbrains.exposed.v1.core.eq
  6: import org.jetbrains.exposed.v1.core.inList
  7: import org.jetbrains.exposed.v1.jdbc.insert
  8: import org.jetbrains.exposed.v1.jdbc.select
  9: import org.jetbrains.exposed.v1.jdbc.selectAll
 10: import org.jetbrains.exposed.v1.jdbc.update
 11: import ru.tinsurance.api.ActorType
 12: import ru.tinsurance.api.InfoRequestDto
 13: import ru.tinsurance.api.InfoRequestItemDto
 14: import ru.tinsurance.api.InfoRequestStatus
 15: import ru.tinsurance.api.MaterialIssue
 16: import ru.tinsurance.server.common.iso
 17: import ru.tinsurance.server.db.DocumentTypes
 18: import ru.tinsurance.server.db.InfoRequestItems
 19: import ru.tinsurance.server.db.InfoRequests
 20: import java.time.OffsetDateTime
 21: 
 22: /** Запросы дополнительных материалов. Вызывается внутри транзакции. */
 23: object InfoRequestRepository {
 24: 
 25:     fun list(claimId: Long, onlyOpen: Boolean): List<InfoRequestDto> {
 26:         val requests = InfoRequests.selectAll()
 27:             .where {
 28:                 val byClaim = InfoRequests.claimId eq claimId
 29:                 if (onlyOpen) byClaim and (InfoRequests.status eq InfoRequestStatus.OPEN) else byClaim
 30:             }
 31:             .orderBy(InfoRequests.id)
 32:             .toList()
 33:         if (requests.isEmpty()) return emptyList()
 34: 
 35:         val items = itemsByRequest(requests.map { it[InfoRequests.id] })
 36:         return requests.map {
 37:             InfoRequestDto(
 38:                 id = it[InfoRequests.id],
 39:                 message = it[InfoRequests.message],
 40:                 status = it[InfoRequests.status],
 41:                 dueAt = it[InfoRequests.dueAt]?.iso(),
 42:                 createdAt = it[InfoRequests.createdAt].iso(),
 43:                 items = items[it[InfoRequests.id]].orEmpty(),
 44:             )
 45:         }
 46:     }
 47: 
 48:     /** Поля, которые клиенту разрешено изменить по открытому запросу. */
 49:     fun requestedFields(claimId: Long): Set<String> =
 50:         itemsWithRequest().select(InfoRequestItems.fieldName)
 51:             .where { isOpen(claimId) }
 52:             .mapNotNull { it[InfoRequestItems.fieldName] }.toSet()
 53: 
 54:     fun isFileRequested(claimId: Long, fileId: Long): Boolean =
 55:         itemsWithRequest().selectAll().where { isOpen(claimId) and (InfoRequestItems.fileId eq fileId) }.any()
 56: 
 57:     fun closeOpen(claimId: Long, status: InfoRequestStatus, at: OffsetDateTime) {
 58:         val open = InfoRequests.select(InfoRequests.id)
 59:             .where { isOpen(claimId) }
 60:             .singleOrNull()?.get(InfoRequests.id) ?: return
 61:         InfoRequests.update({ InfoRequests.id eq open }) {
 62:             it[InfoRequests.status] = status
 63:             it[closedAt] = at
 64:         }
 65:         if (status == InfoRequestStatus.FULFILLED) {
 66:             InfoRequestItems.update({ InfoRequestItems.requestId eq open }) { it[isFulfilled] = true }
 67:         }
 68:     }
 69: 
 70:     /** Запрос различает «нет файла», «файл отклонён», «плохое качество» и подсказывает, что сделать. */
 71:     fun createFromCompleteness(claimId: Long, result: CompletenessResult, dueDays: Long, at: OffsetDateTime) {
 72:         val requestId = InfoRequests.insert {
 73:             it[InfoRequests.claimId] = claimId
 74:             it[requestSource] = ActorType.SYSTEM
 75:             it[message] = "Для рассмотрения обращения не хватает материалов. Дополните их и отправьте обращение повторно."
 76:             it[status] = InfoRequestStatus.OPEN
 77:             it[dueAt] = at.plusDays(dueDays)
 78:             it[createdAt] = at
 79:         }[InfoRequests.id]
 80: 
 81:         result.missingDocuments.forEach { doc ->
 82:             val problems = result.problemFiles.filter { it.documentType == doc.documentType }
 83:             problems.forEach { file ->
 84:                 insertItem(requestId, documentType = doc.documentType, issue = file.issue, hint = file.hint,
 85:                     fileId = file.fileId, comment = "Файл не принят — замените его")
 86:             }
 87:             val stillMissing = doc.required - doc.uploaded - problems.size
 88:             if (stillMissing > 0) {
 89:                 insertItem(requestId, documentType = doc.documentType, minCount = stillMissing,
 90:                     comment = "Загружено ${doc.uploaded} из ${doc.required}")
 91:             }
 92:         }
 93:         result.missingFields.forEach { field ->
 94:             insertItem(requestId, fieldName = field.code, comment = "Заполните поле «${field.title}»")
 95:         }
 96:     }
 97: 
 98:     private fun itemsWithRequest() =
 99:         InfoRequestItems.join(InfoRequests, JoinType.INNER, InfoRequestItems.requestId, InfoRequests.id)
100: 
101:     private fun isOpen(claimId: Long) =
102:         (InfoRequests.claimId eq claimId) and (InfoRequests.status eq InfoRequestStatus.OPEN)
103: 
104:     private fun itemsByRequest(requestIds: List<Long>): Map<Long, List<InfoRequestItemDto>> =
105:         InfoRequestItems
106:             .join(DocumentTypes, JoinType.LEFT, InfoRequestItems.documentType, DocumentTypes.code)
107:             .selectAll()
108:             .where { InfoRequestItems.requestId inList requestIds }
109:             .orderBy(InfoRequestItems.id)
110:             .groupBy({ it[InfoRequestItems.requestId] }) {
111:                 InfoRequestItemDto(
112:                     documentType = it[InfoRequestItems.documentType],
113:                     documentTypeName = it.getOrNull(DocumentTypes.name),
114:                     fieldName = it[InfoRequestItems.fieldName],
115:                     minCount = it[InfoRequestItems.minCount].toInt(),
116:                     comment = it[InfoRequestItems.comment],
117:                     issue = it[InfoRequestItems.issue],
118:                     hint = it[InfoRequestItems.hint],
119:                     fileId = it[InfoRequestItems.fileId],
120:                     isFulfilled = it[InfoRequestItems.isFulfilled],
121:                 )
122:             }
123: 
124:     private fun insertItem(
125:         requestId: Long, documentType: String? = null, fieldName: String? = null, minCount: Int = 1,
126:         issue: MaterialIssue = MaterialIssue.MISSING, hint: String? = null, fileId: Long? = null, comment: String,
127:     ) {
128:         InfoRequestItems.insert {
129:             it[InfoRequestItems.requestId] = requestId
130:             it[InfoRequestItems.documentType] = documentType
131:             it[InfoRequestItems.fieldName] = fieldName
132:             it[InfoRequestItems.minCount] = minCount.toShort()
133:             it[InfoRequestItems.issue] = issue
134:             it[InfoRequestItems.hint] = hint
135:             it[InfoRequestItems.fileId] = fileId
136:             it[InfoRequestItems.comment] = comment
137:             it[isFulfilled] = false
138:         }
139:     }
140: }
````

## File: server/src/main/kotlin/ru/tinsurance/server/claims/ManualMaterialsChecker.kt
````kotlin
 1: package ru.tinsurance.server.claims
 2: 
 3: import kotlinx.serialization.json.*
 4: import org.jetbrains.exposed.v1.core.ResultRow
 5: import ru.tinsurance.api.*
 6: import ru.tinsurance.server.common.ConflictException
 7: import ru.tinsurance.server.db.*
 8: import ru.tinsurance.server.files.FileRepository
 9: import java.time.OffsetDateTime
10: 
11: object ManualMaterialsChecker {
12:     fun requireFulfilled(claimId: Long) {
13:         val missing = unfulfilled(claimId)
14:         if (missing.isNotEmpty()) throw ConflictException("Выполните запрос оператора: ${missing.joinToString("; ")}")
15:     }
16: 
17:     fun unfulfilled(claimId: Long): List<String> {
18:         val request = ManualMaterialsRepository.open(claimId) ?: return emptyList()
19:         val since = request[InfoRequests.createdAt]
20:         val items = ManualMaterialsRepository.items(request[InfoRequests.id])
21:         val files = FileRepository.rows(claimId)
22:         val replacements = items.mapNotNull { it[InfoRequestItems.fileId] }.associateWith { replacement(it, files) }
23:         val reserved = replacements.values.filterNotNull().toSet()
24:         val answered = answeredFields(claimId, since)
25:         return items.filterNot { item ->
26:             val field = item[InfoRequestItems.fieldName]
27:             val original = item[InfoRequestItems.fileId]
28:             when {
29:                 field != null -> field in answered
30:                 original != null -> replacements[original] != null
31:                 else -> files.values.count {
32:                     it[ClaimFiles.status] == FileStatus.ACCEPTED && it[ClaimFiles.documentType] == item[InfoRequestItems.documentType] &&
33:                         it[ClaimFiles.uploadedAt] >= since && it[ClaimFiles.id] !in reserved
34:                 } >= item[InfoRequestItems.minCount]
35:             }
36:         }.map { it[InfoRequestItems.comment] ?: "Дополните материалы" }
37:     }
38: 
39:     private fun replacement(original: Long, files: Map<Long, ResultRow>): Long? {
40:         var next = files[original]?.get(ClaimFiles.replacedByFileId)
41:         val seen = mutableSetOf<Long>()
42:         while (next != null && seen.add(next)) {
43:             val row = files[next] ?: return null
44:             if (row[ClaimFiles.status] == FileStatus.ACCEPTED) return next
45:             next = row[ClaimFiles.replacedByFileId]
46:         }
47:         return null
48:     }
49: 
50:     private fun answeredFields(claimId: Long, since: OffsetDateTime): Set<String> =
51:         ManualMaterialsRepository.latestFieldAnswers(claimId, since).filterValues { value ->
52:             value != JsonNull && !(value is JsonPrimitive && value.isString && value.content.isBlank()) &&
53:                 !(value is JsonArray && value.isEmpty())
54:         }.keys
55: }
````

## File: server/src/main/kotlin/ru/tinsurance/server/claims/ManualMaterialsRepository.kt
````kotlin
 1: package ru.tinsurance.server.claims
 2: 
 3: import kotlinx.serialization.json.JsonElement
 4: import kotlinx.serialization.json.JsonObject
 5: 
 6: import org.jetbrains.exposed.v1.core.*
 7: import org.jetbrains.exposed.v1.jdbc.*
 8: import ru.tinsurance.api.*
 9: import ru.tinsurance.api.operator.RequestMaterialsRequest
10: import ru.tinsurance.server.db.*
11: import java.time.OffsetDateTime
12: 
13: object ManualMaterialsRepository {
14:     fun open(claimId: Long): ResultRow? = InfoRequests.selectAll().where {
15:         (InfoRequests.claimId eq claimId) and (InfoRequests.status eq InfoRequestStatus.OPEN) and
16:             (InfoRequests.requestSource eq ActorType.OPERATOR)
17:     }.singleOrNull()
18: 
19:     fun create(claimId: Long, operatorId: Long, request: RequestMaterialsRequest, dueDays: Long, at: OffsetDateTime): Long {
20:         val id = InfoRequests.insert {
21:             it[InfoRequests.claimId] = claimId
22:             it[requestSource] = ActorType.OPERATOR
23:             it[requestedBy] = operatorId
24:             it[message] = request.message.trim()
25:             it[status] = InfoRequestStatus.OPEN
26:             it[dueAt] = at.plusDays(dueDays)
27:             it[createdAt] = at
28:         }[InfoRequests.id]
29:         request.items.forEach { item ->
30:             InfoRequestItems.insert {
31:                 it[requestId] = id
32:                 it[documentType] = item.documentType
33:                 it[fieldName] = item.fieldName
34:                 it[fileId] = item.fileId
35:                 it[minCount] = item.minCount.toShort()
36:                 it[comment] = item.comment.trim()
37:                 it[hint] = item.comment.trim()
38:                 it[issue] = MaterialIssue.MISSING
39:                 it[isFulfilled] = false
40:             }
41:         }
42:         return id
43:     }
44: 
45:     fun items(requestId: Long): List<ResultRow> = InfoRequestItems.selectAll()
46:         .where { InfoRequestItems.requestId eq requestId }.toList()
47: 
48:     fun latestFieldAnswers(claimId: Long, since: OffsetDateTime): Map<String, JsonElement> =
49:         AuditLog.selectAll().where {
50:             (AuditLog.claimId eq claimId) and (AuditLog.action eq "UPDATE") and
51:                 (AuditLog.actorType eq ActorType.CLIENT) and (AuditLog.createdAt greaterEq since)
52:         }.orderBy(AuditLog.id, SortOrder.DESC).flatMap { row ->
53:             (row[AuditLog.newValue] as? JsonObject).orEmpty().entries.map { it.key to it.value }
54:         }.groupBy({ it.first }, { it.second }).mapValues { it.value.first() }
55: 
56: }
````

## File: server/src/main/kotlin/ru/tinsurance/server/claims/ParticipantRepository.kt
````kotlin
 1: package ru.tinsurance.server.claims
 2: 
 3: import kotlinx.serialization.json.JsonObject
 4: import org.jetbrains.exposed.v1.core.eq
 5: import org.jetbrains.exposed.v1.jdbc.deleteWhere
 6: import org.jetbrains.exposed.v1.jdbc.insert
 7: import org.jetbrains.exposed.v1.jdbc.selectAll
 8: import ru.tinsurance.api.ParticipantDto
 9: import ru.tinsurance.api.ParticipantInput
10: import ru.tinsurance.server.common.normalizePhone
11: import ru.tinsurance.server.db.ClaimParticipants
12: 
13: object ParticipantRepository {
14: 
15:     fun list(claimId: Long): List<ParticipantDto> =
16:         ClaimParticipants.selectAll()
17:             .where { ClaimParticipants.claimId eq claimId }
18:             .orderBy(ClaimParticipants.id)
19:             .map {
20:                 ParticipantDto(
21:                     id = it[ClaimParticipants.id],
22:                     role = it[ClaimParticipants.role],
23:                     fullName = it[ClaimParticipants.fullName],
24:                     phone = it[ClaimParticipants.phone],
25:                     vehicle = it[ClaimParticipants.vehicle] as? JsonObject,
26:                     insurer = it[ClaimParticipants.insurer],
27:                     note = it[ClaimParticipants.note],
28:                 )
29:             }
30: 
31:     fun exists(claimId: Long): Boolean =
32:         ClaimParticipants.selectAll().where { ClaimParticipants.claimId eq claimId }.any()
33: 
34:     fun replace(claimId: Long, participants: List<ParticipantInput>) {
35:         ClaimParticipants.deleteWhere { ClaimParticipants.claimId eq claimId }
36:         participants.forEach { p ->
37:             ClaimParticipants.insert {
38:                 it[ClaimParticipants.claimId] = claimId
39:                 it[role] = p.role
40:                 it[fullName] = p.fullName.trim()
41:                 it[phone] = p.phone?.let(::normalizePhone)
42:                 it[vehicle] = p.vehicle
43:                 it[insurer] = p.insurer
44:                 it[note] = p.note
45:             }
46:         }
47:     }
48: }
````

## File: server/src/main/kotlin/ru/tinsurance/server/claims/PolicyRepository.kt
````kotlin
 1: package ru.tinsurance.server.claims
 2: 
 3: import org.jetbrains.exposed.v1.core.ResultRow
 4: import org.jetbrains.exposed.v1.core.SortOrder
 5: import org.jetbrains.exposed.v1.core.and
 6: import org.jetbrains.exposed.v1.core.eq
 7: import org.jetbrains.exposed.v1.core.greaterEq
 8: import org.jetbrains.exposed.v1.jdbc.selectAll
 9: import ru.tinsurance.api.PolicyDto
10: import ru.tinsurance.server.db.Policies
11: import java.time.LocalDate
12: 
13: /** Вызывается внутри транзакции. */
14: object PolicyRepository {
15: 
16:     data class Period(val number: String, val validFrom: LocalDate, val validTo: LocalDate)
17: 
18:     fun active(clientId: Long): List<PolicyDto> =
19:         Policies.selectAll()
20:             .where { (Policies.clientId eq clientId) and (Policies.validTo greaterEq LocalDate.now()) }
21:             .orderBy(Policies.validTo, SortOrder.DESC)
22:             .map { it.toPolicyDto() }
23: 
24:     fun find(id: Long): PolicyDto? = Policies.selectAll().where { Policies.id eq id }.singleOrNull()?.toPolicyDto()
25: 
26:     fun get(id: Long): Period = Policies.selectAll().where { Policies.id eq id }.single()
27:         .let { Period(it[Policies.policyNumber], it[Policies.validFrom], it[Policies.validTo]) }
28: 
29:     fun isOwnedBy(id: Long, clientId: Long): Boolean =
30:         Policies.selectAll().where { (Policies.id eq id) and (Policies.clientId eq clientId) }.any()
31: 
32:     private fun ResultRow.toPolicyDto() = PolicyDto(
33:         id = this[Policies.id],
34:         policyNumber = this[Policies.policyNumber],
35:         product = this[Policies.product],
36:         insuredObject = this[Policies.insuredObject],
37:         validFrom = this[Policies.validFrom].toString(),
38:         validTo = this[Policies.validTo].toString(),
39:     )
40: }
````

## File: server/src/main/kotlin/ru/tinsurance/server/common/AppMode.kt
````kotlin
 1: package ru.tinsurance.server.common
 2: 
 3: import io.ktor.server.application.*
 4: import java.time.ZoneId
 5: 
 6: /**
 7:  * DEV — локальная разработка: случайный JWT-секрет и демо-учётки. Включается APP_MODE=dev
 8:  * или флагом -Dio.ktor.development=true (запуск из IntelliJ и ./gradlew :server:run).
 9:  * PROD — всё остальное: без JWT_SECRET сервер не стартует.
10:  */
11: enum class AppMode { DEV, PROD }
12: 
13: val Application.appMode: AppMode
14:     get() = when (environment.config.stringOrNull("app.mode")?.trim()?.lowercase()) {
15:         "dev" -> AppMode.DEV
16:         "prod" -> AppMode.PROD
17:         null -> if (developmentMode) AppMode.DEV else AppMode.PROD
18:         else -> error("APP_MODE: допустимо dev или prod")
19:     }
20: 
21: /** Пояс для фильтров «за день», если веб оператора не передал свой (?tz=). */
22: val Application.appTimeZone: ZoneId
23:     get() = environment.config.stringOrNull("app.timeZone")?.trim()
24:         ?.let { runCatching { ZoneId.of(it) }.getOrElse { _ -> error("APP_TIME_ZONE: неизвестный часовой пояс $it") } }
25:         ?: ZoneId.of("Europe/Moscow")
````

## File: server/src/main/kotlin/ru/tinsurance/server/common/Config.kt
````kotlin
 1: package ru.tinsurance.server.common
 2: 
 3: import io.ktor.server.config.*
 4: import java.time.Duration
 5: 
 6: /** Пустая строка (переменная окружения не задана) — то же, что отсутствие значения. */
 7: fun ApplicationConfig.stringOrNull(path: String): String? =
 8:     propertyOrNull(path)?.getString()?.takeIf { it.isNotBlank() }
 9: 
10: fun ApplicationConfig.string(path: String, default: String): String = stringOrNull(path) ?: default
11: 
12: fun ApplicationConfig.int(path: String, default: Int): Int = stringOrNull(path)?.toInt() ?: default
13: 
14: fun ApplicationConfig.long(path: String, default: Long): Long = stringOrNull(path)?.toLong() ?: default
15: 
16: fun ApplicationConfig.boolean(path: String, default: Boolean): Boolean = stringOrNull(path)?.toBoolean() ?: default
17: 
18: fun ApplicationConfig.float(path: String, default: Float): Float = stringOrNull(path)?.toFloat() ?: default
19: 
20: fun ApplicationConfig.seconds(path: String, default: Long): Duration = Duration.ofSeconds(long(path, default))
21: 
22: fun ApplicationConfig.minutes(path: String, default: Long): Duration = Duration.ofMinutes(long(path, default))
23: 
24: fun ApplicationConfig.days(path: String, default: Long): Duration = Duration.ofDays(long(path, default))
25: 
26: fun ApplicationConfig.millis(path: String, default: Long): Duration = Duration.ofMillis(long(path, default))
27: 
28: fun ApplicationConfig.list(path: String): List<String> = propertyOrNull(path)?.getList().orEmpty()
````

## File: server/src/main/kotlin/ru/tinsurance/server/common/Errors.kt
````kotlin
 1: package ru.tinsurance.server.common
 2: 
 3: import io.ktor.http.*
 4: 
 5: /** Ошибка, которая отдаётся клиенту как есть: статус, код и понятное сообщение. */
 6: open class ApiException(val status: HttpStatusCode, val code: String, message: String) : RuntimeException(message)
 7: 
 8: class NotFoundException(message: String = "Не найдено") : ApiException(HttpStatusCode.NotFound, "NOT_FOUND", message)
 9: class UnauthorizedException(message: String) : ApiException(HttpStatusCode.Unauthorized, "UNAUTHORIZED", message)
10: class ValidationException(message: String) : ApiException(HttpStatusCode.BadRequest, "VALIDATION_ERROR", message)
11: class ForbiddenException(message: String) : ApiException(HttpStatusCode.Forbidden, "FORBIDDEN", message)
12: class ConflictException(message: String) : ApiException(HttpStatusCode.Conflict, "CONFLICT", message)
````

## File: server/src/main/kotlin/ru/tinsurance/server/common/Formats.kt
````kotlin
 1: package ru.tinsurance.server.common
 2: 
 3: import java.time.LocalDate
 4: import java.time.OffsetDateTime
 5: import java.time.ZoneId
 6: import java.time.format.DateTimeFormatter
 7: import java.time.format.DateTimeParseException
 8: import kotlin.uuid.Uuid
 9: 
10: fun OffsetDateTime.iso(): String = format(DateTimeFormatter.ISO_OFFSET_DATE_TIME)
11: 
12: fun parseDateTime(value: String, field: String): OffsetDateTime = try {
13:     OffsetDateTime.parse(value)
14: } catch (e: DateTimeParseException) {
15:     throw ValidationException("Поле $field: ожидается дата в формате ISO-8601, например 2026-10-10T12:00:00+07:00")
16: }
17: 
18: fun parseDate(value: String, field: String): LocalDate =
19:     runCatching { LocalDate.parse(value) }.getOrElse { throw ValidationException("$field: ожидается дата ГГГГ-ММ-ДД") }
20: 
21: fun parseZone(value: String, field: String): ZoneId =
22:     runCatching { ZoneId.of(value) }.getOrElse { throw ValidationException("$field: ожидается часовой пояс, например Europe/Moscow") }
23: 
24: fun parseRequestId(value: String?): Uuid? = value?.takeIf { it.isNotBlank() }?.let {
25:     runCatching { Uuid.parse(it) }.getOrElse { throw ValidationException("clientRequestId должен быть UUID") }
26: }
27: 
28: /** «8 900 …» и «+7 (900) …» — один номер: +7XXXXXXXXXX. */
29: fun normalizePhone(raw: String): String {
30:     val digits = raw.filter { it.isDigit() }
31:     return when {
32:         digits.length == 11 && digits.startsWith("8") -> "+7" + digits.drop(1)
33:         digits.length == 10 -> "+7$digits"
34:         else -> "+$digits"
35:     }
36: }
37: 
38: /** Шаблон LIKE «содержит» без подстановочных символов из пользовательского ввода. */
39: fun containsPattern(query: String): String =
40:     "%" + query.lowercase().replace("\\", "\\\\").replace("%", "\\%").replace("_", "\\_") + "%"
````

## File: server/src/main/kotlin/ru/tinsurance/server/common/Routing.kt
````kotlin
1: package ru.tinsurance.server.common
2: 
3: import io.ktor.server.routing.*
4: 
5: fun RoutingCall.longParam(name: String): Long =
6:     parameters[name]?.toLongOrNull() ?: throw NotFoundException()
````

## File: server/src/main/kotlin/ru/tinsurance/server/common/Transactions.kt
````kotlin
 1: package ru.tinsurance.server.common
 2: 
 3: import kotlinx.coroutines.Dispatchers
 4: import kotlinx.coroutines.withContext
 5: import org.jetbrains.exposed.v1.jdbc.Database
 6: import org.jetbrains.exposed.v1.jdbc.JdbcTransaction
 7: import org.jetbrains.exposed.v1.jdbc.transactions.transaction
 8: 
 9: /** JDBC блокирующий — транзакция выполняется вне потоков обработки запросов. */
10: suspend fun <T> Database.tx(block: JdbcTransaction.() -> T): T =
11:     withContext(Dispatchers.IO) { transaction(this@tx) { block() } }
````

## File: server/src/main/kotlin/ru/tinsurance/server/dashboard/DashboardConfig.kt
````kotlin
 1: package ru.tinsurance.server.dashboard
 2: 
 3: import io.ktor.server.config.ApplicationConfig
 4: import ru.tinsurance.server.common.int
 5: 
 6: data class DashboardConfig(val queuedThreshold: Int, val overdueThreshold: Int) {
 7:     init {
 8:         require(queuedThreshold > 0 && overdueThreshold > 0) { "Dashboard thresholds must be positive" }
 9:     }
10: 
11:     companion object {
12:         fun from(config: ApplicationConfig) = DashboardConfig(
13:             config.int("dashboard.queuedThreshold", 20), config.int("dashboard.overdueThreshold", 5),
14:         )
15:     }
16: }
````

## File: server/src/main/kotlin/ru/tinsurance/server/dashboard/DashboardQueries.kt
````kotlin
 1: package ru.tinsurance.server.dashboard
 2: 
 3: import org.jetbrains.exposed.v1.core.statements.StatementType
 4: import org.jetbrains.exposed.v1.jdbc.JdbcTransaction
 5: import org.jetbrains.exposed.v1.jdbc.selectAll
 6: import ru.tinsurance.api.operator.ProcessingMetricsDto
 7: import ru.tinsurance.api.operator.QueueLoadDto
 8: import ru.tinsurance.server.db.QueueLoadView as Q
 9: 
10: object DashboardQueries {
11:     fun queues(): List<QueueLoadDto> = Q.selectAll().orderBy(Q.directionCode).map {
12:         QueueLoadDto(it[Q.directionCode], it[Q.queued], it[Q.queuedUrgent], it[Q.overdue], it[Q.oldestQueuedAt]?.toString())
13:     }
14: 
15:     fun metrics(tx: JdbcTransaction): ProcessingMetricsDto = tx.exec("""
16:         with history as (
17:             select h.claim_id,
18:                    min(h.created_at) filter (where h.to_status = 'ASSIGNED' and h.created_at >= c.submitted_at) as first_assigned,
19:                    bool_or(h.to_status = 'NEEDS_INFO') as needed_info
20:             from claim_status_history h join claims c on c.id = h.claim_id
21:             where c.submitted_at is not null
22:             group by h.claim_id
23:         )
24:         select count(*) as submitted,
25:                count(h.first_assigned) as assigned_samples,
26:                avg(extract(epoch from h.first_assigned - c.submitted_at))::double precision as assignment_seconds,
27:                count(*) filter (where c.status = 'COMPLETED' and c.closed_at >= c.submitted_at) as completed_samples,
28:                avg(extract(epoch from c.closed_at - c.submitted_at)) filter
29:                    (where c.status = 'COMPLETED' and c.closed_at >= c.submitted_at)::double precision as completion_seconds,
30:                count(*) filter (where h.needed_info) as needs_info
31:         from claims c left join history h on h.claim_id = c.id
32:         where c.submitted_at is not null
33:     """.trimIndent(), explicitStatementType = StatementType.SELECT) { rs ->
34:         check(rs.next())
35:         val submitted = rs.getLong("submitted")
36:         val needsInfo = rs.getLong("needs_info")
37:         ProcessingMetricsDto(submitted, rs.getLong("assigned_samples"),
38:             rs.getObject("assignment_seconds")?.let { (it as Number).toDouble() },
39:             rs.getLong("completed_samples"), rs.getObject("completion_seconds")?.let { (it as Number).toDouble() },
40:             needsInfo, if (submitted == 0L) null else needsInfo.toDouble() / submitted)
41:     }!!
42: }
````

## File: server/src/main/kotlin/ru/tinsurance/server/dashboard/DashboardRoutes.kt
````kotlin
 1: package ru.tinsurance.server.dashboard
 2: 
 3: import io.ktor.server.auth.authenticate
 4: import io.ktor.server.response.respond
 5: import io.ktor.server.routing.*
 6: import ru.tinsurance.api.OperatorApi
 7: import ru.tinsurance.server.auth.AUTH_OPERATOR
 8: import ru.tinsurance.server.auth.actor
 9: import ru.tinsurance.server.auth.user
10: 
11: fun Route.dashboardRoutes(service: DashboardService) {
12:     authenticate(AUTH_OPERATOR) {
13:         get(OperatorApi.DASHBOARD) { call.respond(service.get(call.user.actor)) }
14:     }
15: }
````

## File: server/src/main/kotlin/ru/tinsurance/server/dashboard/DashboardRules.kt
````kotlin
 1: package ru.tinsurance.server.dashboard
 2: 
 3: import ru.tinsurance.api.OperatorAvailability
 4: import ru.tinsurance.api.operator.*
 5: 
 6: object DashboardRules {
 7:     fun queues(rows: List<QueueLoadDto>, config: DashboardConfig) = rows.map {
 8:         it.copy(overloadWarning = it.queued >= config.queuedThreshold || it.overdue >= config.overdueThreshold)
 9:     }
10: 
11:     fun recommendations(queues: List<QueueLoadDto>, operators: List<OperatorDto>): List<DashboardRecommendation> = buildList {
12:         for (queue in queues.filter { it.overloadWarning }) {
13:             if (queue.overdue > 0) add(DashboardRecommendation("REVIEW_OVERDUE", queue.directionCode,
14:                 "Проверьте просроченные обращения направления ${queue.directionCode}: ${queue.overdue}"))
15:             val available = operators.any {
16:                 it.availability == OperatorAvailability.ONLINE && queue.directionCode in it.directions && it.activeClaims < it.maxActiveClaims
17:             }
18:             add(if (available) DashboardRecommendation("ASSIGN_AVAILABLE", queue.directionCode,
19:                 "В направлении ${queue.directionCode} есть операторы на смене со свободными местами — проверьте назначение")
20:             else DashboardRecommendation("ADD_CAPACITY", queue.directionCode,
21:                 "В направлении ${queue.directionCode} нет свободных операторов на смене — подключите специалиста этого направления"))
22:         }
23:     }
24: }
````

## File: server/src/main/kotlin/ru/tinsurance/server/dashboard/DashboardService.kt
````kotlin
 1: package ru.tinsurance.server.dashboard
 2: 
 3: import org.jetbrains.exposed.v1.jdbc.Database
 4: import ru.tinsurance.api.ActorType
 5: import ru.tinsurance.api.operator.DashboardDto
 6: import ru.tinsurance.server.assignment.OperatorRepository
 7: import ru.tinsurance.server.claims.Actor
 8: import ru.tinsurance.server.common.ForbiddenException
 9: import ru.tinsurance.server.common.tx
10: import java.time.OffsetDateTime
11: 
12: class DashboardService(private val db: Database, private val operators: OperatorRepository, private val config: DashboardConfig) {
13:     suspend fun get(actor: Actor): DashboardDto {
14:         if (actor.type != ActorType.ADMIN) throw ForbiddenException("Dashboard доступен только администратору")
15:         return db.tx {
16:             exec("SET TRANSACTION ISOLATION LEVEL REPEATABLE READ, READ ONLY")
17:             val queues = DashboardRules.queues(DashboardQueries.queues(), config)
18:             val staff = operators.list()
19:             DashboardDto(OffsetDateTime.now().toString(), queues, staff, DashboardQueries.metrics(this),
20:                 queues.any { it.overloadWarning }, DashboardRules.recommendations(queues, staff),
21:                 config.queuedThreshold, config.overdueThreshold)
22:         }
23:     }
24: }
````

## File: server/src/main/kotlin/ru/tinsurance/server/db/ClaimTables.kt
````kotlin
  1: package ru.tinsurance.server.db
  2: 
  3: import kotlinx.serialization.json.JsonObject
  4: import org.jetbrains.exposed.v1.core.Table
  5: import org.jetbrains.exposed.v1.javatime.CurrentTimestampWithTimeZone
  6: import org.jetbrains.exposed.v1.javatime.timestampWithTimeZone
  7: import ru.tinsurance.api.*
  8: 
  9: object Claims : Table("claims") {
 10:     val id = long("id").autoIncrement()
 11:     val claimNumber = text("claim_number").databaseGenerated()
 12:     val clientId = long("client_id")
 13:     val policyId = long("policy_id").nullable()
 14:     val eventType = text("event_type").nullable()
 15:     val eventAt = timestampWithTimeZone("event_at").nullable()
 16:     val eventLocation = text("event_location").nullable()
 17:     val description = text("description").nullable()
 18:     val contactPhone = text("contact_phone").nullable()
 19:     val status = enumText<ClaimStatus>("status")
 20:     val directionCode = text("direction_code").nullable()
 21:     val priority = short("priority").nullable()
 22:     val requiresManualReview = bool("requires_manual_review")
 23:     val assignedOperatorId = long("assigned_operator_id").nullable()
 24:     val duplicateOfClaimId = long("duplicate_of_claim_id").nullable()
 25:     val clientRequestId = uuid("client_request_id").nullable()
 26:     val eventDetails = jsonbObject("event_details").default(JsonObject(emptyMap()))
 27:     val statusChangedAt = timestampWithTimeZone("status_changed_at").defaultExpression(CurrentTimestampWithTimeZone)
 28:     val submittedAt = timestampWithTimeZone("submitted_at").nullable()
 29:     val assignedAt = timestampWithTimeZone("assigned_at").nullable()
 30:     val closedAt = timestampWithTimeZone("closed_at").nullable()
 31:     val version = integer("version")
 32:     val createdAt = timestampWithTimeZone("created_at")
 33:     val updatedAt = timestampWithTimeZone("updated_at")
 34:     override val primaryKey = PrimaryKey(id)
 35: }
 36: 
 37: object ClaimParticipants : Table("claim_participants") {
 38:     val id = long("id").autoIncrement()
 39:     val claimId = long("claim_id")
 40:     val role = text("role")
 41:     val fullName = text("full_name")
 42:     val phone = text("phone").nullable()
 43:     val vehicle = jsonbElement("vehicle").nullable()
 44:     val insurer = text("insurer").nullable()
 45:     val note = text("note").nullable()
 46:     override val primaryKey = PrimaryKey(id)
 47: }
 48: 
 49: object ClaimStatusHistory : Table("claim_status_history") {
 50:     val id = long("id").autoIncrement()
 51:     val claimId = long("claim_id")
 52:     val fromStatus = enumText<ClaimStatus>("from_status").nullable()
 53:     val toStatus = enumText<ClaimStatus>("to_status")
 54:     val actorType = enumText<ActorType>("actor_type")
 55:     val actorId = long("actor_id").nullable()
 56:     val reason = text("reason").nullable()
 57:     val clientTitle = text("client_title").nullable()
 58:     val clientComment = text("client_comment").nullable()
 59:     val visibleToClient = bool("visible_to_client")
 60:     val createdAt = timestampWithTimeZone("created_at")
 61:     override val primaryKey = PrimaryKey(id)
 62: }
 63: 
 64: object ClaimDecisions : Table("claim_decisions") {
 65:     val id = long("id").autoIncrement()
 66:     val claimId = long("claim_id")
 67:     val kind = enumText<DecisionKind>("kind")
 68:     val decisionSource = enumText<DecisionSource>("source")
 69:     val action = enumText<DecisionAction>("action").default(DecisionAction.SET)
 70:     val value = jsonbElement("value")
 71:     val confidence = float("confidence").nullable()
 72:     val reason = text("reason").nullable()
 73:     val ruleVersion = text("rule_version").nullable()
 74:     val supersedesId = long("supersedes_id").nullable()
 75:     val isCurrent = bool("is_current")
 76:     val createdBy = long("created_by").nullable()
 77:     val createdAt = timestampWithTimeZone("created_at")
 78:     override val primaryKey = PrimaryKey(id)
 79: }
 80: 
 81: object ClaimComments : Table("claim_comments") {
 82:     val id = long("id").autoIncrement()
 83:     val claimId = long("claim_id")
 84:     val authorId = long("author_id")
 85:     val visibility = enumText<CommentVisibility>("visibility")
 86:     val body = text("body")
 87:     val createdAt = timestampWithTimeZone("created_at")
 88:     override val primaryKey = PrimaryKey(id)
 89: }
 90: 
 91: object InfoRequests : Table("info_requests") {
 92:     val id = long("id").autoIncrement()
 93:     val claimId = long("claim_id")
 94:     val requestSource = enumText<ActorType>("source")
 95:     val requestedBy = long("requested_by").nullable()
 96:     val message = text("message")
 97:     val status = enumText<InfoRequestStatus>("status")
 98:     val dueAt = timestampWithTimeZone("due_at").nullable()
 99:     val createdAt = timestampWithTimeZone("created_at")
100:     val closedAt = timestampWithTimeZone("closed_at").nullable()
101:     override val primaryKey = PrimaryKey(id)
102: }
103: 
104: object InfoRequestItems : Table("info_request_items") {
105:     val id = long("id").autoIncrement()
106:     val requestId = long("request_id")
107:     val documentType = text("document_type").nullable()
108:     val fieldName = text("field_name").nullable()
109:     val minCount = short("min_count")
110:     val comment = text("comment").nullable()
111:     val issue = enumText<MaterialIssue>("issue").default(MaterialIssue.MISSING)
112:     val hint = text("hint").nullable()
113:     val fileId = long("file_id").nullable()
114:     val isFulfilled = bool("is_fulfilled")
115:     override val primaryKey = PrimaryKey(id)
116: }
117: 
118: object AuditLog : Table("audit_log") {
119:     val id = long("id").autoIncrement()
120:     val claimId = long("claim_id").nullable()
121:     val entityType = text("entity_type")
122:     val entityId = long("entity_id").nullable()
123:     val action = text("action")
124:     val oldValue = jsonbElement("old_value").nullable()
125:     val newValue = jsonbElement("new_value").nullable()
126:     val actorType = enumText<ActorType>("actor_type")
127:     val actorId = long("actor_id").nullable()
128:     val comment = text("comment").nullable()
129:     val createdAt = timestampWithTimeZone("created_at")
130:     override val primaryKey = PrimaryKey(id)
131: }
````

## File: server/src/main/kotlin/ru/tinsurance/server/db/Columns.kt
````kotlin
 1: package ru.tinsurance.server.db
 2: 
 3: import kotlinx.serialization.json.Json
 4: import kotlinx.serialization.json.JsonElement
 5: import kotlinx.serialization.json.JsonObject
 6: import org.jetbrains.exposed.v1.core.Column
 7: import org.jetbrains.exposed.v1.core.Table
 8: import org.jetbrains.exposed.v1.core.TextColumnType
 9: import org.jetbrains.exposed.v1.json.jsonb
10: 
11: // Схемой управляет Flyway (resources/db/migration); описания таблиц должны совпадать с миграциями.
12: 
13: private val dbJson = Json { ignoreUnknownKeys = true }
14: 
15: internal fun Table.jsonbElement(name: String): Column<JsonElement> = jsonb(name, dbJson, JsonElement.serializer())
16: 
17: internal fun Table.jsonbObject(name: String): Column<JsonObject> = jsonb(name, dbJson, JsonObject.serializer())
18: 
19: internal fun Table.textArray(name: String): Column<List<String>> = array(name, TextColumnType())
20: 
21: internal inline fun <reified T : Enum<T>> Table.enumText(name: String): Column<T> = enumerationByName<T>(name, 64)
````

## File: server/src/main/kotlin/ru/tinsurance/server/db/DashboardViews.kt
````kotlin
 1: package ru.tinsurance.server.db
 2: 
 3: import org.jetbrains.exposed.v1.core.Table
 4: import org.jetbrains.exposed.v1.javatime.timestampWithTimeZone
 5: 
 6: object QueueLoadView : Table("queue_load") {
 7:     val directionCode = text("direction_code")
 8:     val queued = long("queued")
 9:     val queuedUrgent = long("queued_urgent")
10:     val overdue = long("overdue")
11:     val oldestQueuedAt = timestampWithTimeZone("oldest_queued_at").nullable()
12: }
````

## File: server/src/main/kotlin/ru/tinsurance/server/db/Database.kt
````kotlin
 1: package ru.tinsurance.server.db
 2: 
 3: import com.zaxxer.hikari.HikariConfig
 4: import com.zaxxer.hikari.HikariDataSource
 5: import io.ktor.server.application.*
 6: import io.ktor.server.config.*
 7: import org.flywaydb.core.Flyway
 8: import org.jetbrains.exposed.v1.jdbc.Database
 9: import ru.tinsurance.server.common.int
10: 
11: data class DatabaseConfig(
12:     val url: String,
13:     val user: String,
14:     val password: String,
15:     val maxPoolSize: Int,
16: ) {
17:     companion object {
18:         fun from(config: ApplicationConfig) = DatabaseConfig(
19:             url = config.property("db.url").getString(),
20:             user = config.property("db.user").getString(),
21:             password = config.property("db.password").getString(),
22:             maxPoolSize = config.int("db.maxPoolSize", 10),
23:         )
24:     }
25: }
26: 
27: /** Пул соединений → миграции Flyway (resources/db/migration) → подключение Exposed. */
28: fun Application.configureDatabase(config: DatabaseConfig): Database {
29:     val dataSource = HikariDataSource(
30:         HikariConfig().apply {
31:             jdbcUrl = config.url
32:             username = config.user
33:             password = config.password
34:             maximumPoolSize = config.maxPoolSize
35:             isAutoCommit = false
36:             transactionIsolation = "TRANSACTION_READ_COMMITTED"
37:             poolName = "tstrah-db"
38:         }
39:     )
40: 
41:     Flyway.configure()
42:         .dataSource(dataSource)
43:         .locations("classpath:db/migration")
44:         .load()
45:         .migrate()
46: 
47:     monitor.subscribe(ApplicationStopped) { dataSource.close() }
48: 
49:     return Database.connect(dataSource)
50: }
````

## File: server/src/main/kotlin/ru/tinsurance/server/db/FileTables.kt
````kotlin
 1: package ru.tinsurance.server.db
 2: 
 3: import org.jetbrains.exposed.v1.core.Table
 4: import org.jetbrains.exposed.v1.javatime.timestampWithTimeZone
 5: import ru.tinsurance.api.AnalysisStatus
 6: import ru.tinsurance.api.FileStatus
 7: import ru.tinsurance.api.RejectionReason
 8: 
 9: object ClaimFiles : Table("claim_files") {
10:     val id = long("id").autoIncrement()
11:     val claimId = long("claim_id")
12:     val documentType = text("document_type")
13:     val storageKey = text("storage_key")
14:     val originalName = text("original_name")
15:     val mimeType = text("mime_type")
16:     val sizeBytes = long("size_bytes")
17:     val sha256 = text("sha256")
18:     val phash = long("phash").nullable()
19:     val width = integer("width").nullable()
20:     val height = integer("height").nullable()
21:     val status = enumText<FileStatus>("status")
22:     val analysisStatus = enumText<AnalysisStatus>("analysis_status").default(AnalysisStatus.NOT_REQUIRED)
23:     val rejectionReason = enumText<RejectionReason>("rejection_reason").nullable()
24:     val duplicateOfFileId = long("duplicate_of_file_id").nullable()
25:     val replacedByFileId = long("replaced_by_file_id").nullable()
26:     val uploadedBy = long("uploaded_by")
27:     val clientRequestId = uuid("client_request_id").nullable()
28:     val uploadedAt = timestampWithTimeZone("uploaded_at")
29:     override val primaryKey = PrimaryKey(id)
30: }
31: 
32: object ImageAnalyses : Table("image_analyses") {
33:     val id = long("id").autoIncrement()
34:     val fileId = long("file_id")
35:     val modelVersion = text("model_version")
36:     val qualityOk = bool("quality_ok")
37:     val qualityScore = float("quality_score").nullable()
38:     val qualityIssues = textArray("quality_issues")
39:     val damageType = text("damage_type").nullable()
40:     val damageConfidence = float("damage_confidence").nullable()
41:     val damageDetected = bool("damage_detected").nullable()
42:     val carPart = text("car_part").nullable()
43:     val damageArea = jsonbElement("damage_area").nullable()
44:     val rawResult = jsonbElement("raw_result").nullable()
45:     val createdAt = timestampWithTimeZone("created_at")
46:     override val primaryKey = PrimaryKey(id)
47: }
````

## File: server/src/main/kotlin/ru/tinsurance/server/db/JobTables.kt
````kotlin
 1: package ru.tinsurance.server.db
 2: 
 3: import org.jetbrains.exposed.v1.core.Table
 4: import org.jetbrains.exposed.v1.javatime.timestampWithTimeZone
 5: 
 6: object BackgroundJobs : Table("background_jobs") {
 7:     val id = long("id").autoIncrement()
 8:     val type = text("type")
 9:     val payload = jsonbElement("payload")
10:     val dedupKey = text("dedup_key").nullable()
11:     val status = text("status")
12:     val attempts = integer("attempts")
13:     val maxAttempts = integer("max_attempts")
14:     val runAfter = timestampWithTimeZone("run_after")
15:     val lockedAt = timestampWithTimeZone("locked_at").nullable()
16:     val lockedBy = text("locked_by").nullable()
17:     val lastError = text("last_error").nullable()
18:     val createdAt = timestampWithTimeZone("created_at")
19:     val finishedAt = timestampWithTimeZone("finished_at").nullable()
20:     override val primaryKey = PrimaryKey(id)
21: }
````

## File: server/src/main/kotlin/ru/tinsurance/server/db/NotificationTables.kt
````kotlin
 1: package ru.tinsurance.server.db
 2: 
 3: import org.jetbrains.exposed.v1.core.Table
 4: import org.jetbrains.exposed.v1.javatime.timestampWithTimeZone
 5: 
 6: object Notifications : Table("notifications") {
 7:     val id = long("id").autoIncrement()
 8:     val userId = long("user_id")
 9:     val claimId = long("claim_id").nullable()
10:     val type = text("type")
11:     val title = text("title")
12:     val body = text("body")
13:     val channel = text("channel")
14:     val createdAt = timestampWithTimeZone("created_at")
15:     val sentAt = timestampWithTimeZone("sent_at").nullable()
16:     val readAt = timestampWithTimeZone("read_at").nullable()
17:     override val primaryKey = PrimaryKey(id)
18: }
````

## File: server/src/main/kotlin/ru/tinsurance/server/db/ReferenceTables.kt
````kotlin
 1: package ru.tinsurance.server.db
 2: 
 3: import org.jetbrains.exposed.v1.core.Table
 4: import ru.tinsurance.api.ClaimStatus
 5: import ru.tinsurance.api.FieldKind
 6: import ru.tinsurance.api.FieldValueType
 7: 
 8: object ClaimStatuses : Table("claim_statuses") {
 9:     val code = enumText<ClaimStatus>("code")
10:     val nameForClient = text("name_for_client")
11:     val isFinal = bool("is_final")
12:     val sortOrder = short("sort_order")
13:     val visibleToClient = bool("visible_to_client")
14:     val slaHours = integer("sla_hours").nullable()
15:     override val primaryKey = PrimaryKey(code)
16: }
17: 
18: object EventTypes : Table("event_types") {
19:     val code = text("code")
20:     val name = text("name")
21:     override val primaryKey = PrimaryKey(code)
22: }
23: 
24: object DocumentTypes : Table("document_types") {
25:     val code = text("code")
26:     val name = text("name")
27:     val isImage = bool("is_image")
28:     val allowedMimeTypes = textArray("allowed_mime_types")
29:     val maxSizeBytes = long("max_size_bytes")
30:     override val primaryKey = PrimaryKey(code)
31: }
32: 
33: /** CORE — колонки обращения, DETAIL — ключи в claims.event_details. */
34: object EventTypeFields : Table("event_type_fields") {
35:     val eventType = text("event_type")
36:     val fieldCode = text("field_code")
37:     val title = text("title")
38:     val kind = enumText<FieldKind>("kind")
39:     val valueType = enumText<FieldValueType>("value_type")
40:     val required = bool("required")
41:     val sortOrder = short("sort_order")
42:     override val primaryKey = PrimaryKey(eventType, fieldCode)
43: }
44: 
45: object Directions : Table("directions") {
46:     val code = text("code")
47:     val name = text("name")
48:     val description = text("description").nullable()
49:     override val primaryKey = PrimaryKey(code)
50: }
51: 
52: object RequiredDocuments : Table("required_documents") {
53:     val eventType = text("event_type")
54:     val documentType = text("document_type")
55:     val minCount = short("min_count")
56:     override val primaryKey = PrimaryKey(eventType, documentType)
57: }
````

## File: server/src/main/kotlin/ru/tinsurance/server/db/UserTables.kt
````kotlin
 1: package ru.tinsurance.server.db
 2: 
 3: import org.jetbrains.exposed.v1.core.Table
 4: import org.jetbrains.exposed.v1.javatime.date
 5: import org.jetbrains.exposed.v1.javatime.timestampWithTimeZone
 6: import ru.tinsurance.api.DevicePlatform
 7: import ru.tinsurance.api.OperatorAvailability
 8: import ru.tinsurance.api.Role
 9: 
10: object Users : Table("users") {
11:     val id = long("id").autoIncrement()
12:     val role = enumText<Role>("role")
13:     val fullName = text("full_name")
14:     val email = text("email").nullable()
15:     val phone = text("phone").nullable()
16:     val passwordHash = text("password_hash")
17:     val maxActiveClaims = short("max_active_claims").nullable()
18:     val isActive = bool("is_active")
19:     val availability = enumText<OperatorAvailability>("availability").nullable()
20:     val lastSeenAt = timestampWithTimeZone("last_seen_at").nullable()
21:     val createdAt = timestampWithTimeZone("created_at")
22:     override val primaryKey = PrimaryKey(id)
23: }
24: 
25: object OperatorDirections : Table("operator_directions") {
26:     val operatorId = long("operator_id")
27:     val directionCode = text("direction_code")
28:     override val primaryKey = PrimaryKey(operatorId, directionCode)
29: }
30: 
31: object Policies : Table("policies") {
32:     val id = long("id").autoIncrement()
33:     val policyNumber = text("policy_number")
34:     val clientId = long("client_id")
35:     val product = text("product")
36:     val insuredObject = jsonbObject("insured_object")
37:     val validFrom = date("valid_from")
38:     val validTo = date("valid_to")
39:     val createdAt = timestampWithTimeZone("created_at")
40:     override val primaryKey = PrimaryKey(id)
41: }
42: 
43: object UserDevices : Table("user_devices") {
44:     val id = long("id").autoIncrement()
45:     val userId = long("user_id")
46:     val platform = enumText<DevicePlatform>("platform")
47:     val installationId = text("installation_id")
48:     val pushToken = text("push_token").nullable()
49:     val appVersion = text("app_version").nullable()
50:     val osVersion = text("os_version").nullable()
51:     val isActive = bool("is_active")
52:     val createdAt = timestampWithTimeZone("created_at")
53:     val lastSeenAt = timestampWithTimeZone("last_seen_at")
54:     override val primaryKey = PrimaryKey(id)
55: }
56: 
57: object AuthSessions : Table("auth_sessions") {
58:     val id = long("id").autoIncrement()
59:     val userId = long("user_id")
60:     val clientType = text("client_type")
61:     val deviceId = long("device_id").nullable()
62:     val refreshTokenHash = text("refresh_token_hash")
63:     val userAgent = text("user_agent").nullable()
64:     val createdAt = timestampWithTimeZone("created_at")
65:     val lastUsedAt = timestampWithTimeZone("last_used_at")
66:     val expiresAt = timestampWithTimeZone("expires_at")
67:     val revokedAt = timestampWithTimeZone("revoked_at").nullable()
68:     override val primaryKey = PrimaryKey(id)
69: }
````

## File: server/src/main/kotlin/ru/tinsurance/server/db/Views.kt
````kotlin
 1: package ru.tinsurance.server.db
 2: 
 3: import org.jetbrains.exposed.v1.core.Table
 4: import org.jetbrains.exposed.v1.javatime.timestampWithTimeZone
 5: import ru.tinsurance.api.ClaimStatus
 6: 
 7: // Представления БД — только чтение.
 8: 
 9: object ClientClaimListView : Table("client_claim_list") {
10:     val id = long("id")
11:     val clientId = long("client_id")
12:     val claimNumber = text("claim_number")
13:     val status = enumText<ClaimStatus>("status")
14:     val statusTitle = text("status_title")
15:     val isFinal = bool("is_final")
16:     val eventTypeName = text("event_type_name").nullable()
17:     val eventAt = timestampWithTimeZone("event_at").nullable()
18:     val createdAt = timestampWithTimeZone("created_at")
19:     val updatedAt = timestampWithTimeZone("updated_at")
20:     val actionRequired = bool("action_required")
21:     val actionMessage = text("action_message").nullable()
22: }
23: 
24: object OperatorClaimListView : Table("operator_claim_list") {
25:     val id = long("id")
26:     val claimNumber = text("claim_number")
27:     val status = enumText<ClaimStatus>("status")
28:     val directionCode = text("direction_code").nullable()
29:     val directionName = text("direction_name").nullable()
30:     val priority = short("priority").nullable()
31:     val requiresManualReview = bool("requires_manual_review")
32:     val eventType = text("event_type").nullable()
33:     val eventTypeName = text("event_type_name").nullable()
34:     val clientId = long("client_id")
35:     val clientName = text("client_name")
36:     val policyNumber = text("policy_number").nullable()
37:     val assignedOperatorId = long("assigned_operator_id").nullable()
38:     val assignedOperatorName = text("assigned_operator_name").nullable()
39:     val submittedAt = timestampWithTimeZone("submitted_at").nullable()
40:     val createdAt = timestampWithTimeZone("created_at")
41:     val statusChangedAt = timestampWithTimeZone("status_changed_at")
42:     val dueAt = timestampWithTimeZone("due_at").nullable()
43:     val isOverdue = bool("is_overdue")
44:     val filesCount = long("files_count")
45:     val analysesPending = long("analyses_pending")
46:     val hasDuplicate = bool("has_duplicate")
47:     val updatedAt = timestampWithTimeZone("updated_at")
48: }
````

## File: server/src/main/kotlin/ru/tinsurance/server/demo/DemoData.kt
````kotlin
  1: package ru.tinsurance.server.demo
  2: 
  3: import ru.tinsurance.api.ClaimStatus
  4: import ru.tinsurance.api.ClaimStatus.*
  5: import ru.tinsurance.server.auth.PasswordHasher
  6: import ru.tinsurance.server.claims.Actor
  7: import ru.tinsurance.api.*
  8: import ru.tinsurance.server.claims.ClaimStatusService
  9: import ru.tinsurance.server.db.*
 10: import kotlinx.serialization.json.*
 11: import org.jetbrains.exposed.v1.core.*
 12: import org.jetbrains.exposed.v1.jdbc.*
 13: import org.jetbrains.exposed.v1.jdbc.transactions.transaction
 14: import org.slf4j.LoggerFactory
 15: import java.time.LocalDate
 16: import java.time.OffsetDateTime
 17: 
 18: /**
 19:  * Вымышленные данные для разработки и показа. Заполняются один раз, если таблица users пуста.
 20:  *
 21:  * Когда создаются (см. [DemoSettings]):
 22:  *   dev  — по умолчанию да, пароль всех учёток — DEV_DEMO_PASSWORD (только для локального запуска);
 23:  *   prod — только при DEMO_SEED=true и с паролем из DEMO_PASSWORD (не короче 10 символов, не dev-пароль).
 24:  *
 25:  * Тестовые учётные записи:
 26:  *   клиенты (мобильное приложение): +79000000001, +79000000002, +79000000003
 27:  *   сотрудники (веб):               operator1@tstrah.test, operator2@tstrah.test, admin@tstrah.test
 28:  */
 29: object DemoData {
 30:     /** Пароль демо-учёток в режиме dev. В prod не принимается. */
 31:     const val DEV_DEMO_PASSWORD = "demo12345"
 32: 
 33:     const val CLIENT_IVAN = "+79000000001"
 34:     const val CLIENT_ANNA = "+79000000002"
 35:     const val CLIENT_OLEG = "+79000000003"
 36:     const val OPERATOR_1 = "operator1@tstrah.test"
 37:     const val OPERATOR_2 = "operator2@tstrah.test"
 38:     const val ADMIN = "admin@tstrah.test"
 39: 
 40:     private val log = LoggerFactory.getLogger(DemoData::class.java)
 41: 
 42:     fun seedIfEmpty(db: Database, password: String) = transaction(db) {
 43:         if (Users.selectAll().limit(1).any()) return@transaction
 44:         Seeder(PasswordHasher.hash(password)).run()
 45:         log.info("Demo data created: 3 clients, 3 staff, 6 claims")
 46:     }
 47: 
 48:     private class Seeder(private val passwordHash: String) {
 49:         private val now = OffsetDateTime.now()
 50:         private var fileCounter = 0
 51: 
 52:         fun run() {
 53:             val ivan = client("Иван Петров", CLIENT_IVAN)
 54:             val anna = client("Анна Смирнова", CLIENT_ANNA)
 55:             val oleg = client("Олег Кузнецов", CLIENT_OLEG)
 56:             val op1 = staff(Role.OPERATOR, "Мария Иванова", OPERATOR_1, listOf("STANDARD"))
 57:             val op2 = staff(Role.OPERATOR, "Дмитрий Соколов", OPERATOR_2, listOf("STANDARD", "MANUAL_REVIEW"))
 58:             staff(Role.ADMIN, "Администратор", ADMIN, emptyList())
 59: 
 60:             val ivanPolicy = policy(ivan, "KASKO-2026-000101", "KASKO", "Lada", "Vesta", 2021)
 61:             val annaPolicy = policy(anna, "KASKO-2026-000102", "KASKO", "Kia", "Rio", 2019)
 62:             val olegPolicy = policy(oleg, "OSAGO-2026-000103", "OSAGO", "Hyundai", "Solaris", 2020)
 63: 
 64:             // 1. Черновик — клиент начал заполнять и не отправил
 65:             claim(ivan, ivanPolicy, "CAR_ACCIDENT", daysAgo = 0, location = null,
 66:                 description = "Задели во дворе, заполню позже", path = listOf())
 67: 
 68:             // 2. Неполный комплект: система вернула клиенту на дозагрузку
 69:             claim(ivan, ivanPolicy, "CAR_ACCIDENT", daysAgo = 2, location = "Новосибирск, ул. Ленина, 10",
 70:                 description = "Столкновение на перекрёстке, повреждён передний бампер",
 71:                 path = listOf(SUBMITTED, NEEDS_INFO),
 72:                 files = listOf("DAMAGE_PHOTO" to 3, "DRIVER_LICENSE" to 1),
 73:                 missing = listOf("ACCIDENT_NOTICE"),
 74:                 circumstances = "Второй автомобиль не уступил дорогу при повороте налево")
 75: 
 76:             // 3. Простой случай: стекло, высокая уверенность модели, в очереди «Стёкла»
 77:             claim(anna, annaPolicy, "CAR_GLASS", daysAgo = 1, location = "Трасса Р-254, 15 км",
 78:                 description = "Камень из-под колеса, трещина на лобовом стекле",
 79:                 path = listOf(SUBMITTED, IN_ANALYSIS, QUEUED),
 80:                 files = listOf("DAMAGE_PHOTO" to 2),
 81:                 routing = Routing("STANDARD", priority = 1, damage = "BROKEN_GLASS", confidence = 0.93f))
 82: 
 83:             // 4. Сомнительный: низкая уверенность модели, ручная проверка, SLA просрочен
 84:             claim(anna, annaPolicy, "CAR_ACCIDENT", daysAgo = 3, location = "Новосибирск, парковка ТЦ",
 85:                 description = "Обнаружила повреждение после парковки, второго участника нет",
 86:                 path = listOf(SUBMITTED, IN_ANALYSIS, QUEUED),
 87:                 files = listOf("DAMAGE_PHOTO" to 3, "ACCIDENT_NOTICE" to 1),
 88:                 routing = Routing("MANUAL_REVIEW", priority = 3, damage = "DENT", confidence = 0.48f, manual = true),
 89:                 circumstances = "Повреждение обнаружено после парковки, виновник неизвестен")
 90: 
 91:             // 5. В работе у оператора; оператор исправил направление системы
 92:             claim(oleg, olegPolicy, "CAR_ACCIDENT", daysAgo = 4, location = "Новосибирск, Красный проспект",
 93:                 description = "ДТП с двумя участниками, повреждены дверь и крыло",
 94:                 path = listOf(SUBMITTED, IN_ANALYSIS, QUEUED, ASSIGNED, IN_REVIEW),
 95:                 files = listOf("DAMAGE_PHOTO" to 4, "ACCIDENT_NOTICE" to 1),
 96:                 routing = Routing("STANDARD", priority = 1, damage = "DENT", confidence = 0.71f,
 97:                     priorityOverride = 2 to "Два участника и повреждения нескольких деталей"),
 98:                 circumstances = "Столкновение при перестроении, второй участник признал вину",
 99:                 operator = op2,
100:                 participant = true,
101:                 internalNote = "Запросить у второго участника номер полиса ОСАГО")
102: 
103:             // 6. Рассмотрение завершено
104:             claim(oleg, olegPolicy, "CAR_DAMAGE", daysAgo = 10, location = "Новосибирск, ул. Гоголя, 5",
105:                 description = "Повреждение крыши упавшей веткой",
106:                 path = listOf(SUBMITTED, IN_ANALYSIS, QUEUED, ASSIGNED, IN_REVIEW, COMPLETED),
107:                 files = listOf("DAMAGE_PHOTO" to 3),
108:                 routing = Routing("STANDARD", priority = 1, damage = "DENT", confidence = 0.88f),
109:                 circumstances = "Ветка упала на крышу во время сильного ветра",
110:                 operator = op1)
111:         }
112: 
113:         private fun client(name: String, phone: String) = Users.insert {
114:             it[role] = Role.CLIENT
115:             it[fullName] = name
116:             it[Users.phone] = phone
117:             it[passwordHash] = this@Seeder.passwordHash
118:             it[isActive] = true
119:             it[createdAt] = now.minusDays(30)
120:         }[Users.id]
121: 
122:         private fun staff(role: Role, name: String, email: String, directions: List<String>): Long {
123:             val id = Users.insert {
124:                 it[Users.role] = role
125:                 it[fullName] = name
126:                 it[Users.email] = email
127:                 it[passwordHash] = this@Seeder.passwordHash
128:                 it[maxActiveClaims] = if (role == Role.OPERATOR) 10 else null
129:                 it[availability] = OperatorAvailability.OFFLINE
130:                 it[isActive] = true
131:                 it[createdAt] = now.minusDays(30)
132:             }[Users.id]
133:             directions.forEach { code ->
134:                 OperatorDirections.insert {
135:                     it[operatorId] = id
136:                     it[directionCode] = code
137:                 }
138:             }
139:             return id
140:         }
141: 
142:         private fun policy(clientId: Long, number: String, product: String, make: String, model: String, year: Int) =
143:             Policies.insert {
144:                 it[Policies.clientId] = clientId
145:                 it[policyNumber] = number
146:                 it[Policies.product] = product
147:                 it[insuredObject] = buildJsonObject {
148:                     put("make", make)
149:                     put("model", model)
150:                     put("year", year)
151:                     put("vin", "XTA0000000DEMO${clientId.toString().padStart(3, '0')}")
152:                 }
153:                 it[validFrom] = LocalDate.now().minusMonths(6)
154:                 it[validTo] = LocalDate.now().plusMonths(6)
155:                 it[createdAt] = now.minusDays(30)
156:             }[Policies.id]
157: 
158:         data class Routing(
159:             val direction: String,
160:             val priority: Int,
161:             val damage: String,
162:             val confidence: Float,
163:             val manual: Boolean = false,
164:             /** исправление приоритета оператором: новое значение и причина */
165:             val priorityOverride: Pair<Int, String>? = null,
166:         )
167: 
168:         @Suppress("LongParameterList")
169:         private fun claim(
170:             clientId: Long,
171:             policyId: Long,
172:             eventType: String,
173:             daysAgo: Long,
174:             location: String?,
175:             description: String,
176:             path: List<ClaimStatus>,
177:             files: List<Pair<String, Int>> = emptyList(),
178:             missing: List<String> = emptyList(),
179:             routing: Routing? = null,
180:             operator: Long? = null,
181:             participant: Boolean = false,
182:             internalNote: String? = null,
183:             circumstances: String? = null,
184:         ) {
185:             val created = now.minusDays(daysAgo).minusHours(2)
186:             var at = created
187:             fun next(): OffsetDateTime { at = at.plusMinutes(20); return at }
188: 
189:             val claimId = Claims.insert {
190:                 it[Claims.clientId] = clientId
191:                 it[Claims.policyId] = policyId
192:                 it[Claims.eventType] = eventType
193:                 it[eventAt] = created.minusHours(3)
194:                 it[eventLocation] = location
195:                 it[Claims.description] = description
196:                 it[contactPhone] = Users.select(Users.phone).where { Users.id eq clientId }.single()[Users.phone]
197:                 it[eventDetails] = buildJsonObject { circumstances?.let { c -> put("circumstances", c) } }
198:                 it[status] = DRAFT
199:                 it[statusChangedAt] = created
200:                 it[requiresManualReview] = false
201:                 it[version] = 0
202:                 it[createdAt] = created
203:                 it[updatedAt] = created
204:             }[Claims.id]
205:             ClaimStatusService.recordCreated(claimId, Actor.client(clientId), created)
206: 
207:             files.forEach { (type, count) -> repeat(count) { file(claimId, clientId, type, created) } }
208: 
209:             if (eventType == "CAR_ACCIDENT") {
210:                 ClaimParticipants.insert {
211:                     it[ClaimParticipants.claimId] = claimId
212:                     it[role] = "APPLICANT_DRIVER"
213:                     it[fullName] = Users.select(Users.fullName).where { Users.id eq clientId }.single()[Users.fullName]
214:                 }
215:             }
216:             if (participant) {
217:                 ClaimParticipants.insert {
218:                     it[ClaimParticipants.claimId] = claimId
219:                     it[role] = "OTHER_DRIVER"
220:                     it[fullName] = "Сергей Волков"
221:                     it[phone] = "+79000000099"
222:                     it[vehicle] = buildJsonObject { put("make", "Toyota"); put("model", "Camry") }
223:                     it[insurer] = "Вымышленное страхование"
224:                 }
225:             }
226: 
227:             var current = DRAFT
228:             for (to in path) {
229:                 val t = next()
230:                 val actor = when (to) {
231:                     SUBMITTED -> Actor.client(clientId)
232:                     ASSIGNED, IN_REVIEW, COMPLETED -> Actor(ActorType.OPERATOR, operator)
233:                     else -> Actor.SYSTEM
234:                 }
235:                 if (to == ASSIGNED) {
236:                     Claims.update({ Claims.id eq claimId }) { it[assignedOperatorId] = operator }
237:                 }
238:                 if (to == QUEUED && routing != null) applyRouting(claimId, routing, t)
239:                 if (to == NEEDS_INFO) requestMissing(claimId, missing, t)
240: 
241:                 val reason = when (to) {
242:                     NEEDS_INFO -> "Не хватает документов"
243:                     COMPLETED -> "Материалы проверены, обращение передано на урегулирование"
244:                     else -> null
245:                 }
246:                 val clientComment = when (to) {
247:                     NEEDS_INFO -> reason
248:                     COMPLETED -> "Рассмотрение завершено, обращение передано на урегулирование"
249:                     else -> null
250:                 }
251:                 ClaimStatusService.transition(claimId, current, to, actor, reason, clientComment = clientComment, at = t)
252:                 current = to
253:             }
254: 
255:             routing?.priorityOverride?.let { (priority, reason) ->
256:                 overridePriority(claimId, priority, reason, operator!!, next())
257:             }
258:             internalNote?.let { note ->
259:                 ClaimComments.insert {
260:                     it[ClaimComments.claimId] = claimId
261:                     it[authorId] = operator!!
262:                     it[visibility] = CommentVisibility.INTERNAL
263:                     it[body] = note
264:                     it[createdAt] = next()
265:                 }
266:             }
267:             Claims.update({ Claims.id eq claimId }) { it[updatedAt] = at }
268:         }
269: 
270:         private fun file(claimId: Long, clientId: Long, type: String, created: OffsetDateTime) {
271:             val n = ++fileCounter
272:             val isPdf = type != "DAMAGE_PHOTO"
273:             ClaimFiles.insert {
274:                 it[ClaimFiles.claimId] = claimId
275:                 it[documentType] = type
276:                 it[storageKey] = "demo/claim-$claimId/file-$n.${if (isPdf) "pdf" else "jpg"}"
277:                 it[originalName] = if (isPdf) "${type.lowercase()}.pdf" else "IMG_$n.jpg"
278:                 it[mimeType] = if (isPdf) "application/pdf" else "image/jpeg"
279:                 it[sizeBytes] = 250_000L + n * 1_000
280:                 it[sha256] = "demo".padEnd(60, '0') + n.toString().padStart(4, '0')
281:                 it[status] = FileStatus.ACCEPTED
282:                 it[uploadedBy] = clientId
283:                 it[uploadedAt] = created.plusMinutes(5)
284:             }
285:         }
286: 
287:         private fun requestMissing(claimId: Long, missing: List<String>, at: OffsetDateTime) {
288:             val requestId = InfoRequests.insert {
289:                 it[InfoRequests.claimId] = claimId
290:                 it[requestSource] = ActorType.SYSTEM
291:                 it[message] = "Для рассмотрения обращения загрузите недостающие документы"
292:                 it[status] = InfoRequestStatus.OPEN
293:                 it[dueAt] = at.plusDays(7)
294:                 it[createdAt] = at
295:             }[InfoRequests.id]
296:             missing.forEach { type ->
297:                 InfoRequestItems.insert {
298:                     it[InfoRequestItems.requestId] = requestId
299:                     it[documentType] = type
300:                     it[minCount] = 1
301:                     it[isFulfilled] = false
302:                 }
303:             }
304:             decision(claimId, DecisionKind.COMPLETENESS, buildJsonObject {
305:                 put("complete", false)
306:                 putJsonArray("missingDocuments") { missing.forEach { add(buildJsonObject { put("documentType", it) }) } }
307:             }, null, "Не хватает: ${missing.joinToString()}", at)
308:         }
309: 
310:         private fun applyRouting(claimId: Long, r: Routing, at: OffsetDateTime) {
311:             decision(claimId, DecisionKind.COMPLETENESS, buildJsonObject { put("complete", true) }, null, "Комплект полный", at)
312:             decision(claimId, DecisionKind.DAMAGE, buildJsonObject { put("damageType", r.damage) }, r.confidence,
313:                 "Модель: ${r.damage} (${(r.confidence * 100).toInt()}%)", at)
314:             decision(claimId, DecisionKind.ROUTING, buildJsonObject { put("direction", r.direction) }, r.confidence,
315:                 if (r.manual) "Уверенность модели ниже порога 0.6 — ручная проверка" else "Тип события и вид повреждения", at)
316:             decision(claimId, DecisionKind.PRIORITY, buildJsonObject { put("priority", r.priority) }, null, "Правила срочности", at)
317:             Claims.update({ Claims.id eq claimId }) {
318:                 it[directionCode] = r.direction
319:                 it[priority] = r.priority.toShort()
320:                 it[requiresManualReview] = r.manual
321:             }
322:         }
323: 
324:         private fun overridePriority(claimId: Long, priority: Int, reason: String, operatorId: Long, at: OffsetDateTime) {
325:             val original = ClaimDecisions.selectAll()
326:                 .where { (ClaimDecisions.claimId eq claimId) and (ClaimDecisions.kind eq DecisionKind.PRIORITY) and (ClaimDecisions.isCurrent eq true) }
327:                 .single()[ClaimDecisions.id]
328:             ClaimDecisions.update({ ClaimDecisions.id eq original }) { it[isCurrent] = false }
329:             ClaimDecisions.insert {
330:                 it[ClaimDecisions.claimId] = claimId
331:                 it[kind] = DecisionKind.PRIORITY
332:                 it[decisionSource] = DecisionSource.OPERATOR
333:                 it[action] = DecisionAction.OVERRIDE
334:                 it[value] = buildJsonObject { put("priority", priority) }
335:                 it[ClaimDecisions.reason] = reason
336:                 it[supersedesId] = original
337:                 it[isCurrent] = true
338:                 it[createdBy] = operatorId
339:                 it[createdAt] = at
340:             }
341:             Claims.update({ Claims.id eq claimId }) { it[Claims.priority] = priority.toShort() }
342:         }
343: 
344:         private fun decision(claimId: Long, kind: DecisionKind, value: JsonObject, confidence: Float?, reason: String, at: OffsetDateTime) {
345:             ClaimDecisions.insert {
346:                 it[ClaimDecisions.claimId] = claimId
347:                 it[ClaimDecisions.kind] = kind
348:                 it[decisionSource] = DecisionSource.SYSTEM
349:                 it[ClaimDecisions.value] = value
350:                 it[ClaimDecisions.confidence] = confidence
351:                 it[ClaimDecisions.reason] = reason
352:                 it[ruleVersion] = "demo-1"
353:                 it[isCurrent] = true
354:                 it[createdAt] = at
355:             }
356:         }
357:     }
358: }
````

## File: server/src/main/kotlin/ru/tinsurance/server/demo/DemoSettings.kt
````kotlin
 1: package ru.tinsurance.server.demo
 2: 
 3: import io.ktor.server.config.*
 4: import ru.tinsurance.server.common.AppMode
 5: import ru.tinsurance.server.common.stringOrNull
 6: 
 7: /** Нужно ли создавать демо-данные и с каким паролем. null — не создавать. */
 8: object DemoSettings {
 9:     private const val MIN_PROD_PASSWORD_LENGTH = 10
10: 
11:     fun demoPassword(config: ApplicationConfig, mode: AppMode): String? {
12:         val dev = mode == AppMode.DEV
13:         val seed = config.stringOrNull("demo.seed")?.trim()?.toBoolean() ?: dev
14:         if (!seed) return null
15:         val password = config.stringOrNull("demo.password")
16:         if (dev) return password ?: DemoData.DEV_DEMO_PASSWORD
17:         require(password != null) { "DEMO_SEED=true в режиме prod требует DEMO_PASSWORD" }
18:         require(password.length >= MIN_PROD_PASSWORD_LENGTH && password != DemoData.DEV_DEMO_PASSWORD) {
19:             "DEMO_PASSWORD в режиме prod: не короче $MIN_PROD_PASSWORD_LENGTH символов и не dev-пароль"
20:         }
21:         return password
22:     }
23: }
````

## File: server/src/main/kotlin/ru/tinsurance/server/files/storage/FileStorageFactory.kt
````kotlin
 1: package ru.tinsurance.server.files.storage
 2: 
 3: import io.ktor.server.config.ApplicationConfig
 4: import ru.tinsurance.server.common.string
 5: import ru.tinsurance.server.files.FileStorage
 6: import ru.tinsurance.server.files.FilesConfig
 7: import ru.tinsurance.server.files.LocalFileStorage
 8: 
 9: object FileStorageFactory {
10:     fun create(config: ApplicationConfig, files: FilesConfig): FileStorage =
11:         when (config.string("storage.provider", "local")) {
12:             "local" -> LocalFileStorage(files.storageDir)
13:             "s3" -> S3FileStorage(S3Config.from(config))
14:             else -> error("STORAGE_PROVIDER: допустимо local или s3")
15:         }
16: }
````

## File: server/src/main/kotlin/ru/tinsurance/server/files/storage/S3ClientFactory.kt
````kotlin
 1: package ru.tinsurance.server.files.storage
 2: 
 3: import software.amazon.awssdk.auth.credentials.AwsBasicCredentials
 4: import software.amazon.awssdk.auth.credentials.StaticCredentialsProvider
 5: import software.amazon.awssdk.core.checksums.RequestChecksumCalculation
 6: import software.amazon.awssdk.core.checksums.ResponseChecksumValidation
 7: import software.amazon.awssdk.http.urlconnection.UrlConnectionHttpClient
 8: import software.amazon.awssdk.regions.Region
 9: import software.amazon.awssdk.services.s3.S3Client
10: 
11: internal object S3ClientFactory {
12:     fun create(config: S3Config): S3Client = S3Client.builder()
13:         .endpointOverride(config.endpoint)
14:         .region(Region.of(config.region))
15:         .credentialsProvider(StaticCredentialsProvider.create(AwsBasicCredentials.create(config.accessKey, config.secretKey)))
16:         .forcePathStyle(config.pathStyle)
17:         .requestChecksumCalculation(RequestChecksumCalculation.WHEN_REQUIRED)
18:         .responseChecksumValidation(ResponseChecksumValidation.WHEN_REQUIRED)
19:         .httpClientBuilder(UrlConnectionHttpClient.builder()
20:             .connectionTimeout(config.connectTimeout)
21:             .socketTimeout(config.timeout)
22:             .apply {
23:                 if (config.endpoint.isLoopback()) {
24:                     proxyConfiguration { it.useSystemPropertyValues(false).useEnvironmentVariablesValues(false) }
25:                 }
26:             })
27:         .overrideConfiguration { it.apiCallTimeout(config.timeout).apiCallAttemptTimeout(config.timeout) }
28:         .build()
29: }
````

## File: server/src/main/kotlin/ru/tinsurance/server/files/storage/S3Config.kt
````kotlin
 1: package ru.tinsurance.server.files.storage
 2: 
 3: import io.ktor.server.config.ApplicationConfig
 4: import ru.tinsurance.server.common.seconds
 5: import ru.tinsurance.server.common.string
 6: import ru.tinsurance.server.common.stringOrNull
 7: import java.net.URI
 8: import java.time.Duration
 9: 
10: class S3Config(
11:     val endpoint: URI,
12:     val region: String,
13:     val bucket: String,
14:     val accessKey: String,
15:     val secretKey: String,
16:     val pathStyle: Boolean = true,
17:     val timeout: Duration = Duration.ofSeconds(30),
18:     val connectTimeout: Duration = Duration.ofSeconds(5),
19: ) {
20:     init {
21:         require(endpoint.scheme in setOf("https", "http") && !endpoint.host.isNullOrBlank()) { "S3_ENDPOINT: нужен HTTP(S) адрес" }
22:         require(endpoint.userInfo == null && endpoint.query == null && endpoint.fragment == null && endpoint.path in setOf("", "/")) {
23:             "S3_ENDPOINT: укажите адрес сервиса без пути, параметров и учётных данных"
24:         }
25:         require(endpoint.scheme == "https" || endpoint.isLoopback()) {
26:             "S3_ENDPOINT: вне localhost обязателен HTTPS"
27:         }
28:         require(region.matches(Regex("[a-z0-9-]+"))) { "S3_REGION: недопустимое значение" }
29:         require(bucket.matches(Regex("[a-z0-9][a-z0-9.-]{1,61}[a-z0-9]")) && ".." !in bucket) { "S3_BUCKET: недопустимое имя" }
30:         require(accessKey.isNotBlank() && secretKey.isNotBlank()) { "Задайте S3_ACCESS_KEY_ID и S3_SECRET_ACCESS_KEY" }
31:         require(!timeout.isZero && !timeout.isNegative && timeout <= Duration.ofMinutes(2)) {
32:             "S3_TIMEOUT_SECONDS должен быть от 1 до 120"
33:         }
34:         require(!connectTimeout.isZero && !connectTimeout.isNegative) {
35:             "S3_CONNECT_TIMEOUT_SECONDS должен быть положительным"
36:         }
37:     }
38: 
39:     companion object {
40:         fun from(config: ApplicationConfig) = S3Config(
41:             endpoint = URI(required(config, "endpoint", "S3_ENDPOINT")),
42:             region = config.string("storage.s3.region", "ru-central-1"),
43:             bucket = required(config, "bucket", "S3_BUCKET"),
44:             accessKey = required(config, "accessKeyId", "S3_ACCESS_KEY_ID"),
45:             secretKey = required(config, "secretAccessKey", "S3_SECRET_ACCESS_KEY"),
46:             pathStyle = config.string("storage.s3.pathStyle", "true").toBooleanStrict(),
47:             timeout = config.seconds("storage.s3.timeoutSeconds", 30),
48:             connectTimeout = config.seconds("storage.s3.connectTimeoutSeconds", 5),
49:         )
50: 
51:         private fun required(config: ApplicationConfig, key: String, env: String): String =
52:             config.stringOrNull("storage.s3.$key") ?: error("Не задан $env для S3-хранилища")
53:     }
54: }
55: 
56: internal fun URI.isLoopback() = host in setOf("localhost", "127.0.0.1", "[::1]")
````

## File: server/src/main/kotlin/ru/tinsurance/server/files/storage/S3FileStorage.kt
````kotlin
 1: package ru.tinsurance.server.files.storage
 2: 
 3: import ru.tinsurance.server.files.FileStorage
 4: import ru.tinsurance.server.files.requireValidStorageKey
 5: import software.amazon.awssdk.core.exception.SdkException
 6: import software.amazon.awssdk.core.sync.RequestBody
 7: import software.amazon.awssdk.services.s3.S3Client
 8: import software.amazon.awssdk.services.s3.model.NoSuchKeyException
 9: import software.amazon.awssdk.services.s3.model.S3Exception
10: import java.io.IOException
11: import java.io.InputStream
12: import java.nio.file.NoSuchFileException
13: 
14: class S3FileStorage private constructor(private val client: S3Client, private val bucket: String) : FileStorage {
15:     constructor(config: S3Config) : this(S3ClientFactory.create(config), config.bucket)
16: 
17:     override fun put(key: String, content: ByteArray) = execute("PUT", key) {
18:         val body = RequestBody.fromContentProvider({ content.inputStream() }, content.size.toLong(), "application/octet-stream")
19:         client.putObject({ it.bucket(bucket).key(key) }, body)
20:         Unit
21:     }
22: 
23:     override fun open(key: String): InputStream = execute("GET", key) {
24:         try {
25:             client.getObject { it.bucket(bucket).key(key) }
26:         } catch (_: NoSuchKeyException) {
27:             throw NoSuchFileException(key)
28:         }
29:     }
30: 
31:     override fun delete(key: String) = execute("DELETE", key) {
32:         client.deleteObject { it.bucket(bucket).key(key) }
33:         Unit
34:     }
35: 
36:     override fun close() = client.close()
37: 
38:     private fun <T> execute(operation: String, key: String, action: () -> T): T {
39:         requireValidStorageKey(key)
40:         return try {
41:             action()
42:         } catch (e: S3Exception) {
43:             throw IOException("S3 $operation: HTTP ${e.statusCode()}")
44:         } catch (_: SdkException) {
45:             throw IOException("S3 $operation: не удалось выполнить запрос")
46:         }
47:     }
48: }
````

## File: server/src/main/kotlin/ru/tinsurance/server/files/DuplicateFinder.kt
````kotlin
 1: package ru.tinsurance.server.files
 2: 
 3: import org.jetbrains.exposed.v1.core.*
 4: import org.jetbrains.exposed.v1.jdbc.selectAll
 5: import ru.tinsurance.api.FileStatus
 6: import ru.tinsurance.server.db.ClaimFiles
 7: 
 8: data class FileMatch(val fileId: Long, val claimId: Long)
 9: 
10: /**
11:  * Тот же снимок в другом обращении — признак для ручной проверки. Сначала точная копия (SHA-256),
12:  * иначе похожая по перцептивному хэшу (пересжатая, уменьшенная). Вызывается внутри транзакции.
13:  */
14: class DuplicateFinder(private val phashMaxDistance: Int) {
15: 
16:     fun findElsewhere(claimId: Long, sha256: String, phash: Long?): FileMatch? {
17:         val otherClaims = (ClaimFiles.claimId neq claimId) and (ClaimFiles.status eq FileStatus.ACCEPTED)
18:         return first((ClaimFiles.sha256 eq sha256) and otherClaims)
19:             ?: phash?.let { first(ClaimFiles.phash.isNotNull() and HammingDistanceAtMost(ClaimFiles.phash, it, phashMaxDistance) and otherClaims) }
20:     }
21: 
22:     private fun first(condition: Op<Boolean>): FileMatch? =
23:         ClaimFiles.selectAll().where { condition }.orderBy(ClaimFiles.id).firstOrNull()
24:             ?.let { FileMatch(it[ClaimFiles.id], it[ClaimFiles.claimId]) }
25: }
26: 
27: /** bit_count(a xor b) <= maxBits. */
28: private class HammingDistanceAtMost(val column: Column<Long?>, val value: Long, val maxBits: Int) : Op<Boolean>() {
29:     override fun toQueryBuilder(queryBuilder: QueryBuilder) = queryBuilder {
30:         append("bit_count((", column, " # (", value.toString(), ")::bigint)::bit(64)) <= ", maxBits.toString())
31:     }
32: }
````

## File: server/src/main/kotlin/ru/tinsurance/server/files/FileAccessService.kt
````kotlin
 1: package ru.tinsurance.server.files
 2: 
 3: import org.jetbrains.exposed.v1.jdbc.Database
 4: import ru.tinsurance.api.FileStatus
 5: import ru.tinsurance.server.claims.ClaimRepository
 6: import ru.tinsurance.server.common.NotFoundException
 7: import ru.tinsurance.server.common.tx
 8: import ru.tinsurance.server.db.ClaimFiles
 9: 
10: /** Отдача содержимого файлов. */
11: class FileAccessService(private val db: Database, private val storage: FileStorage) {
12: 
13:     /** Клиенту — только своего обращения: принятые и отклонённые анализом (видно, какой снимок переснять). */
14:     suspend fun openForClient(clientId: Long, claimId: Long, fileId: Long): StoredFile = db.tx {
15:         if (!ClaimRepository.isOwnedBy(claimId, clientId)) throw NotFoundException("Файл не найден")
16:         open(claimId, fileId, setOf(FileStatus.ACCEPTED, FileStatus.REJECTED))
17:     }
18: 
19:     /** Оператору — кроме черновиков; доступны и заменённые версии. */
20:     suspend fun openForOperator(claimId: Long, fileId: Long): StoredFile = db.tx {
21:         if (!ClaimRepository.isVisibleToOperator(claimId)) throw NotFoundException("Файл не найден")
22:         open(claimId, fileId, setOf(FileStatus.ACCEPTED, FileStatus.REPLACED, FileStatus.REJECTED))
23:     }
24: 
25:     private fun open(claimId: Long, fileId: Long, statuses: Set<FileStatus>): StoredFile {
26:         val file = FileRepository.findStored(claimId, fileId, statuses) ?: throw NotFoundException("Файл не найден")
27:         val ext = file[ClaimFiles.storageKey].substringAfterLast('.', "bin")
28:         return StoredFile(
29:             mimeType = file[ClaimFiles.mimeType],
30:             downloadName = "claim-$claimId-file-$fileId.$ext",
31:             open = { storage.open(file[ClaimFiles.storageKey]) },
32:         )
33:     }
34: }
````

## File: server/src/main/kotlin/ru/tinsurance/server/files/FileInspector.kt
````kotlin
  1: package ru.tinsurance.server.files
  2: 
  3: import java.awt.image.BufferedImage
  4: import java.io.ByteArrayInputStream
  5: import java.security.MessageDigest
  6: import javax.imageio.ImageIO
  7: import javax.imageio.ImageReader
  8: import ru.tinsurance.api.RejectionReason
  9: 
 10: data class InspectedFile(
 11:     val mimeType: String,
 12:     val extension: String,
 13:     /** содержимое для хранения: у изображений без метаданных (EXIF с геолокацией и т.п.) */
 14:     val content: ByteArray,
 15:     val sha256: String,
 16:     val width: Int?,
 17:     val height: Int?,
 18:     /** перцептивный хэш изображения (см. [PerceptualHash]); null — у PDF и у однотонных картинок */
 19:     val phash: Long? = null,
 20: )
 21: 
 22: /**
 23:  * Проверка файла по содержимому, а не по имени или Content-Type: сигнатура → разрешён ли формат →
 24:  * цел ли файл → размер в пикселях. Изображения очищаются от метаданных, ориентация сохраняется.
 25:  */
 26: class FileInspector(private val maxImagePixels: Long) {
 27: 
 28:     fun inspect(bytes: ByteArray, allowedMimeTypes: List<String>): InspectedFile {
 29:         val mime = detectMime(bytes) ?: throw RejectedFileException(RejectionReason.UNSUPPORTED_FORMAT)
 30:         if (mime !in allowedMimeTypes) throw RejectedFileException(RejectionReason.UNSUPPORTED_FORMAT)
 31: 
 32:         return when (mime) {
 33:             JPEG -> {
 34:                 val image = checkImage(bytes)
 35:                 if (!hasJpegEnd(bytes)) throw RejectedFileException(RejectionReason.CORRUPTED)  // обрезанный файл
 36:                 val stripped = JpegMetadata.strip(bytes)
 37:                 inspected(mime, "jpg", stripped, image, PerceptualHash.dHash(image.preview, JpegMetadata.orientation(stripped)))
 38:             }
 39:             PNG -> {
 40:                 val image = checkImage(bytes)
 41:                 inspected(mime, "png", PngMetadata.strip(bytes), image, PerceptualHash.dHash(image.preview))
 42:             }
 43:             PDF -> {
 44:                 checkPdf(bytes)
 45:                 inspected(mime, "pdf", bytes, null, null)
 46:             }
 47:             else -> throw RejectedFileException(RejectionReason.UNSUPPORTED_FORMAT)
 48:         }
 49:     }
 50: 
 51:     private fun inspected(mime: String, ext: String, content: ByteArray, image: DecodedImage?, phash: Long?) =
 52:         InspectedFile(mime, ext, content, sha256(content), image?.width, image?.height, phash)
 53: 
 54:     /** Размеры исходной картинки и её уменьшенная в 8 раз копия (из неё считается перцептивный хэш). */
 55:     private class DecodedImage(val width: Int, val height: Int, val preview: BufferedImage)
 56: 
 57:     /** Размер читается из заголовка до декодирования — «бомба» в 100 000 × 100 000 пикселей не попадёт в память. */
 58:     private fun checkImage(bytes: ByteArray): DecodedImage {
 59:         val stream = ImageIO.createImageInputStream(ByteArrayInputStream(bytes))
 60:             ?: throw RejectedFileException(RejectionReason.CORRUPTED)
 61:         stream.use { input ->
 62:             val reader: ImageReader = ImageIO.getImageReaders(input).asSequence().firstOrNull()
 63:                 ?: throw RejectedFileException(RejectionReason.CORRUPTED)
 64:             try {
 65:                 reader.input = input
 66:                 val (w, h) = try {
 67:                     reader.getWidth(0) to reader.getHeight(0)
 68:                 } catch (e: Exception) {
 69:                     throw RejectedFileException(RejectionReason.CORRUPTED)
 70:                 }
 71:                 if (w <= 0 || h <= 0) throw RejectedFileException(RejectionReason.CORRUPTED)
 72:                 if (w.toLong() * h > maxImagePixels) throw RejectedFileException(RejectionReason.TOO_MANY_PIXELS)
 73:                 // Полное декодирование с прореживанием 8×8: проверяет все данные, но занимает в памяти 1/64 картинки
 74:                 val param = reader.defaultReadParam.apply { setSourceSubsampling(8, 8, 0, 0) }
 75:                 val preview = try {
 76:                     reader.read(0, param)
 77:                 } catch (e: Exception) {
 78:                     throw RejectedFileException(RejectionReason.CORRUPTED)
 79:                 }
 80:                 return DecodedImage(w, h, preview)
 81:             } finally {
 82:                 reader.dispose()
 83:             }
 84:         }
 85:     }
 86: 
 87:     private fun checkPdf(bytes: ByteArray) {
 88:         val tail = String(bytes, maxOf(0, bytes.size - 1024), minOf(1024, bytes.size), Charsets.ISO_8859_1)
 89:         if (!tail.contains("%%EOF")) throw RejectedFileException(RejectionReason.CORRUPTED)
 90:         // PDF откроет оператор в браузере — не принимаем документы со скриптами, запуском программ и вложениями
 91:         val text = String(bytes, Charsets.ISO_8859_1)
 92:         if (PDF_ACTIVE.any { text.contains(it) }) throw RejectedFileException(RejectionReason.ACTIVE_CONTENT)
 93:     }
 94: 
 95:     private fun hasJpegEnd(bytes: ByteArray): Boolean {
 96:         val from = maxOf(2, bytes.size - 1024)
 97:         for (i in bytes.size - 2 downTo from) {
 98:             if (bytes[i] == 0xFF.toByte() && bytes[i + 1] == 0xD9.toByte()) return true
 99:         }
100:         return false
101:     }
102: 
103:     companion object {
104:         const val JPEG = "image/jpeg"
105:         const val PNG = "image/png"
106:         const val PDF = "application/pdf"
107:         private val PDF_ACTIVE = listOf("/JavaScript", "/JS ", "/JS(", "/JS<", "/Launch", "/EmbeddedFile", "/RichMedia")
108: 
109:         fun detectMime(b: ByteArray): String? = when {
110:             b.size >= 3 && b[0] == 0xFF.toByte() && b[1] == 0xD8.toByte() && b[2] == 0xFF.toByte() -> JPEG
111:             b.size >= 8 && b.copyOfRange(0, 8).contentEquals(PngMetadata.SIGNATURE) -> PNG
112:             b.size >= 5 && String(b, 0, 5, Charsets.US_ASCII) == "%PDF-" -> PDF
113:             else -> null
114:         }
115: 
116:         fun sha256(bytes: ByteArray): String =
117:             MessageDigest.getInstance("SHA-256").digest(bytes).joinToString("") { "%02x".format(it) }
118:     }
119: }
````

## File: server/src/main/kotlin/ru/tinsurance/server/files/FileRepository.kt
````kotlin
  1: package ru.tinsurance.server.files
  2: 
  3: import org.jetbrains.exposed.v1.core.JoinType
  4: import org.jetbrains.exposed.v1.core.ResultRow
  5: import org.jetbrains.exposed.v1.core.and
  6: import org.jetbrains.exposed.v1.core.count
  7: import org.jetbrains.exposed.v1.core.eq
  8: import org.jetbrains.exposed.v1.core.inList
  9: import org.jetbrains.exposed.v1.core.isNull
 10: import org.jetbrains.exposed.v1.core.like
 11: import org.jetbrains.exposed.v1.core.neq
 12: import org.jetbrains.exposed.v1.jdbc.insert
 13: import org.jetbrains.exposed.v1.jdbc.select
 14: import org.jetbrains.exposed.v1.jdbc.selectAll
 15: import org.jetbrains.exposed.v1.jdbc.update
 16: import ru.tinsurance.api.AnalysisStatus
 17: import ru.tinsurance.api.ClaimFileDto
 18: import ru.tinsurance.api.FileStatus
 19: import ru.tinsurance.api.RejectionReason
 20: import ru.tinsurance.server.analysis.QualityHints
 21: import ru.tinsurance.server.common.iso
 22: import ru.tinsurance.server.db.ClaimFiles
 23: import ru.tinsurance.server.db.DocumentTypes
 24: import java.time.OffsetDateTime
 25: import kotlin.uuid.Uuid
 26: 
 27: data class DocumentType(val code: String, val isImage: Boolean, val allowedMimeTypes: List<String>, val maxSizeBytes: Long)
 28: 
 29: data class RejectedFile(val id: Long, val documentType: String, val reason: RejectionReason?)
 30: 
 31: data class AcceptedFile(val id: Long, val sha256: String, val sizeBytes: Long)
 32: 
 33: /** Новая запись claim_files: принятый файл, отклонённый или дубль. */
 34: data class NewFile(
 35:     val claimId: Long,
 36:     val documentType: String,
 37:     val storageKey: String,
 38:     val originalName: String,
 39:     val mimeType: String,
 40:     val sizeBytes: Long,
 41:     val sha256: String,
 42:     val status: FileStatus,
 43:     val uploadedBy: Long,
 44:     val requestId: Uuid?,
 45:     val rejectionReason: RejectionReason? = null,
 46:     val duplicateOfFileId: Long? = null,
 47:     val analysisStatus: AnalysisStatus = AnalysisStatus.NOT_REQUIRED,
 48:     val width: Int? = null,
 49:     val height: Int? = null,
 50:     val phash: Long? = null,
 51: )
 52: 
 53: /** Вызывается внутри транзакции. */
 54: object FileRepository {
 55:     /** Ключи сохранённых файлов; у отклонённых при загрузке — rejected/…, у дублей — duplicate/… */
 56:     const val STORED_PREFIX = "claims/"
 57: 
 58:     fun documentType(code: String): DocumentType? =
 59:         DocumentTypes.selectAll().where { DocumentTypes.code eq code }.singleOrNull()?.let {
 60:             DocumentType(it[DocumentTypes.code], it[DocumentTypes.isImage], it[DocumentTypes.allowedMimeTypes], it[DocumentTypes.maxSizeBytes])
 61:         }
 62: 
 63:     fun maxFileBytes(): Long = DocumentTypes.select(DocumentTypes.maxSizeBytes).maxOf { it[DocumentTypes.maxSizeBytes] }
 64: 
 65:     fun find(claimId: Long, fileId: Long): ResultRow? =
 66:         ClaimFiles.selectAll().where { (ClaimFiles.id eq fileId) and (ClaimFiles.claimId eq claimId) }.singleOrNull()
 67: 
 68:     fun findByRequestId(requestId: Uuid): ResultRow? =
 69:         ClaimFiles.selectAll().where { ClaimFiles.clientRequestId eq requestId }.singleOrNull()
 70: 
 71:     fun rows(claimId: Long): Map<Long, ResultRow> =
 72:         ClaimFiles.selectAll().where { ClaimFiles.claimId eq claimId }.associateBy { it[ClaimFiles.id] }
 73: 
 74:     fun accepted(claimId: Long): List<AcceptedFile> =
 75:         ClaimFiles.select(ClaimFiles.id, ClaimFiles.sha256, ClaimFiles.sizeBytes)
 76:             .where { (ClaimFiles.claimId eq claimId) and (ClaimFiles.status eq FileStatus.ACCEPTED) }
 77:             .map { AcceptedFile(it[ClaimFiles.id], it[ClaimFiles.sha256], it[ClaimFiles.sizeBytes]) }
 78: 
 79:     fun acceptedCountByType(claimId: Long): Map<String, Int> =
 80:         ClaimFiles.select(ClaimFiles.documentType, ClaimFiles.id.count())
 81:             .where { (ClaimFiles.claimId eq claimId) and (ClaimFiles.status eq FileStatus.ACCEPTED) }
 82:             .groupBy(ClaimFiles.documentType)
 83:             .associate { it[ClaimFiles.documentType] to it[ClaimFiles.id.count()].toInt() }
 84: 
 85:     fun rejectedNotReplaced(claimId: Long, documentTypes: List<String>): List<RejectedFile> =
 86:         ClaimFiles.selectAll()
 87:             .where {
 88:                 (ClaimFiles.claimId eq claimId) and (ClaimFiles.status eq FileStatus.REJECTED) and
 89:                     ClaimFiles.replacedByFileId.isNull() and (ClaimFiles.documentType inList documentTypes)
 90:             }
 91:             .orderBy(ClaimFiles.id)
 92:             .map { RejectedFile(it[ClaimFiles.id], it[ClaimFiles.documentType], it[ClaimFiles.rejectionReason]) }
 93: 
 94:     /** Только сохранённые файлы: у отклонённых при загрузке и дублей содержимого нет. */
 95:     fun findStored(claimId: Long, fileId: Long, statuses: Set<FileStatus>): ResultRow? =
 96:         ClaimFiles.selectAll()
 97:             .where {
 98:                 (ClaimFiles.id eq fileId) and (ClaimFiles.claimId eq claimId) and (ClaimFiles.status inList statuses) and
 99:                     (ClaimFiles.storageKey like "$STORED_PREFIX%")
100:             }
101:             .singleOrNull()
102: 
103:     fun insert(file: NewFile, at: OffsetDateTime): Long =
104:         ClaimFiles.insert {
105:             it[claimId] = file.claimId
106:             it[documentType] = file.documentType
107:             it[storageKey] = file.storageKey
108:             it[originalName] = file.originalName
109:             it[mimeType] = file.mimeType
110:             it[sizeBytes] = file.sizeBytes
111:             it[sha256] = file.sha256
112:             it[width] = file.width
113:             it[height] = file.height
114:             it[phash] = file.phash
115:             it[status] = file.status
116:             it[analysisStatus] = file.analysisStatus
117:             it[rejectionReason] = file.rejectionReason
118:             it[duplicateOfFileId] = file.duplicateOfFileId
119:             it[uploadedBy] = file.uploadedBy
120:             it[clientRequestId] = file.requestId
121:             it[uploadedAt] = at
122:         }[ClaimFiles.id]
123: 
124:     fun markDeleted(fileId: Long) {
125:         ClaimFiles.update({ ClaimFiles.id eq fileId }) { it[status] = FileStatus.DELETED }
126:     }
127: 
128:     fun markReplaced(oldId: Long, newId: Long) {
129:         ClaimFiles.update({ ClaimFiles.id eq oldId }) {
130:             it[status] = FileStatus.REPLACED
131:             it[replacedByFileId] = newId
132:         }
133:     }
134: 
135:     fun dto(fileId: Long): ClaimFileDto {
136:         val claimId = ClaimFiles.select(ClaimFiles.claimId).where { ClaimFiles.id eq fileId }.single()[ClaimFiles.claimId]
137:         return listDtos(claimId).single { it.id == fileId }
138:     }
139: 
140:     /** Для фото, отклонённых анализом, подсказка — по конкретным проблемам (размыто, темно…). */
141:     fun listDtos(claimId: Long): List<ClaimFileDto> {
142:         val rows = ClaimFiles.join(DocumentTypes, JoinType.INNER, ClaimFiles.documentType, DocumentTypes.code)
143:             .selectAll()
144:             .where { (ClaimFiles.claimId eq claimId) and (ClaimFiles.status neq FileStatus.DELETED) }
145:             .orderBy(ClaimFiles.id)
146:             .toList()
147:         val qualityIssues = QualityHints.issuesByFile(
148:             rows.filter { it[ClaimFiles.rejectionReason] == RejectionReason.LOW_QUALITY }.map { it[ClaimFiles.id] }
149:         )
150:         return rows.map {
151:             val reason = it[ClaimFiles.rejectionReason]
152:             ClaimFileDto(
153:                 id = it[ClaimFiles.id],
154:                 documentType = it[ClaimFiles.documentType],
155:                 documentTypeName = it[DocumentTypes.name],
156:                 originalName = it[ClaimFiles.originalName],
157:                 mimeType = it[ClaimFiles.mimeType],
158:                 sizeBytes = it[ClaimFiles.sizeBytes],
159:                 status = it[ClaimFiles.status],
160:                 rejectionReason = reason,
161:                 uploadedAt = it[ClaimFiles.uploadedAt].iso(),
162:                 hint = when (reason) {
163:                     null -> null
164:                     RejectionReason.LOW_QUALITY -> QualityHints.forIssues(qualityIssues[it[ClaimFiles.id]].orEmpty())
165:                     else -> reason.hint()
166:                 },
167:                 duplicateOfFileId = if (it[ClaimFiles.status] == FileStatus.DUPLICATE) it[ClaimFiles.duplicateOfFileId] else null,
168:             )
169:         }
170:     }
171: }
````

## File: server/src/main/kotlin/ru/tinsurance/server/files/FilesConfig.kt
````kotlin
 1: package ru.tinsurance.server.files
 2: 
 3: import io.ktor.server.config.*
 4: import ru.tinsurance.server.common.int
 5: import ru.tinsurance.server.common.long
 6: import ru.tinsurance.server.common.stringOrNull
 7: import java.nio.file.Path
 8: 
 9: data class FilesConfig(
10:     val storageDir: Path,
11:     val maxFilesPerClaim: Int,
12:     val maxTotalBytesPerClaim: Long,
13:     /** Защита от «бомб»: огромное число пикселей при маленьком файле. */
14:     val maxImagePixels: Long,
15:     /** Сколько загрузок одновременно проверяются в памяти; остальные ждут. */
16:     val maxConcurrentProcessing: Int,
17:     /** До скольких различающихся бит перцептивного хэша фото считаются одним снимком. */
18:     val phashMaxDistance: Int,
19: ) {
20:     companion object {
21:         fun from(config: ApplicationConfig) = FilesConfig(
22:             storageDir = config.stringOrNull("storage.localDir")?.let { Path.of(it) }
23:                 ?: Path.of(System.getProperty("user.home"), ".tstrah", "files"),
24:             maxFilesPerClaim = config.int("files.maxFilesPerClaim", 15),
25:             maxTotalBytesPerClaim = config.long("files.maxTotalBytesPerClaim", 100L * 1024 * 1024),
26:             maxImagePixels = config.long("files.maxImagePixels", 50_000_000L),
27:             maxConcurrentProcessing = config.int("files.maxConcurrentProcessing", 4),
28:             phashMaxDistance = config.int("files.phashMaxDistance", 5),
29:         )
30:     }
31: }
````

## File: server/src/main/kotlin/ru/tinsurance/server/files/FileStorage.kt
````kotlin
 1: package ru.tinsurance.server.files
 2: 
 3: import java.io.InputStream
 4: 
 5: interface FileStorage : AutoCloseable {
 6:     fun put(key: String, content: ByteArray)
 7:     fun open(key: String): InputStream
 8:     fun delete(key: String)
 9:     override fun close() = Unit
10: }
11: 
12: internal fun requireValidStorageKey(key: String) {
13:     require(STORAGE_KEY_PATTERN.matches(key)) { "Недопустимый ключ файла" }
14: }
15: 
16: private val STORAGE_KEY_PATTERN = Regex("""^[a-z0-9]+(/[a-z0-9-]+)*\.[a-z0-9]{2,4}$""")
````

## File: server/src/main/kotlin/ru/tinsurance/server/files/ImageMetadata.kt
````kotlin
  1: package ru.tinsurance.server.files
  2: 
  3: import java.awt.image.BufferedImage
  4: import java.io.ByteArrayOutputStream
  5: import ru.tinsurance.api.RejectionReason
  6: 
  7: /**
  8:  * Удаление метаданных JPEG: EXIF/XMP (APP1) с геолокацией и моделью телефона, IPTC (APP13), комментарии.
  9:  * Сохраняются JFIF (APP0), цветовой профиль (APP2), Adobe (APP14). Ориентация снимка из EXIF
 10:  * переносится в минимальный EXIF только с этим полем, чтобы фото не «легло на бок».
 11:  */
 12: object JpegMetadata {
 13: 
 14:     fun strip(b: ByteArray): ByteArray {
 15:         val out = ByteArrayOutputStream(b.size)
 16:         out.write(b, 0, 2)  // SOI
 17:         var i = 2
 18:         while (i + 1 < b.size) {
 19:             if (b[i] != 0xFF.toByte()) throw RejectedFileException(RejectionReason.CORRUPTED)
 20:             val marker = b[i + 1].toInt() and 0xFF
 21:             when {
 22:                 marker == 0xFF -> { i++; continue }                       // заполняющий байт
 23:                 marker == 0xDA || marker == 0xD9 -> {                       // начало данных изображения / конец
 24:                     out.write(b, i, b.size - i); return out.toByteArray()
 25:                 }
 26:                 marker in 0xD0..0xD7 || marker == 0x01 -> { out.write(b, i, 2); i += 2; continue }
 27:             }
 28:             if (i + 3 >= b.size) throw RejectedFileException(RejectionReason.CORRUPTED)
 29:             val length = ((b[i + 2].toInt() and 0xFF) shl 8) or (b[i + 3].toInt() and 0xFF)
 30:             if (length < 2 || i + 2 + length > b.size) throw RejectedFileException(RejectionReason.CORRUPTED)
 31:             when (marker) {
 32:                 0xE1 -> orientation(b, i + 4, length - 2)?.takeIf { it in 2..8 }?.let { out.write(minimalExif(it)) }
 33:                 in DROP -> Unit
 34:                 else -> out.write(b, i, 2 + length)
 35:             }
 36:             i += 2 + length
 37:         }
 38:         throw RejectedFileException(RejectionReason.CORRUPTED)
 39:     }
 40: 
 41:     /** APP3–APP13, APP15 и комментарии — удаляем; APP1 обрабатываем отдельно. */
 42:     private val DROP = (0xE3..0xED).toSet() + 0xEF + 0xFE
 43: 
 44:     /** Ориентация снимка из EXIF (1–8); 1 — если её нет. */
 45:     fun orientation(b: ByteArray): Int {
 46:         var i = 2
 47:         while (i + 3 < b.size && b[i] == 0xFF.toByte()) {
 48:             val marker = b[i + 1].toInt() and 0xFF
 49:             if (marker == 0xDA || marker == 0xD9) break
 50:             val length = ((b[i + 2].toInt() and 0xFF) shl 8) or (b[i + 3].toInt() and 0xFF)
 51:             if (length < 2 || i + 2 + length > b.size) break
 52:             if (marker == 0xE1) orientation(b, i + 4, length - 2)?.takeIf { it in 1..8 }?.let { return it }
 53:             i += 2 + length
 54:         }
 55:         return 1
 56:     }
 57: 
 58:     private fun orientation(b: ByteArray, start: Int, len: Int): Int? {
 59:         if (len < 14 || String(b, start, 4, Charsets.US_ASCII) != "Exif") return null
 60:         val tiff = start + 6
 61:         val little = b[tiff] == 'I'.code.toByte()
 62:         fun u16(p: Int) = if (little) (b[p].toInt() and 0xFF) or ((b[p + 1].toInt() and 0xFF) shl 8)
 63:         else ((b[p].toInt() and 0xFF) shl 8) or (b[p + 1].toInt() and 0xFF)
 64:         fun u32(p: Int) = if (little) u16(p) or (u16(p + 2) shl 16) else (u16(p) shl 16) or u16(p + 2)
 65:         val end = start + len
 66:         val ifd = tiff + u32(tiff + 4)
 67:         if (ifd < tiff + 8 || ifd + 2 > end) return null   // смещение из файла — не доверяем ему
 68:         val count = u16(ifd)
 69:         for (k in 0 until count) {
 70:             val entry = ifd + 2 + k * 12
 71:             if (entry + 12 > end) return null
 72:             if (u16(entry) == 0x0112) return u16(entry + 8)
 73:         }
 74:         return null
 75:     }
 76: 
 77:     /** APP1 с одним полем Orientation (little-endian TIFF). */
 78:     private fun minimalExif(orientation: Int): ByteArray {
 79:         val data = byteArrayOf(
 80:             'E'.code.toByte(), 'x'.code.toByte(), 'i'.code.toByte(), 'f'.code.toByte(), 0, 0,
 81:             'I'.code.toByte(), 'I'.code.toByte(), 0x2A, 0, 8, 0, 0, 0,     // заголовок TIFF, IFD0 по смещению 8
 82:             1, 0,                                                          // одна запись
 83:             0x12, 0x01, 3, 0, 1, 0, 0, 0, orientation.toByte(), 0, 0, 0,   // Orientation, SHORT, 1 значение
 84:             0, 0, 0, 0,                                                    // следующего IFD нет
 85:         )
 86:         val length = data.size + 2
 87:         return byteArrayOf(0xFF.toByte(), 0xE1.toByte(), (length shr 8).toByte(), length.toByte()) + data
 88:     }
 89: }
 90: 
 91: /** Удаление текстовых и EXIF-блоков PNG (tEXt, zTXt, iTXt, eXIf, tIME). Остальное сохраняется как есть. */
 92: object PngMetadata {
 93:     val SIGNATURE = byteArrayOf(0x89.toByte(), 'P'.code.toByte(), 'N'.code.toByte(), 'G'.code.toByte(), 0x0D, 0x0A, 0x1A, 0x0A)
 94:     private val DROP = setOf("tEXt", "zTXt", "iTXt", "eXIf", "tIME")
 95: 
 96:     fun strip(b: ByteArray): ByteArray {
 97:         val out = ByteArrayOutputStream(b.size)
 98:         out.write(b, 0, 8)
 99:         var i = 8
100:         while (i + 12 <= b.size) {
101:             val length = ((b[i].toLong() and 0xFF) shl 24) or ((b[i + 1].toLong() and 0xFF) shl 16) or
102:                 ((b[i + 2].toLong() and 0xFF) shl 8) or (b[i + 3].toLong() and 0xFF)
103:             if (length > b.size - i - 12) throw RejectedFileException(RejectionReason.CORRUPTED)
104:             val type = String(b, i + 4, 4, Charsets.US_ASCII)
105:             val chunk = 12 + length.toInt()
106:             if (type !in DROP) out.write(b, i, chunk)
107:             i += chunk
108:             if (type == "IEND") return out.toByteArray()
109:         }
110:         throw RejectedFileException(RejectionReason.CORRUPTED)  // нет IEND — файл обрезан
111:     }
112: }
113: 
114: /**
115:  * Перцептивный хэш (dHash, 64 бита) для поиска «той же картинки» после пересжатия, смены размера
116:  * или пересылки через мессенджер — SHA-256 у такой копии другой, а dHash отличается лишь на несколько бит.
117:  * Картинка делится на сетку 9×8, в каждой клетке — средняя яркость; бит = «клетка ярче соседней справа».
118:  * Ориентация из EXIF учитывается: копия, которую мессенджер повернул «по-настоящему», даёт тот же хэш.
119:  */
120: object PerceptualHash {
121:     private const val COLS = 9
122:     private const val ROWS = 8
123:     /** Однотонная картинка (чёрный кадр, засвет) даёт случайный хэш — такие не сравниваем. */
124:     private const val MIN_CONTRAST = 8.0
125: 
126:     fun dHash(image: BufferedImage, orientation: Int = 1): Long? {
127:         val w = image.width
128:         val h = image.height
129:         val swapped = orientation in 5..8
130:         val ow = if (swapped) h else w
131:         val oh = if (swapped) w else h
132:         if (ow < COLS || oh < ROWS) return null
133: 
134:         val sum = DoubleArray(COLS * ROWS)
135:         val count = IntArray(COLS * ROWS)
136:         for (y in 0 until h) for (x in 0 until w) {
137:             // координаты пикселя на снимке так, как его показывают (после поворота по EXIF)
138:             val u = when (orientation) { 2, 3 -> w - 1 - x; 5, 8 -> y; 6, 7 -> h - 1 - y; else -> x }
139:             val v = when (orientation) { 3, 4 -> h - 1 - y; 5, 6 -> x; 7, 8 -> w - 1 - x; else -> y }
140:             val rgb = image.getRGB(x, y)
141:             val cell = (v * ROWS / oh) * COLS + (u * COLS / ow)
142:             sum[cell] += 0.299 * (rgb shr 16 and 0xFF) + 0.587 * (rgb shr 8 and 0xFF) + 0.114 * (rgb and 0xFF)
143:             count[cell]++
144:         }
145:         val mean = DoubleArray(COLS * ROWS) { sum[it] / count[it] }
146:         if (mean.max() - mean.min() < MIN_CONTRAST) return null
147: 
148:         var hash = 0L
149:         for (row in 0 until ROWS) for (col in 0 until COLS - 1) {
150:             val i = row * COLS + col
151:             hash = (hash shl 1) or (if (mean[i] > mean[i + 1]) 1L else 0L)
152:         }
153:         return hash
154:     }
155: 
156:     fun distance(a: Long, b: Long): Int = java.lang.Long.bitCount(a xor b)
157: }
````

## File: server/src/main/kotlin/ru/tinsurance/server/files/LocalFileStorage.kt
````kotlin
 1: package ru.tinsurance.server.files
 2: 
 3: import java.io.InputStream
 4: import java.nio.file.Files
 5: import java.nio.file.Path
 6: import java.nio.file.StandardCopyOption
 7: 
 8: class LocalFileStorage(root: Path) : FileStorage {
 9:     private val root: Path = root.toAbsolutePath().normalize().also { Files.createDirectories(it) }
10: 
11:     override fun put(key: String, content: ByteArray) {
12:         val target = resolve(key)
13:         Files.createDirectories(target.parent)
14:         // сначала во временный файл рядом, затем атомарное переименование — без «половинчатых» файлов
15:         val tmp = Files.createTempFile(target.parent, ".upload-", ".tmp")
16:         try {
17:             Files.write(tmp, content)
18:             Files.move(tmp, target, StandardCopyOption.ATOMIC_MOVE)
19:         } finally {
20:             Files.deleteIfExists(tmp)
21:         }
22:     }
23: 
24:     override fun open(key: String): InputStream = Files.newInputStream(resolve(key))
25: 
26:     override fun delete(key: String) {
27:         Files.deleteIfExists(resolve(key))
28:     }
29: 
30:     private fun resolve(key: String): Path {
31:         requireValidStorageKey(key)
32:         val path = root.resolve(key).normalize()
33:         require(path.startsWith(root)) { "Ключ файла выходит за пределы хранилища" }
34:         return path
35:     }
36: }
````

## File: server/src/main/kotlin/ru/tinsurance/server/files/MultipartUpload.kt
````kotlin
 1: package ru.tinsurance.server.files
 2: 
 3: import io.ktor.http.*
 4: import ru.tinsurance.server.common.ValidationException
 5: import io.ktor.http.content.*
 6: import io.ktor.server.application.*
 7: import io.ktor.server.request.*
 8: import io.ktor.server.response.*
 9: import io.ktor.utils.io.jvm.javaio.*
10: import kotlinx.coroutines.Dispatchers
11: import kotlinx.coroutines.withContext
12: import java.io.InputStream
13: import java.nio.file.Files
14: import java.nio.file.Path
15: 
16: /**
17:  * Разбор multipart: documentType, clientRequestId, replacesFileId и file. Файл пишется во временный файл
18:  * не больше maxBytes. Временный файл удаляет UploadForm.close() — вызывайте через use { }.
19:  */
20: suspend fun ApplicationCall.receiveUpload(maxBytes: Long): UploadForm {
21:     var documentType: String? = null
22:     var clientRequestId: String? = null
23:     var replacesFileId: Long? = null
24:     var originalName: String? = null
25:     var contentFile: Path? = null
26:     var size = 0L
27:     var tooLarge = false
28: 
29:     try {
30:         receiveMultipart(formFieldLimit = maxBytes + 1).forEachPart { part ->
31:             try {
32:                 when (part) {
33:                     is PartData.FormItem -> when (part.name) {
34:                         "documentType" -> documentType = part.value.take(64)
35:                         "clientRequestId" -> clientRequestId = part.value.take(64)
36:                         "replacesFileId" -> replacesFileId = part.value.trim().toLongOrNull()
37:                             ?: throw ValidationException("replacesFileId: ожидается id файла")
38:                     }
39:                     is PartData.FileItem -> if (part.name == "file" && contentFile == null) {
40:                         originalName = part.originalFileName
41:                         val file = withContext(Dispatchers.IO) { Files.createTempFile("tstrah-upload-", ".part") }
42:                         contentFile = file
43:                         val written = withContext(Dispatchers.IO) { part.provider().toInputStream().use { it.copyLimited(file, maxBytes) } }
44:                         if (written == null) tooLarge = true else size = written
45:                     }
46:                     else -> Unit
47:                 }
48:             } finally {
49:                 part.dispose()
50:             }
51:         }
52:     } catch (e: Throwable) {
53:         contentFile?.let { Files.deleteIfExists(it) }   // запрос оборвался — временный файл не оставляем
54:         throw e
55:     }
56:     return UploadForm(documentType, clientRequestId, replacesFileId, originalName, contentFile, size, tooLarge)
57: }
58: 
59: /** Копирует поток в файл; null — если данных больше maxBytes (остаток не читается). */
60: private fun InputStream.copyLimited(target: Path, maxBytes: Long): Long? {
61:     Files.newOutputStream(target).use { out ->
62:         val buffer = ByteArray(64 * 1024)
63:         var total = 0L
64:         while (true) {
65:             val n = read(buffer)
66:             if (n < 0) return total
67:             total += n
68:             if (total > maxBytes) return null
69:             out.write(buffer, 0, n)
70:         }
71:     }
72: }
73: 
74: /** Тип из БД, без угадывания браузером и кэширования; имя файла генерирует сервер. */
75: suspend fun ApplicationCall.respondStoredFile(file: StoredFile) {
76:     response.header(HttpHeaders.ContentDisposition,
77:         ContentDisposition.Inline.withParameter(ContentDisposition.Parameters.FileName, file.downloadName).toString())
78:     response.header("X-Content-Type-Options", "nosniff")
79:     response.header(HttpHeaders.CacheControl, "private, no-store")
80:     // поток открывается при записи тела и закрывается там же: ответ может быть записан уже после возврата из respond
81:     respondOutputStream(ContentType.parse(file.mimeType)) {
82:         withContext(Dispatchers.IO) { file.open().use { it.copyTo(this@respondOutputStream) } }
83:     }
84: }
````

## File: server/src/main/kotlin/ru/tinsurance/server/files/Rejections.kt
````kotlin
 1: package ru.tinsurance.server.files
 2: 
 3: import ru.tinsurance.api.RejectionReason
 4: 
 5: class RejectedFileException(val reason: RejectionReason) : Exception(reason.name)
 6: 
 7: fun RejectionReason.hint(): String = when (this) {
 8:     RejectionReason.UNSUPPORTED_FORMAT -> "Загрузите файл в разрешённом формате: JPEG, PNG или PDF"
 9:     RejectionReason.CORRUPTED -> "Файл повреждён или сохранён не полностью — сохраните его заново и загрузите ещё раз"
10:     RejectionReason.TOO_MANY_PIXELS -> "Слишком большое изображение — уменьшите разрешение и загрузите снова"
11:     RejectionReason.ACTIVE_CONTENT -> "PDF содержит скрипты или вложения — сохраните документ как обычный PDF"
12:     RejectionReason.LOW_QUALITY -> "Сфотографируйте повреждение крупнее и при хорошем освещении"
13: }
````

## File: server/src/main/kotlin/ru/tinsurance/server/files/UploadModels.kt
````kotlin
 1: package ru.tinsurance.server.files
 2: 
 3: import io.ktor.http.*
 4: import ru.tinsurance.api.ClaimFileDto
 5: import java.io.InputStream
 6: import java.nio.file.Files
 7: import java.nio.file.Path
 8: 
 9: /** Поля multipart-запроса; сам файл — во временном файле на диске. close() удаляет его. */
10: class UploadForm(
11:     val documentType: String?,
12:     val clientRequestId: String?,
13:     val replacesFileId: Long?,
14:     val originalName: String?,
15:     val contentFile: Path?,
16:     val size: Long,
17:     /** Файл больше допустимого — дочитывать не стали. */
18:     val tooLarge: Boolean,
19: ) : AutoCloseable {
20:     override fun close() {
21:         contentFile?.let { Files.deleteIfExists(it) }
22:     }
23: }
24: 
25: enum class UploadOutcome(val status: HttpStatusCode) {
26:     ACCEPTED(HttpStatusCode.Created),
27:     /** Такой же файл уже есть в обращении. */
28:     DUPLICATE(HttpStatusCode.OK),
29:     /** Повтор запроса с тем же clientRequestId. */
30:     ALREADY_UPLOADED(HttpStatusCode.OK),
31:     REJECTED(HttpStatusCode.UnprocessableEntity),
32: }
33: 
34: data class UploadResult(val outcome: UploadOutcome, val file: ClaimFileDto)
35: 
36: /** Содержимое открывается только при отдаче — и закрывается, даже если клиент оборвал соединение. */
37: class StoredFile(val mimeType: String, val downloadName: String, val open: () -> InputStream)
````

## File: server/src/main/kotlin/ru/tinsurance/server/files/UploadRecorder.kt
````kotlin
 1: package ru.tinsurance.server.files
 2: 
 3: import kotlinx.serialization.json.buildJsonObject
 4: import kotlinx.serialization.json.put
 5: import ru.tinsurance.api.AnalysisStatus
 6: import ru.tinsurance.api.FileStatus
 7: import ru.tinsurance.api.RejectionReason
 8: import ru.tinsurance.server.claims.Actor
 9: import ru.tinsurance.server.claims.AuditEntity
10: import ru.tinsurance.server.claims.AuditWriter
11: import ru.tinsurance.server.claims.ClaimRepository
12: import ru.tinsurance.server.jobs.JobQueue
13: import ru.tinsurance.server.jobs.JobType
14: import java.time.OffsetDateTime
15: import kotlin.uuid.Uuid
16: 
17: /** Что загружает клиент и куда. */
18: data class UploadTarget(val clientId: Long, val claimId: Long, val documentType: String, val originalName: String, val requestId: Uuid?)
19: 
20: /** Запись результата загрузки в БД и журнал. Вызывается внутри транзакции. */
21: class UploadRecorder(private val duplicates: DuplicateFinder) {
22: 
23:     /** Содержимое отклонённого файла не храним. */
24:     fun rejected(target: UploadTarget, content: ByteArray, reason: RejectionReason): UploadResult {
25:         val id = FileRepository.insert(
26:             target.newFile(
27:                 storageKey = "rejected/${Uuid.random()}",
28:                 mimeType = FileInspector.detectMime(content) ?: "application/octet-stream",
29:                 sizeBytes = content.size.toLong(),
30:                 sha256 = FileInspector.sha256(content),
31:                 status = FileStatus.REJECTED,
32:             ).copy(rejectionReason = reason),
33:             OffsetDateTime.now(),
34:         )
35:         audit(target, id, "FILE_REJECTED", buildJsonObject { put("documentType", target.documentType); put("reason", reason.name) })
36:         return UploadResult(UploadOutcome.REJECTED, FileRepository.dto(id))
37:     }
38: 
39:     /** Второй экземпляр того же файла в обращении не храним. */
40:     fun duplicate(target: UploadTarget, file: InspectedFile, originalId: Long): UploadResult {
41:         val id = FileRepository.insert(
42:             target.newFile("duplicate/${Uuid.random()}", file.mimeType, file.content.size.toLong(), file.sha256, FileStatus.DUPLICATE)
43:                 .copy(duplicateOfFileId = originalId),
44:             OffsetDateTime.now(),
45:         )
46:         audit(target, id, "FILE_DUPLICATE", buildJsonObject { put("duplicateOf", originalId) })
47:         return UploadResult(UploadOutcome.DUPLICATE, FileRepository.dto(id))
48:     }
49: 
50:     /** Принятое фото сразу ставится в очередь анализа — в той же транзакции, поэтому задача не потеряется. */
51:     fun accepted(target: UploadTarget, file: InspectedFile, isImage: Boolean, storageKey: String, replacesFileId: Long?): UploadResult {
52:         val now = OffsetDateTime.now()
53:         val elsewhere = duplicates.findElsewhere(target.claimId, file.sha256, file.phash)
54:         val id = FileRepository.insert(
55:             target.newFile(storageKey, file.mimeType, file.content.size.toLong(), file.sha256, FileStatus.ACCEPTED).copy(
56:                 width = file.width,
57:                 height = file.height,
58:                 phash = file.phash,
59:                 analysisStatus = if (isImage) AnalysisStatus.PENDING else AnalysisStatus.NOT_REQUIRED,
60:                 duplicateOfFileId = elsewhere?.fileId,
61:             ),
62:             now,
63:         )
64:         elsewhere?.let { ClaimRepository.markDuplicateOf(target.claimId, it.claimId) }
65: 
66:         if (replacesFileId != null) {
67:             FileRepository.markReplaced(replacesFileId, id)
68:             audit(target, id, "FILE_REPLACE", buildJsonObject { put("fileId", id) }, buildJsonObject { put("fileId", replacesFileId) })
69:         } else {
70:             audit(target, id, "FILE_ADD", buildJsonObject { put("documentType", target.documentType); put("fileId", id) })
71:         }
72:         if (isImage) {
73:             JobQueue.enqueue(JobType.ANALYZE_IMAGE, buildJsonObject { put("fileId", id) }, dedupKey = "ANALYZE_IMAGE:file:$id", runAfter = now)
74:         }
75:         return UploadResult(UploadOutcome.ACCEPTED, FileRepository.dto(id))
76:     }
77: 
78:     private fun UploadTarget.newFile(storageKey: String, mimeType: String, sizeBytes: Long, sha256: String, status: FileStatus) =
79:         NewFile(claimId, documentType, storageKey, originalName, mimeType, sizeBytes, sha256, status, clientId, requestId)
80: 
81:     private fun audit(
82:         target: UploadTarget, fileId: Long, action: String,
83:         newValue: kotlinx.serialization.json.JsonObject, oldValue: kotlinx.serialization.json.JsonObject? = null,
84:     ) = AuditWriter.record(target.claimId, AuditEntity.FILE, fileId, action, Actor.client(target.clientId), newValue, oldValue)
85: }
````

## File: server/src/main/kotlin/ru/tinsurance/server/files/UploadRules.kt
````kotlin
 1: package ru.tinsurance.server.files
 2: 
 3: import org.jetbrains.exposed.v1.core.ResultRow
 4: import ru.tinsurance.api.ClaimStatus
 5: import ru.tinsurance.api.FileStatus
 6: import ru.tinsurance.server.claims.ClaimRepository
 7: import ru.tinsurance.server.claims.InfoRequestRepository
 8: import ru.tinsurance.server.common.ConflictException
 9: import ru.tinsurance.server.common.NotFoundException
10: import ru.tinsurance.server.common.ValidationException
11: import ru.tinsurance.server.db.ClaimFiles
12: import ru.tinsurance.server.db.Claims
13: 
14: /** Когда клиент может добавлять и заменять материалы. Вызывается внутри транзакции. */
15: object UploadRules {
16: 
17:     /** После отправки клиент только добавляет материалы по запросу. */
18:     fun uploadableClaim(clientId: Long, claimId: Long, forUpdate: Boolean): ResultRow {
19:         val claim = ClaimRepository.findOwned(clientId, claimId, forUpdate)
20:         val status = claim[Claims.status]
21:         if (status != ClaimStatus.DRAFT && status != ClaimStatus.NEEDS_INFO) {
22:             throw ConflictException("Материалы можно добавлять в черновик или по запросу дополнительных материалов")
23:         }
24:         return claim
25:     }
26: 
27:     /** Удалить можно только из черновика; после отправки файл заменяют по запросу. */
28:     fun deletableFile(clientId: Long, claimId: Long, fileId: Long): ResultRow {
29:         val claim = ClaimRepository.findOwned(clientId, claimId, forUpdate = true)
30:         if (claim[Claims.status] != ClaimStatus.DRAFT) {
31:             throw ConflictException("Удалить файл можно только в черновике — после отправки его заменяют")
32:         }
33:         return FileRepository.find(claimId, fileId)?.takeIf { it[ClaimFiles.status] != FileStatus.DELETED }
34:             ?: throw NotFoundException("Файл не найден")
35:     }
36: 
37:     /** Заменить можно отклонённый файл; принятый — только в черновике или если его замену запросили. */
38:     fun checkReplaceable(claimId: Long, fileId: Long, documentType: String) {
39:         val file = FileRepository.find(claimId, fileId) ?: throw ValidationException("Заменяемый файл не найден")
40:         if (file[ClaimFiles.documentType] != documentType) throw ValidationException("Замена должна быть того же типа документа")
41:         when (file[ClaimFiles.status]) {
42:             FileStatus.REJECTED -> Unit
43:             FileStatus.ACCEPTED -> {
44:                 val draft = ClaimRepository.status(claimId) == ClaimStatus.DRAFT
45:                 if (!draft && !InfoRequestRepository.isFileRequested(claimId, fileId)) {
46:                     throw ConflictException("Принятый файл после отправки можно заменить только по запросу")
47:                 }
48:             }
49:             else -> throw ConflictException("Этот файл уже заменён")
50:         }
51:     }
52: 
53:     /** Имя файла от клиента — только для показа: без пути, управляющих символов, до 200 знаков. */
54:     fun safeName(name: String?): String =
55:         name?.substringAfterLast('/')?.substringAfterLast('\\')
56:             ?.filter { !it.isISOControl() }?.trim()?.take(200)?.takeIf { it.isNotEmpty() } ?: "file"
57: }
````

## File: server/src/main/kotlin/ru/tinsurance/server/files/UploadService.kt
````kotlin
  1: package ru.tinsurance.server.files
  2: 
  3: import io.ktor.http.*
  4: import kotlinx.coroutines.Dispatchers
  5: import kotlinx.coroutines.sync.Semaphore
  6: import kotlinx.coroutines.sync.withPermit
  7: import kotlinx.coroutines.withContext
  8: import org.jetbrains.exposed.v1.jdbc.Database
  9: import ru.tinsurance.server.claims.Actor
 10: import ru.tinsurance.server.claims.AuditEntity
 11: import ru.tinsurance.server.claims.AuditWriter
 12: import ru.tinsurance.server.common.ApiException
 13: import ru.tinsurance.server.common.ConflictException
 14: import ru.tinsurance.server.common.ValidationException
 15: import ru.tinsurance.server.common.parseRequestId
 16: import ru.tinsurance.server.common.tx
 17: import ru.tinsurance.server.db.ClaimFiles
 18: import java.nio.file.Files
 19: import java.nio.file.Path
 20: import kotlin.uuid.Uuid
 21: 
 22: /**
 23:  * Загрузка материалов клиентом. Формат и целостность проверяются сразу; непригодный файл отклоняется
 24:  * с причиной, остальные материалы не затрагиваются.
 25:  */
 26: class UploadService(
 27:     private val db: Database,
 28:     private val storage: FileStorage,
 29:     private val config: FilesConfig,
 30:     private val inspector: FileInspector = FileInspector(config.maxImagePixels),
 31: ) {
 32:     private val recorder = UploadRecorder(DuplicateFinder(config.phashMaxDistance))
 33:     /** Каждый файл до 20 МБ проверяется в памяти — одновременно не больше maxConcurrentProcessing. */
 34:     private val processing = Semaphore(config.maxConcurrentProcessing)
 35: 
 36:     suspend fun maxFileBytes(): Long = db.tx { FileRepository.maxFileBytes() }
 37: 
 38:     /** До чтения тела: своё ли обращение и можно ли сейчас добавлять материалы. */
 39:     suspend fun checkCanUpload(clientId: Long, claimId: Long) {
 40:         db.tx { UploadRules.uploadableClaim(clientId, claimId, forUpdate = false) }
 41:     }
 42: 
 43:     suspend fun upload(clientId: Long, claimId: Long, form: UploadForm): UploadResult {
 44:         val documentTypeCode = form.documentType?.trim()?.takeIf { it.isNotEmpty() }
 45:             ?: throw ValidationException("Укажите тип документа (поле documentType)")
 46:         val requestId = parseRequestId(form.clientRequestId)
 47: 
 48:         val documentType = when (val pre = precheck(clientId, claimId, documentTypeCode, requestId, form.replacesFileId)) {
 49:             is Precheck.AlreadyUploaded -> return UploadResult(UploadOutcome.ALREADY_UPLOADED, pre.file)
 50:             is Precheck.Ready -> pre.documentType
 51:         }
 52:         val contentFile = checkContent(form, documentType)
 53:         val target = UploadTarget(clientId, claimId, documentTypeCode, UploadRules.safeName(form.originalName), requestId)
 54: 
 55:         return processing.withPermit {
 56:             val content = withContext(Dispatchers.IO) { Files.readAllBytes(contentFile) }
 57:             val inspected = try {
 58:                 withContext(Dispatchers.Default) { inspector.inspect(content, documentType.allowedMimeTypes) }
 59:             } catch (e: RejectedFileException) {
 60:                 return@withPermit db.tx { recorder.rejected(target, content, e.reason) }
 61:             }
 62:             store(target, documentType, inspected, form.replacesFileId)
 63:         }
 64:     }
 65: 
 66:     /** Лишний файл из черновика: запись остаётся в журнале со статусом DELETED, содержимое удаляется. */
 67:     suspend fun deleteFromDraft(clientId: Long, claimId: Long, fileId: Long) {
 68:         db.tx {
 69:             val file = UploadRules.deletableFile(clientId, claimId, fileId)
 70:             FileRepository.markDeleted(fileId)
 71:             AuditWriter.record(claimId, AuditEntity.FILE, fileId, "FILE_DELETE", Actor.client(clientId))
 72:             val key = file[ClaimFiles.storageKey]
 73:             if (key.startsWith(FileRepository.STORED_PREFIX)) storage.delete(key)
 74:         }
 75:     }
 76: 
 77:     private sealed interface Precheck {
 78:         class AlreadyUploaded(val file: ru.tinsurance.api.ClaimFileDto) : Precheck
 79:         class Ready(val documentType: DocumentType) : Precheck
 80:     }
 81: 
 82:     /** Права, тип документа, повтор запроса и правила замены — до тяжёлой проверки содержимого. */
 83:     private suspend fun precheck(clientId: Long, claimId: Long, code: String, requestId: Uuid?, replacesFileId: Long?): Precheck = db.tx {
 84:         UploadRules.uploadableClaim(clientId, claimId, forUpdate = false)
 85:         requestId?.let(FileRepository::findByRequestId)?.let { existing ->
 86:             if (existing[ClaimFiles.claimId] != claimId) throw ConflictException("clientRequestId уже использован")
 87:             return@tx Precheck.AlreadyUploaded(FileRepository.dto(existing[ClaimFiles.id]))
 88:         }
 89:         val type = FileRepository.documentType(code) ?: throw ValidationException("Неизвестный тип документа: $code")
 90:         replacesFileId?.let { UploadRules.checkReplaceable(claimId, it, code) }
 91:         Precheck.Ready(type)
 92:     }
 93: 
 94:     private fun checkContent(form: UploadForm, type: DocumentType): Path {
 95:         val contentFile = form.contentFile ?: throw ValidationException("Нет файла (поле file)")
 96:         if (form.tooLarge || form.size > type.maxSizeBytes) {
 97:             throw ApiException(HttpStatusCode.PayloadTooLarge, "FILE_TOO_LARGE", "Файл больше ${type.maxSizeBytes / MB} МБ")
 98:         }
 99:         if (form.size == 0L) throw ValidationException("Файл пустой")
100:         return contentFile
101:     }
102: 
103:     /** Под блокировкой обращения: лимиты и дубли считаются без гонок. */
104:     private suspend fun store(target: UploadTarget, type: DocumentType, file: InspectedFile, replacesFileId: Long?): UploadResult = db.tx {
105:         UploadRules.uploadableClaim(target.clientId, target.claimId, forUpdate = true)
106:         target.requestId?.let(FileRepository::findByRequestId)?.let { existing ->
107:             if (existing[ClaimFiles.claimId] != target.claimId) throw ConflictException("clientRequestId уже использован")
108:             return@tx UploadResult(UploadOutcome.ALREADY_UPLOADED, FileRepository.dto(existing[ClaimFiles.id]))
109:         }
110:         replacesFileId?.let { UploadRules.checkReplaceable(target.claimId, it, target.documentType) }
111:         val accepted = FileRepository.accepted(target.claimId)
112:         accepted.firstOrNull { it.sha256 == file.sha256 }?.let { same -> return@tx recorder.duplicate(target, file, same.id) }
113:         checkLimits(accepted.filterNot { it.id == replacesFileId }, file)
114: 
115:         val key = "${FileRepository.STORED_PREFIX}${target.claimId}/${Uuid.random()}.${file.extension}"
116:         storage.put(key, file.content)
117:         try {
118:             recorder.accepted(target, file, type.isImage, key, replacesFileId)
119:         } catch (e: Throwable) {
120:             runCatching { storage.delete(key) }.exceptionOrNull()?.let(e::addSuppressed)
121:             throw e
122:         }
123:     }
124: 
125:     private fun checkLimits(accepted: List<AcceptedFile>, file: InspectedFile) {
126:         if (accepted.size >= config.maxFilesPerClaim) {
127:             throw ApiException(HttpStatusCode.Conflict, "FILES_LIMIT", "В обращении не больше ${config.maxFilesPerClaim} файлов")
128:         }
129:         if (accepted.sumOf { it.sizeBytes } + file.content.size > config.maxTotalBytesPerClaim) {
130:             throw ApiException(
131:                 HttpStatusCode.Conflict, "FILES_LIMIT",
132:                 "Общий объём файлов обращения — не больше ${config.maxTotalBytesPerClaim / MB} МБ",
133:             )
134:         }
135:     }
136: 
137:     private companion object {
138:         const val MB = 1024 * 1024
139:     }
140: }
````

## File: server/src/main/kotlin/ru/tinsurance/server/jobs/JobQueue.kt
````kotlin
  1: package ru.tinsurance.server.jobs
  2: 
  3: import ru.tinsurance.server.db.BackgroundJobs
  4: import kotlinx.serialization.json.Json
  5: import kotlinx.serialization.json.JsonObject
  6: import kotlinx.serialization.json.jsonObject
  7: import kotlinx.serialization.json.jsonPrimitive
  8: import kotlinx.serialization.json.long
  9: import org.jetbrains.exposed.v1.core.eq
 10: import org.jetbrains.exposed.v1.core.statements.StatementType
 11: import org.jetbrains.exposed.v1.jdbc.JdbcTransaction
 12: import org.jetbrains.exposed.v1.jdbc.insertIgnore
 13: import org.jetbrains.exposed.v1.jdbc.update
 14: import java.time.Duration
 15: import java.time.OffsetDateTime
 16: 
 17: /** Виды фоновых задач (CHECK в background_jobs.type). maxAttempts — всего запусков, включая первый. */
 18: enum class JobType(val maxAttempts: Int) {
 19:     /** 1 запуск + 3 повтора. */
 20:     ANALYZE_IMAGE(4),
 21:     /** Ждёт анализ фото, поэтому запусков много. */
 22:     ROUTE_CLAIM(20),
 23:     SEND_NOTIFICATION(5),
 24: }
 25: 
 26: data class Job(val id: Long, val type: JobType, val payload: JsonObject, val attempts: Int, val maxAttempts: Int, val exhausted: Boolean = false) {
 27:     val isLastAttempt get() = attempts >= maxAttempts
 28:     fun long(field: String): Long = payload.getValue(field).jsonPrimitive.long
 29: }
 30: 
 31: /** Чем закончилась обработка задачи. */
 32: sealed interface JobOutcome {
 33:     data object Done : JobOutcome
 34:     /** Ошибка, после которой стоит повторить (сервис недоступен): попытка засчитывается. */
 35:     data class Retry(val error: String, val delay: Duration) : JobOutcome
 36:     /** Рано выполнять (ждём другие задачи): попытка не засчитывается. */
 37:     data class Later(val delay: Duration) : JobOutcome
 38:     /** Повторять бессмысленно. */
 39:     data class Failed(val error: String) : JobOutcome
 40: }
 41: 
 42: /**
 43:  * Очередь задач в background_jobs. Задача ставится в той же транзакции, что и породившее её изменение,
 44:  * поэтому при сбое не теряется. Несколько воркеров берут задачи без конфликтов: FOR UPDATE SKIP LOCKED.
 45:  */
 46: object JobQueue {
 47:     private val json = Json
 48: 
 49:     /** Внутри транзакции. Пока задача с тем же dedupKey ждёт или выполняется, такая же не ставится. */
 50:     fun enqueue(type: JobType, payload: JsonObject, dedupKey: String?, runAfter: OffsetDateTime = OffsetDateTime.now()) {
 51:         BackgroundJobs.insertIgnore {
 52:             it[BackgroundJobs.type] = type.name
 53:             it[BackgroundJobs.payload] = payload
 54:             it[BackgroundJobs.dedupKey] = dedupKey
 55:             it[status] = "PENDING"
 56:             it[attempts] = 0
 57:             it[maxAttempts] = type.maxAttempts
 58:             it[BackgroundJobs.runAfter] = runAfter
 59:             it[createdAt] = OffsetDateTime.now()
 60:         }
 61:     }
 62: 
 63:     /** Берёт до [limit] готовых задач и помечает их RUNNING за воркером [workerId]. */
 64:     fun claim(tx: JdbcTransaction, workerId: String, limit: Int): List<Job> {
 65:         require(workerId.all { it.isLetterOrDigit() || it == '-' }) { "workerId: только буквы, цифры и дефис" }
 66:         val sql = """
 67:             with ready as (
 68:                 select id, attempts >= max_attempts as exhausted from background_jobs
 69:                  where status = 'PENDING' and run_after <= now()
 70:                  order by run_after, id
 71:                  limit ${limit.coerceIn(1, 100)}
 72:                  for update skip locked
 73:             )
 74:             update background_jobs j
 75:                set status = 'RUNNING', locked_at = now(), locked_by = '$workerId',
 76:                    attempts = j.attempts + case when ready.exhausted then 0 else 1 end
 77:               from ready where j.id = ready.id
 78:             returning j.id, j.type, j.payload::text, j.attempts, j.max_attempts, ready.exhausted
 79:         """.trimIndent()
 80:         return tx.exec(sql, explicitStatementType = StatementType.SELECT) { rs ->
 81:             buildList {
 82:                 while (rs.next()) {
 83:                     val type = JobType.entries.firstOrNull { it.name == rs.getString(2) } ?: continue
 84:                     add(Job(rs.getLong(1), type, json.parseToJsonElement(rs.getString(3)).jsonObject, rs.getInt(4), rs.getInt(5), rs.getBoolean(6)))
 85:                 }
 86:             }
 87:         } ?: emptyList()
 88:     }
 89: 
 90:     fun complete(id: Long) {
 91:         BackgroundJobs.update({ BackgroundJobs.id eq id }) {
 92:             it[status] = "DONE"
 93:             it[finishedAt] = OffsetDateTime.now()
 94:             it[lockedAt] = null
 95:             it[lockedBy] = null
 96:         }
 97:     }
 98: 
 99:     fun retry(id: Long, error: String, delay: Duration) {
100:         BackgroundJobs.update({ BackgroundJobs.id eq id }) {
101:             it[status] = "PENDING"
102:             it[lastError] = error.take(1000)
103:             it[runAfter] = OffsetDateTime.now().plus(delay)
104:             it[lockedAt] = null
105:             it[lockedBy] = null
106:         }
107:     }
108: 
109:     /** Отложить без расхода попытки: счётчик, увеличенный при взятии задачи, возвращается назад. */
110:     fun postpone(tx: JdbcTransaction, id: Long, delay: Duration) {
111:         tx.exec(
112:             "update background_jobs set status = 'PENDING', attempts = greatest(attempts - 1, 0), " +
113:                 "run_after = now() + interval '${delay.toMillis()} milliseconds', locked_at = null, locked_by = null where id = $id",
114:         )
115:     }
116: 
117:     fun fail(id: Long, error: String) {
118:         BackgroundJobs.update({ BackgroundJobs.id eq id }) {
119:             it[status] = "FAILED"
120:             it[lastError] = error.take(1000)
121:             it[finishedAt] = OffsetDateTime.now()
122:             it[lockedAt] = null
123:             it[lockedBy] = null
124:         }
125:     }
126: 
127:     /** Исчерпанные задачи тоже возвращаются: воркер выполнит только giveUp, без новой попытки обработки. */
128:     fun releaseStale(tx: JdbcTransaction, lease: Duration): Int = countUpdated(
129:         tx,
130:         "update background_jobs set status = 'PENDING', run_after = now(), locked_at = null, locked_by = null " +
131:             "where status = 'RUNNING' and locked_at < now() - interval '${lease.toMillis()} milliseconds' returning id",
132:     )
133: 
134:     private fun countUpdated(tx: JdbcTransaction, sql: String): Int =
135:         tx.exec(sql, explicitStatementType = StatementType.SELECT) { rs -> var n = 0; while (rs.next()) n++; n } ?: 0
136: 
137:     /** Разбудить ожидающую задачу [type], у которой в payload поле [field] = [value] (например, ROUTE_CLAIM обращения). */
138:     fun wakeUp(tx: JdbcTransaction, type: JobType, field: String, value: Long) {
139:         require(field.all { it.isLetterOrDigit() })
140:         tx.exec(
141:             "update background_jobs set run_after = now() " +
142:                 "where type = '${type.name}' and status = 'PENDING' and (payload ->> '$field')::bigint = $value",
143:         )
144:     }
145: }
````

## File: server/src/main/kotlin/ru/tinsurance/server/jobs/JobWorker.kt
````kotlin
  1: package ru.tinsurance.server.jobs
  2: 
  3: import ru.tinsurance.server.common.*
  4: import io.ktor.server.config.*
  5: import kotlinx.coroutines.*
  6: import kotlinx.coroutines.sync.Semaphore
  7: import kotlinx.coroutines.sync.withPermit
  8: import org.jetbrains.exposed.v1.jdbc.Database
  9: import org.slf4j.LoggerFactory
 10: import java.time.Duration
 11: import kotlin.uuid.Uuid
 12: 
 13: /** Обработчик задач одного вида. */
 14: interface JobHandler {
 15:     val type: JobType
 16:     suspend fun handle(job: Job): JobOutcome
 17:     /** Попытки исчерпаны или повторять бессмысленно — привести данные в конечное состояние. */
 18:     suspend fun giveUp(job: Job, error: String) {}
 19: }
 20: 
 21: data class WorkerConfig(
 22:     /** false — цикл не запускается (тесты вызывают runReady() сами) */
 23:     val enabled: Boolean,
 24:     val pollInterval: Duration,
 25:     val batchSize: Int,
 26:     /** сколько задач обрабатывается одновременно (в том числе запросов к ML-сервису) */
 27:     val concurrency: Int,
 28:     /** задача RUNNING дольше этого — воркер упал, задача возвращается в очередь */
 29:     val lease: Duration,
 30:     val maintenanceInterval: Duration,
 31: ) {
 32:     companion object {
 33:         fun from(config: ApplicationConfig) = WorkerConfig(
 34:             enabled = config.boolean("jobs.enabled", true),
 35:             pollInterval = config.millis("jobs.pollIntervalMs", 1000),
 36:             batchSize = config.int("jobs.batchSize", 10),
 37:             concurrency = config.int("jobs.concurrency", 4),
 38:             lease = config.seconds("jobs.leaseSeconds", 300),
 39:             maintenanceInterval = config.seconds("jobs.maintenanceSeconds", 60),
 40:         )
 41:     }
 42: }
 43: 
 44: /**
 45:  * Фоновый воркер: берёт готовые задачи из background_jobs и передаёт обработчикам.
 46:  * Ошибка обработчика не роняет воркер — задача повторяется позже; после последней попытки вызывается giveUp.
 47:  */
 48: class JobWorker(
 49:     private val db: Database,
 50:     handlers: List<JobHandler>,
 51:     private val config: WorkerConfig,
 52:     /** периодические проверки: вернуть «зависшие» задачи, поставить пропущенные */
 53:     private val maintenanceTasks: List<suspend () -> Unit> = emptyList(),
 54: ) {
 55:     private val log = LoggerFactory.getLogger(JobWorker::class.java)
 56:     private val handlers = handlers.associateBy { it.type }
 57:     private val permits = Semaphore(config.concurrency)
 58:     val id = "worker-${Uuid.random().toHexString().take(12)}"
 59: 
 60:     /** Обработать все задачи, готовые сейчас; возвращает число обработанных. */
 61:     suspend fun runReady(): Int {
 62:         var processed = 0
 63:         repeat(MAX_ROUNDS) {
 64:             val jobs = db.tx { JobQueue.claim(this, this@JobWorker.id, config.batchSize) }
 65:             if (jobs.isEmpty()) return processed
 66:             coroutineScope { jobs.forEach { job -> launch { permits.withPermit { process(job) } } } }
 67:             processed += jobs.size
 68:         }
 69:         return processed
 70:     }
 71: 
 72:     suspend fun maintenance() {
 73:         val released = db.tx { JobQueue.releaseStale(this, config.lease) }
 74:         if (released > 0) log.warn("Возвращено в очередь зависших задач: $released")
 75:         maintenanceTasks.forEach { it() }
 76:     }
 77: 
 78:     fun start(scope: CoroutineScope): kotlinx.coroutines.Job = scope.launch(Dispatchers.IO + CoroutineName("job-worker")) {
 79:         log.info("Фоновый воркер $id запущен")
 80:         var lastMaintenance = 0L
 81:         while (isActive) {
 82:             try {
 83:                 if (System.currentTimeMillis() - lastMaintenance >= config.maintenanceInterval.toMillis()) {
 84:                     maintenance()
 85:                     lastMaintenance = System.currentTimeMillis()
 86:                 }
 87:                 runReady()
 88:             } catch (e: CancellationException) {
 89:                 throw e
 90:             } catch (e: Exception) {
 91:                 log.error("Ошибка цикла фонового воркера", e)
 92:             }
 93:             delay(config.pollInterval.toMillis())
 94:         }
 95:     }
 96: 
 97:     private suspend fun process(job: Job) {
 98:         val handler = handlers[job.type]
 99:         if (handler == null) {
100:             db.tx { JobQueue.fail(job.id, "Нет обработчика для ${job.type}") }
101:             return
102:         }
103:         if (job.exhausted) {
104:             giveUpAndFail(handler, job, "Воркер не завершил последнюю попытку")
105:             return
106:         }
107:         val outcome = try {
108:             handler.handle(job)
109:         } catch (e: CancellationException) {
110:             throw e
111:         } catch (e: Exception) {
112:             log.warn("Задача ${job.type} #${job.id}: ${e.message}", e)
113:             JobOutcome.Retry(e.message ?: e::class.simpleName.orEmpty(), UNEXPECTED_ERROR_DELAY)
114:         }
115:         when (outcome) {
116:             JobOutcome.Done -> db.tx { JobQueue.complete(job.id) }
117:             is JobOutcome.Later -> db.tx { JobQueue.postpone(this, job.id, outcome.delay) }
118:             is JobOutcome.Retry ->
119:                 if (job.isLastAttempt) giveUpAndFail(handler, job, outcome.error)
120:                 else db.tx { JobQueue.retry(job.id, outcome.error, outcome.delay) }
121:             is JobOutcome.Failed -> giveUpAndFail(handler, job, outcome.error)
122:         }
123:     }
124: 
125:     /** Ошибка в giveUp не должна оставить задачу в RUNNING: она всё равно помечается FAILED. */
126:     private suspend fun giveUpAndFail(handler: JobHandler, job: Job, error: String) {
127:         try {
128:             handler.giveUp(job, error)
129:         } catch (e: CancellationException) {
130:             throw e
131:         } catch (e: Exception) {
132:             log.error("Задача ${job.type} #${job.id}: ошибка при завершении после последней попытки", e)
133:         }
134:         db.tx { JobQueue.fail(job.id, error) }
135:     }
136: 
137:     private companion object {
138:         /** защита от бесконечного цикла, если задачи появляются быстрее, чем обрабатываются */
139:         const val MAX_ROUNDS = 100
140:         val UNEXPECTED_ERROR_DELAY: Duration = Duration.ofSeconds(30)
141:     }
142: }
````

## File: server/src/main/kotlin/ru/tinsurance/server/mobile/MobileClaimQueries.kt
````kotlin
  1: package ru.tinsurance.server.mobile
  2: 
  3: import org.jetbrains.exposed.v1.core.JoinType
  4: import org.jetbrains.exposed.v1.core.ResultRow
  5: import org.jetbrains.exposed.v1.core.SortOrder
  6: import org.jetbrains.exposed.v1.core.and
  7: import org.jetbrains.exposed.v1.core.eq
  8: import org.jetbrains.exposed.v1.jdbc.selectAll
  9: import ru.tinsurance.api.mobile.*
 10: import ru.tinsurance.server.claims.ClaimRules
 11: import ru.tinsurance.server.claims.InfoRequestRepository
 12: import ru.tinsurance.server.claims.ParticipantRepository
 13: import ru.tinsurance.server.common.NotFoundException
 14: import ru.tinsurance.server.common.iso
 15: import ru.tinsurance.server.db.*
 16: import ru.tinsurance.server.files.FileRepository
 17: 
 18: /** Чтение данных для приложения клиента. Вызывается внутри транзакции. */
 19: object MobileClaimQueries {
 20: 
 21:     fun eventTypes(): List<EventTypeDto> =
 22:         EventTypes.selectAll().orderBy(EventTypes.code).map { type ->
 23:             val code = type[EventTypes.code]
 24:             EventTypeDto(
 25:                 code = code,
 26:                 name = type[EventTypes.name],
 27:                 fields = ClaimRules.fields(code).map { FormFieldDto(it.code, it.title, it.kind, it.valueType, it.required) },
 28:                 documents = ClaimRules.documents(code).map {
 29:                     FormDocumentDto(it.documentType, it.name, it.minCount, it.allowedMimeTypes, it.maxSizeBytes)
 30:                 },
 31:             )
 32:         }
 33: 
 34:     fun list(clientId: Long): List<ClaimListItem> {
 35:         val v = ClientClaimListView
 36:         return v.selectAll()
 37:             .where { v.clientId eq clientId }
 38:             .orderBy(v.updatedAt, SortOrder.DESC)
 39:             .map {
 40:                 ClaimListItem(
 41:                     id = it[v.id],
 42:                     claimNumber = it[v.claimNumber],
 43:                     status = it[v.status],
 44:                     statusTitle = it[v.statusTitle],
 45:                     isFinal = it[v.isFinal],
 46:                     eventTypeName = it[v.eventTypeName],
 47:                     eventAt = it[v.eventAt]?.iso(),
 48:                     createdAt = it[v.createdAt].iso(),
 49:                     updatedAt = it[v.updatedAt].iso(),
 50:                     actionRequired = it[v.actionRequired],
 51:                     actionMessage = it[v.actionMessage],
 52:                 )
 53:             }
 54:     }
 55: 
 56:     fun details(clientId: Long, claimId: Long): ClaimDetails {
 57:         val row = Claims
 58:             .join(ClaimStatuses, JoinType.INNER, Claims.status, ClaimStatuses.code)
 59:             .join(Policies, JoinType.LEFT, Claims.policyId, Policies.id)
 60:             .join(EventTypes, JoinType.LEFT, Claims.eventType, EventTypes.code)
 61:             .selectAll()
 62:             .where { (Claims.id eq claimId) and (Claims.clientId eq clientId) }
 63:             .singleOrNull() ?: throw NotFoundException("Обращение не найдено")
 64:         return row.toClaimDetails()
 65:     }
 66: 
 67:     /** Только события, видимые клиенту; внутренняя причина перехода не отдаётся. */
 68:     fun timeline(claimId: Long): List<TimelineEvent> =
 69:         ClaimStatusHistory.join(ClaimStatuses, JoinType.INNER, ClaimStatusHistory.toStatus, ClaimStatuses.code)
 70:             .selectAll()
 71:             .where { (ClaimStatusHistory.claimId eq claimId) and (ClaimStatusHistory.visibleToClient eq true) }
 72:             .orderBy(ClaimStatusHistory.createdAt to SortOrder.ASC, ClaimStatusHistory.id to SortOrder.ASC)
 73:             .map {
 74:                 TimelineEvent(
 75:                     status = it[ClaimStatusHistory.toStatus],
 76:                     title = it[ClaimStatusHistory.clientTitle] ?: it[ClaimStatuses.nameForClient],
 77:                     comment = it[ClaimStatusHistory.clientComment],
 78:                     at = it[ClaimStatusHistory.createdAt].iso(),
 79:                 )
 80:             }
 81: 
 82:     private fun ResultRow.toClaimDetails(): ClaimDetails {
 83:         val claimId = this[Claims.id]
 84:         return ClaimDetails(
 85:             id = claimId,
 86:             claimNumber = this[Claims.claimNumber],
 87:             status = this[Claims.status],
 88:             statusTitle = this[ClaimStatuses.nameForClient],
 89:             isFinal = this[ClaimStatuses.isFinal],
 90:             policyId = this[Claims.policyId],
 91:             policyNumber = getOrNull(Policies.policyNumber),
 92:             eventType = this[Claims.eventType],
 93:             eventTypeName = getOrNull(EventTypes.name),
 94:             eventAt = this[Claims.eventAt]?.iso(),
 95:             eventLocation = this[Claims.eventLocation],
 96:             description = this[Claims.description],
 97:             contactPhone = this[Claims.contactPhone],
 98:             participants = ParticipantRepository.list(claimId),
 99:             details = this[Claims.eventDetails],
100:             createdAt = this[Claims.createdAt].iso(),
101:             updatedAt = this[Claims.updatedAt].iso(),
102:             submittedAt = this[Claims.submittedAt]?.iso(),
103:             openInfoRequest = InfoRequestRepository.list(claimId, onlyOpen = true).firstOrNull(),
104:             files = FileRepository.listDtos(claimId),
105:         )
106:     }
107: }
````

## File: server/src/main/kotlin/ru/tinsurance/server/mobile/MobileClaimService.kt
````kotlin
 1: package ru.tinsurance.server.mobile
 2: 
 3: import kotlinx.serialization.json.JsonObject
 4: import org.jetbrains.exposed.v1.jdbc.Database
 5: import ru.tinsurance.api.PolicyDto
 6: import ru.tinsurance.api.mobile.*
 7: import ru.tinsurance.server.claims.*
 8: import ru.tinsurance.server.common.ConflictException
 9: import ru.tinsurance.server.common.parseRequestId
10: import ru.tinsurance.server.common.tx
11: import ru.tinsurance.server.db.Claims
12: import ru.tinsurance.server.users.UserRepository
13: import java.time.OffsetDateTime
14: 
15: /** API приложения клиента: клиент видит и меняет только свои обращения. */
16: class MobileClaimService(private val db: Database, config: ClaimsConfig = ClaimsConfig.DEFAULT) {
17:     private val submission = ClaimSubmission(config)
18: 
19:     suspend fun activePolicies(clientId: Long): List<PolicyDto> = db.tx { PolicyRepository.active(clientId) }
20: 
21:     suspend fun eventTypes(): List<EventTypeDto> = db.tx { MobileClaimQueries.eventTypes() }
22: 
23:     suspend fun list(clientId: Long): List<ClaimListItem> = db.tx { MobileClaimQueries.list(clientId) }
24: 
25:     suspend fun details(clientId: Long, claimId: Long): ClaimDetails = db.tx { MobileClaimQueries.details(clientId, claimId) }
26: 
27:     suspend fun timeline(clientId: Long, claimId: Long): List<TimelineEvent> = db.tx {
28:         ClaimRepository.findOwned(clientId, claimId)
29:         MobileClaimQueries.timeline(claimId)
30:     }
31: 
32:     suspend fun completeness(clientId: Long, claimId: Long): CompletenessDto = db.tx {
33:         CompletenessChecker.check(ClaimRepository.findOwned(clientId, claimId)).toDto()
34:     }
35: 
36:     /** Возвращает обращение и признак «создано сейчас» (false — повтор того же clientRequestId). */
37:     suspend fun createDraft(clientId: Long, request: CreateClaimRequest): Pair<ClaimDetails, Boolean> {
38:         val requestId = parseRequestId(request.clientRequestId)
39:         val input = ClaimInput.from(request).also(ClaimInputValidator::validate).normalized()
40:         val (claimId, created) = db.tx {
41:             requestId?.let(ClaimRepository::findByRequestId)?.let { existing ->
42:                 if (existing[Claims.clientId] != clientId) throw ConflictException("clientRequestId уже использован")
43:                 return@tx existing[Claims.id] to false
44:             }
45:             ClaimInputValidator.checkReferences(clientId, input)
46:             val details = input.details ?: JsonObject(emptyMap())
47:             ClaimInputValidator.validateDetails(input.eventType, details)
48:             val draft = input.copy(details = details, contactPhone = input.contactPhone ?: UserRepository.phone(clientId))
49: 
50:             val now = OffsetDateTime.now()
51:             val id = ClaimRepository.insertDraft(clientId, draft, requestId, now)
52:             input.participants?.let { ParticipantRepository.replace(id, it) }
53:             ClaimStatusService.recordCreated(id, Actor.client(clientId), now)
54:             id to true
55:         }
56:         return details(clientId, claimId) to created
57:     }
58: 
59:     suspend fun update(clientId: Long, claimId: Long, request: UpdateClaimRequest): ClaimDetails {
60:         val input = ClaimInput.from(request).also(ClaimInputValidator::validate).normalized()
61:         db.tx { ClaimUpdater.update(clientId, claimId, input) }
62:         return details(clientId, claimId)
63:     }
64: 
65:     suspend fun submit(clientId: Long, claimId: Long): ClaimDetails {
66:         db.tx { submission.submit(clientId, claimId) }
67:         return details(clientId, claimId)
68:     }
69: }
````

## File: server/src/main/kotlin/ru/tinsurance/server/mobile/MobileRoutes.kt
````kotlin
 1: package ru.tinsurance.server.mobile
 2: 
 3: import io.ktor.http.*
 4: import io.ktor.server.auth.*
 5: import io.ktor.server.request.*
 6: import io.ktor.server.response.*
 7: import io.ktor.server.routing.*
 8: import ru.tinsurance.api.MobileApi
 9: import ru.tinsurance.api.mobile.CreateClaimRequest
10: import ru.tinsurance.api.mobile.UpdateClaimRequest
11: import ru.tinsurance.server.auth.AUTH_MOBILE
12: import ru.tinsurance.server.auth.AuthService
13: import ru.tinsurance.server.auth.Channel
14: import ru.tinsurance.server.auth.authRoutes
15: import ru.tinsurance.server.auth.user
16: import ru.tinsurance.server.common.longParam
17: import ru.tinsurance.server.files.FileAccessService
18: import ru.tinsurance.server.files.UploadService
19: import ru.tinsurance.server.files.receiveUpload
20: import ru.tinsurance.server.files.respondStoredFile
21: 
22: fun Route.mobileRoutes(auth: AuthService, claims: MobileClaimService, uploads: UploadService, files: FileAccessService) {
23:     authRoutes(auth, Channel.MOBILE, MobileApi.LOGIN, MobileApi.REFRESH, MobileApi.LOGOUT)
24: 
25:     authenticate(AUTH_MOBILE) {
26:         get(MobileApi.ME) { call.respond(auth.me(call.user.userId)) }
27:         get(MobileApi.POLICIES) { call.respond(claims.activePolicies(call.user.userId)) }
28:         get(MobileApi.EVENT_TYPES) { call.respond(claims.eventTypes()) }
29: 
30:         get(MobileApi.CLAIMS) { call.respond(claims.list(call.user.userId)) }
31:         post(MobileApi.CLAIMS) {
32:             val (claim, created) = claims.createDraft(call.user.userId, call.receive<CreateClaimRequest>())
33:             call.respond(if (created) HttpStatusCode.Created else HttpStatusCode.OK, claim)
34:         }
35:         get(MobileApi.CLAIM) { call.respond(claims.details(call.user.userId, call.longParam("id"))) }
36:         patch(MobileApi.CLAIM) {
37:             call.respond(claims.update(call.user.userId, call.longParam("id"), call.receive<UpdateClaimRequest>()))
38:         }
39:         get(MobileApi.CLAIM_COMPLETENESS) { call.respond(claims.completeness(call.user.userId, call.longParam("id"))) }
40:         post(MobileApi.CLAIM_SUBMIT) { call.respond(claims.submit(call.user.userId, call.longParam("id"))) }
41:         get(MobileApi.CLAIM_TIMELINE) { call.respond(claims.timeline(call.user.userId, call.longParam("id"))) }
42: 
43:         // multipart: documentType, file, [clientRequestId], [replacesFileId]; 201 принят, 200 дубль/повтор, 422 отклонён
44:         post(MobileApi.CLAIM_FILES) {
45:             val claimId = call.longParam("id")
46:             uploads.checkCanUpload(call.user.userId, claimId)
47:             val result = call.receiveUpload(uploads.maxFileBytes()).use { form -> uploads.upload(call.user.userId, claimId, form) }
48:             call.respond(result.outcome.status, result.file)
49:         }
50:         delete(MobileApi.CLAIM_FILE) {
51:             uploads.deleteFromDraft(call.user.userId, call.longParam("id"), call.longParam("fileId"))
52:             call.respond(HttpStatusCode.NoContent)
53:         }
54:         get(MobileApi.CLAIM_FILE_CONTENT) {
55:             call.respondStoredFile(files.openForClient(call.user.userId, call.longParam("id"), call.longParam("fileId")))
56:         }
57:     }
58: }
````

## File: server/src/main/kotlin/ru/tinsurance/server/notifications/NotificationPolicy.kt
````kotlin
 1: package ru.tinsurance.server.notifications
 2: 
 3: import ru.tinsurance.api.ClaimStatus
 4: 
 5: object NotificationPolicy {
 6:     private val important = setOf(ClaimStatus.SUBMITTED, ClaimStatus.NEEDS_INFO, ClaimStatus.IN_REVIEW, ClaimStatus.COMPLETED, ClaimStatus.CANCELLED)
 7: 
 8:     fun channels(status: ClaimStatus): List<String> = when {
 9:         status !in important -> emptyList()
10:         status == ClaimStatus.NEEDS_INFO -> listOf("IN_APP", "PUSH", "SMS")
11:         else -> listOf("IN_APP", "PUSH")
12:     }
13: }
````

## File: server/src/main/kotlin/ru/tinsurance/server/notifications/NotificationRepository.kt
````kotlin
 1: package ru.tinsurance.server.notifications
 2: 
 3: import org.jetbrains.exposed.v1.core.*
 4: import org.jetbrains.exposed.v1.jdbc.*
 5: import ru.tinsurance.api.mobile.NotificationDto
 6: import ru.tinsurance.server.db.Notifications as N
 7: import java.time.OffsetDateTime
 8: 
 9: object NotificationRepository {
10:     private fun owned(userId: Long) = (N.userId eq userId) and (N.channel eq "IN_APP")
11: 
12:     fun list(userId: Long, beforeId: Long?, limit: Int, unread: Boolean): List<NotificationDto> =
13:         N.selectAll().where {
14:             owned(userId) and (beforeId?.let { N.id less it } ?: Op.TRUE) and
15:                 (if (unread) N.readAt.isNull() else Op.TRUE)
16:         }.orderBy(N.id, SortOrder.DESC).limit(limit).map { it.dto() }
17: 
18:     fun markRead(userId: Long, id: Long): NotificationDto? {
19:         N.update({ owned(userId) and (N.id eq id) and N.readAt.isNull() }) { it[readAt] = OffsetDateTime.now() }
20:         return N.selectAll().where { owned(userId) and (N.id eq id) }.singleOrNull()?.dto()
21:     }
22: 
23:     private fun ResultRow.dto() = NotificationDto(this[N.id], this[N.claimId], this[N.type], this[N.title],
24:         this[N.body], this[N.createdAt].toString(), this[N.readAt]?.toString())
25: }
````

## File: server/src/main/kotlin/ru/tinsurance/server/notifications/NotificationRoutes.kt
````kotlin
 1: package ru.tinsurance.server.notifications
 2: 
 3: import io.ktor.server.auth.*
 4: import io.ktor.server.response.*
 5: import io.ktor.server.routing.*
 6: import ru.tinsurance.api.MobileApi
 7: import ru.tinsurance.server.auth.AUTH_MOBILE
 8: import ru.tinsurance.server.auth.user
 9: import ru.tinsurance.server.common.*
10: 
11: fun Route.notificationRoutes(service: NotificationService) {
12:     authenticate(AUTH_MOBILE) {
13:         get(MobileApi.NOTIFICATIONS) {
14:             val q = call.request.queryParameters
15:             val limit = q["limit"]?.let { it.toIntOrNull() ?: throw ValidationException("Некорректный limit") } ?: 20
16:             val before = q["beforeId"]?.let { it.toLongOrNull() ?: throw ValidationException("Некорректный beforeId") }
17:             val unread = q["unreadOnly"]?.let { it.toBooleanStrictOrNull() ?: throw ValidationException("Некорректный unreadOnly") } ?: false
18:             call.respond(service.list(call.user.userId, before, limit, unread))
19:         }
20:         post(MobileApi.NOTIFICATION_READ) {
21:             call.respond(service.markRead(call.user.userId, call.longParam("id")))
22:         }
23:     }
24: }
````

## File: server/src/main/kotlin/ru/tinsurance/server/notifications/NotificationSender.kt
````kotlin
 1: package ru.tinsurance.server.notifications
 2: 
 3: import org.slf4j.LoggerFactory
 4: 
 5: fun interface NotificationSender {
 6:     suspend fun send(notificationId: Long, channel: String)
 7: }
 8: 
 9: class SimulatedNotificationSender : NotificationSender {
10:     private val log = LoggerFactory.getLogger(javaClass)
11:     override suspend fun send(notificationId: Long, channel: String) {
12:         log.info("Simulated notification delivery: id={}, channel={}", notificationId, channel)
13:     }
14: }
````

## File: server/src/main/kotlin/ru/tinsurance/server/notifications/NotificationService.kt
````kotlin
 1: package ru.tinsurance.server.notifications
 2: 
 3: import org.jetbrains.exposed.v1.jdbc.Database
 4: import ru.tinsurance.api.mobile.NotificationsPage
 5: import ru.tinsurance.server.common.*
 6: 
 7: class NotificationService(private val db: Database) {
 8:     suspend fun list(userId: Long, beforeId: Long?, limit: Int, unread: Boolean): NotificationsPage {
 9:         if (limit !in 1..100 || (beforeId != null && beforeId <= 0)) throw ValidationException("Некорректные параметры страницы")
10:         return db.tx {
11:             val rows = NotificationRepository.list(userId, beforeId, limit + 1, unread)
12:             NotificationsPage(rows.take(limit), if (rows.size > limit) rows[limit - 1].id else null)
13:         }
14:     }
15: 
16:     suspend fun markRead(userId: Long, id: Long) = db.tx {
17:         NotificationRepository.markRead(userId, id) ?: throw NotFoundException("Уведомление не найдено")
18:     }
19: }
````

## File: server/src/main/kotlin/ru/tinsurance/server/notifications/SendNotificationHandler.kt
````kotlin
 1: package ru.tinsurance.server.notifications
 2: 
 3: import kotlinx.coroutines.CancellationException
 4: import org.jetbrains.exposed.v1.core.eq
 5: import org.jetbrains.exposed.v1.jdbc.*
 6: import ru.tinsurance.server.common.tx
 7: import ru.tinsurance.server.db.Notifications as N
 8: import ru.tinsurance.server.jobs.*
 9: import java.time.Duration
10: import java.time.OffsetDateTime
11: 
12: class SendNotificationHandler(private val db: Database, private val sender: NotificationSender) : JobHandler {
13:     override val type = JobType.SEND_NOTIFICATION
14: 
15:     override suspend fun handle(job: Job): JobOutcome {
16:         val id = job.long("notificationId")
17:         val channel = db.tx {
18:             N.selectAll().where { N.id eq id }.singleOrNull()?.takeIf { it[N.sentAt] == null }?.get(N.channel)
19:         } ?: return JobOutcome.Done
20:         if (channel !in setOf("PUSH", "SMS")) return JobOutcome.Failed("Unsupported delivery channel")
21:         try {
22:             sender.send(id, channel)
23:         } catch (e: CancellationException) {
24:             throw e
25:         } catch (e: Exception) {
26:             return JobOutcome.Retry("Notification delivery failed", Duration.ofSeconds(30L * job.attempts.coerceAtLeast(1)))
27:         }
28:         db.tx { N.update({ N.id eq id }) { it[sentAt] = OffsetDateTime.now() } }
29:         return JobOutcome.Done
30:     }
31: }
````

## File: server/src/main/kotlin/ru/tinsurance/server/notifications/StatusNotifications.kt
````kotlin
 1: package ru.tinsurance.server.notifications
 2: 
 3: import kotlinx.serialization.json.buildJsonObject
 4: import kotlinx.serialization.json.put
 5: import org.jetbrains.exposed.v1.core.eq
 6: import org.jetbrains.exposed.v1.jdbc.insert
 7: import org.jetbrains.exposed.v1.jdbc.select
 8: import ru.tinsurance.api.ClaimStatus
 9: import ru.tinsurance.server.db.*
10: import ru.tinsurance.server.jobs.JobQueue
11: import ru.tinsurance.server.jobs.JobType
12: import java.time.OffsetDateTime
13: 
14: object StatusNotifications {
15:     fun create(claimId: Long, status: ClaimStatus, title: String?, comment: String?, at: OffsetDateTime) {
16:         val channels = NotificationPolicy.channels(status)
17:         if (channels.isEmpty()) return
18:         val userId = Claims.select(Claims.clientId).where { Claims.id eq claimId }.single()[Claims.clientId]
19:         val heading = title ?: ClaimStatuses.select(ClaimStatuses.nameForClient).where { ClaimStatuses.code eq status }.single()[ClaimStatuses.nameForClient]
20:         for (channel in channels) {
21:             val id = Notifications.insert {
22:                 it[Notifications.userId] = userId
23:                 it[Notifications.claimId] = claimId
24:                 it[type] = if (status == ClaimStatus.NEEDS_INFO) "DOCUMENTS_REQUIRED" else "STATUS_CHANGED"
25:                 it[Notifications.title] = heading
26:                 it[body] = comment ?: heading
27:                 it[Notifications.channel] = channel
28:                 it[createdAt] = at
29:                 it[sentAt] = if (channel == "IN_APP") at else null
30:             }[Notifications.id]
31:             if (channel != "IN_APP") JobQueue.enqueue(JobType.SEND_NOTIFICATION,
32:                 buildJsonObject { put("notificationId", id) }, "SEND_NOTIFICATION:$id", at)
33:         }
34:     }
35: }
````

## File: server/src/main/kotlin/ru/tinsurance/server/openapi/ApiDocument.kt
````kotlin
 1: package ru.tinsurance.server.openapi
 2: 
 3: import kotlinx.serialization.serializer
 4: import kotlinx.serialization.json.*
 5: import ru.tinsurance.api.ErrorResponse
 6: 
 7: class ApiDocument {
 8:     val schemas = SchemaRegistry()
 9:     private val paths = linkedMapOf<String, MutableMap<String, JsonElement>>()
10:     inline fun <reified T> schema() = schemas.schema(serializer<T>().descriptor)
11: 
12:     fun operation(method: String, path: String, summary: String, response: JsonObject? = null,
13:         request: JsonObject? = null, codes: List<Int> = listOf(200), public: Boolean = false,
14:         query: List<JsonObject> = emptyList(), multipart: Boolean = false, binary: Boolean = false) {
15:         val security = if (public) JsonArray(emptyList()) else JsonArray(listOf(obj(
16:             (if (path.startsWith("/api/mobile")) "MobileBearer" else "OperatorBearer") to JsonArray(emptyList()))))
17:         val parameters = Regex("\\{([^}]+)}").findAll(path).map {
18:             obj("name" to str(it.groupValues[1]), "in" to str("path"), "required" to JsonPrimitive(true),
19:                 "schema" to obj("type" to str("integer"), "format" to str("int64"), "minimum" to JsonPrimitive(1)))
20:         }.toList() + query
21:         val responses = codes.associate { code -> code.toString() to buildJsonObject {
22:             put("description", if (code == 204) "No content" else "Результат операции")
23:             if (response != null && code != 204) put("content", if (binary) JsonObject(listOf("image/jpeg", "image/png", "application/pdf").associateWith { obj("schema" to response) }) else content(response))
24:         } }.toMutableMap()
25:         responses["default"] = obj("description" to str("Ошибка: 400 — данные, 401 — вход, 403 — права, 404 — ресурс, 409 — конфликт, 413 — размер, 500 — сервер"),
26:             "content" to content(schema<ErrorResponse>()))
27:         if (path.contains("/auth/")) responses["429"] = obj("description" to str("Слишком много попыток. Тело может отсутствовать при ограничении частоты."),
28:             "headers" to obj("Retry-After" to obj("description" to str("Число секунд до повторной попытки"), "schema" to obj("type" to str("string")))))
29:         val operation = buildJsonObject {
30:             put("summary", summary)
31:             put("operationId", method + path.replace(Regex("[^a-zA-Z0-9]"), "_"))
32:             put("tags", strings(if (path.startsWith("/api/mobile")) "Клиент" else if (path.startsWith("/api/operator")) "Оператор и администратор" else "Система"))
33:             put("security", security); put("parameters", JsonArray(parameters)); put("responses", JsonObject(responses))
34:             if (request != null) put("requestBody", obj("required" to JsonPrimitive(true),
35:                 "content" to content(request, if (multipart) "multipart/form-data" else "application/json")))
36:         }
37:         check(paths.getOrPut(path) { linkedMapOf() }.put(method, operation) == null)
38:     }
39: 
40:     fun build() = obj("openapi" to str("3.2.1"),
41:         "info" to obj("title" to str("Т-Страхование Backend API"), "version" to str("1.0.0"),
42:             "description" to str("Вымышленные страховые обращения. Решения о выплатах не принимаются. Даты — ISO 8601. Для мобильного и веб-канала нужны разные JWT; администратор использует веб-вход.")),
43:         "servers" to JsonArray(listOf(obj("url" to str("/")))),
44:         "paths" to JsonObject(paths.mapValues { JsonObject(it.value) }),
45:         "components" to obj("schemas" to JsonObject(schemas.definitions), "securitySchemes" to obj(
46:             "MobileBearer" to bearer("JWT мобильного входа"), "OperatorBearer" to bearer("JWT веб-входа; для dashboard и assign требуется ADMIN"))))
47: 
48:     private fun bearer(description: String) = obj("type" to str("http"), "scheme" to str("bearer"), "bearerFormat" to str("JWT"), "description" to str(description))
49:     private fun content(schema: JsonObject, mime: String = "application/json") = obj(mime to obj("schema" to schema))
50: }
51: 
52: internal fun parameter(name: String, type: String = "string", description: String = "") = obj(
53:     "name" to str(name), "in" to str("query"), "description" to str(description), "schema" to obj("type" to str(type)))
````

## File: server/src/main/kotlin/ru/tinsurance/server/openapi/AuthOperations.kt
````kotlin
 1: package ru.tinsurance.server.openapi
 2: 
 3: import ru.tinsurance.api.*
 4: import ru.tinsurance.api.mobile.*
 5: import ru.tinsurance.api.operator.*
 6: import kotlinx.serialization.json.*
 7: 
 8: internal fun ApiDocument.authOperations() {
 9:     operation("post", MobileApi.LOGIN, "Вход", schema<AuthResponse>(), schema<MobileLoginRequest>(), public = true)
10:     operation("post", MobileApi.REFRESH, "Ротация refresh-токена", schema<AuthResponse>(), schema<RefreshRequest>(), public = true)
11:     operation("post", MobileApi.LOGOUT, "Выход и отзыв сессии", codes = listOf(204))
12:     operation("post", OperatorApi.LOGIN, "Вход", schema<AuthResponse>(), schema<OperatorLoginRequest>(), public = true)
13:     operation("post", OperatorApi.REFRESH, "Ротация refresh-токена", schema<AuthResponse>(), schema<RefreshRequest>(), public = true)
14:     operation("post", OperatorApi.LOGOUT, "Выход и отзыв сессии", codes = listOf(204))
15: }
````

## File: server/src/main/kotlin/ru/tinsurance/server/openapi/MobileOperations.kt
````kotlin
 1: package ru.tinsurance.server.openapi
 2: 
 3: import ru.tinsurance.api.*
 4: import ru.tinsurance.api.mobile.*
 5: import ru.tinsurance.api.operator.*
 6: import kotlinx.serialization.json.*
 7: 
 8: internal fun ApiDocument.mobileOperations() {
 9:     operation("get", MobileApi.ME, "Профиль", schema<UserDto>())
10:     operation("get", MobileApi.POLICIES, "Договоры", schema<List<PolicyDto>>())
11:     operation("get", MobileApi.EVENT_TYPES, "Правила форм и документов", schema<List<EventTypeDto>>())
12:     operation("get", MobileApi.CLAIMS, "Мои обращения", schema<List<ClaimListItem>>())
13:     operation("post", MobileApi.CLAIMS, "Создать черновик; UUID clientRequestId обеспечивает идемпотентность", schema<ClaimDetails>(), schema<CreateClaimRequest>(), codes = listOf(200, 201))
14:     operation("get", MobileApi.CLAIM, "Карточка своего обращения", schema<ClaimDetails>())
15:     operation("patch", MobileApi.CLAIM, "Изменить черновик; при NEEDS_INFO только запрошенные поля; null не изменяет поле", schema<ClaimDetails>(), schema<UpdateClaimRequest>())
16:     operation("get", MobileApi.CLAIM_COMPLETENESS, "Проверка комплектности", schema<CompletenessDto>())
17:     operation("post", MobileApi.CLAIM_SUBMIT, "Отправить обращение; неполный комплект возвращает NEEDS_INFO", schema<ClaimDetails>())
18:     operation("get", MobileApi.CLAIM_TIMELINE, "Временная шкала", schema<List<TimelineEvent>>())
19:     operation("post", MobileApi.NOTIFICATION_READ, "Отметить своё уведомление прочитанным, идемпотентно", schema<NotificationDto>())
20:     operation("get", MobileApi.NOTIFICATIONS, "Центр уведомлений", schema<NotificationsPage>(), query = listOf(
21:         parameter("limit", "integer", "1–100, по умолчанию 20"), parameter("beforeId", "integer", "Курсор nextBeforeId предыдущей страницы"), parameter("unreadOnly", "boolean", "По умолчанию false")))
22:     operation("delete", MobileApi.CLAIM_FILE, "Удалить файл только из DRAFT", codes = listOf(204))
23:     val upload = obj("type" to str("object"), "required" to strings("documentType", "file"), "properties" to obj(
24:         "documentType" to obj("type" to str("string")), "file" to obj("type" to str("string"), "format" to str("binary")),
25:         "clientRequestId" to obj("type" to str("string"), "format" to str("uuid")), "replacesFileId" to obj("type" to str("integer"), "format" to str("int64"))))
26:     operation("post", MobileApi.CLAIM_FILES, "Загрузить JPEG/PNG/PDF: 201 принят, 200 повтор/дубль, 422 отклонён. Лимиты из event-types; замена через replacesFileId", schema<ClaimFileDto>(), upload,
27:         codes = listOf(200, 201, 422), multipart = true)
28:     operation("get", MobileApi.CLAIM_FILE_CONTENT, "Содержимое своего файла (JPEG/PNG/PDF)", obj("type" to str("string"), "format" to str("binary")), binary = true)
29: }
````

## File: server/src/main/kotlin/ru/tinsurance/server/openapi/OpenApiRoutes.kt
````kotlin
 1: package ru.tinsurance.server.openapi
 2: 
 3: import io.ktor.http.ContentType
 4: import io.ktor.server.response.*
 5: import io.ktor.server.routing.*
 6: import ru.tinsurance.server.plugins.HealthResponse
 7: 
 8: internal fun buildOpenApi() = ApiDocument().apply {
 9:     operation("get", "/health", "Состояние сервера и версия схемы", schema<HealthResponse>(), public = true)
10:     authOperations(); mobileOperations(); operatorOperations()
11: }.build()
12: 
13: fun Route.openApiRoutes() {
14:     val document = buildOpenApi().toString()
15:     get("/openapi.json") { call.respondText(document, ContentType.Application.Json) }
16:     get("/swagger") { call.respondRedirect("/swagger/index.html") }
17:     get("/swagger/index.html") {
18:         call.respondText(javaClass.getResource("/openapi/index.html")!!.readText(), ContentType.Text.Html)
19:     }
20:     for ((file, mime) in mapOf("swagger-ui.css" to "text/css", "swagger-ui-bundle.js" to "application/javascript")) {
21:         val bytes = checkNotNull(javaClass.getResourceAsStream("/META-INF/resources/webjars/swagger-ui/5.34.1/$file")).use { it.readBytes() }
22:         get("/swagger/$file") { call.respondBytes(bytes, ContentType.parse(mime)) }
23:     }
24: }
````

## File: server/src/main/kotlin/ru/tinsurance/server/openapi/OperatorOperations.kt
````kotlin
 1: package ru.tinsurance.server.openapi
 2: 
 3: import ru.tinsurance.api.*
 4: import ru.tinsurance.api.mobile.*
 5: import ru.tinsurance.api.operator.*
 6: import kotlinx.serialization.json.*
 7: 
 8: internal fun ApiDocument.operatorOperations() {
 9:     operation("get", OperatorApi.ME, "Профиль", schema<UserDto>())
10:     operation("get", OperatorApi.OPERATORS, "Список операторов (ADMIN)", schema<List<OperatorDto>>())
11:     operation("get", OperatorApi.DIRECTIONS, "Направления", schema<List<DirectionDto>>())
12:     operation("get", OperatorApi.CLAIM, "Карточка обращения кроме DRAFT", schema<ClaimCard>())
13:     operation("put", OperatorApi.ME_AVAILABILITY, "Изменить свою смену (OPERATOR)", schema<UserDto>(), schema<AvailabilityRequest>())
14:     operation("post", OperatorApi.CLAIM_TAKE, "Взять обращение (OPERATOR)", schema<ClaimCard>())
15:     operation("post", OperatorApi.CLAIM_START_REVIEW, "Начать рассмотрение своего обращения", schema<ClaimCard>())
16:     operation("post", OperatorApi.CLAIM_RELEASE, "Вернуть в очередь", schema<ClaimCard>(), schema<ReleaseClaimRequest>())
17:     operation("post", OperatorApi.CLAIM_ASSIGN, "Назначить или переназначить (ADMIN)", schema<ClaimCard>(), schema<AssignClaimRequest>())
18:     operation("post", OperatorApi.CLAIM_DECISION_CONFIRM, "Подтвердить DAMAGE, ROUTING или PRIORITY", schema<ClaimCard>(), schema<ConfirmDecisionRequest>())
19:     operation("post", OperatorApi.CLAIM_DECISION_OVERRIDE, "Исправить DAMAGE, ROUTING или PRIORITY с причиной; история сохраняется", schema<ClaimCard>(), schema<OverrideDecisionRequest>())
20:     operation("post", OperatorApi.CLAIM_REQUEST_MATERIALS, "Запросить материалы из IN_REVIEW; ровно documentType или fieldName в каждом item", schema<ClaimCard>(), schema<RequestMaterialsRequest>())
21:     operation("put", OperatorApi.CLAIM_REVIEW_RESULT, "Сохранить итог рассмотрения своего обращения", schema<ClaimCard>(), schema<ReviewResultRequest>())
22:     operation("post", OperatorApi.CLAIM_COMPLETE, "Завершить после итога текущего рассмотрения", schema<ClaimCard>())
23:     operation("post", OperatorApi.CLAIM_CANCEL, "Отменить с внутренней причиной и комментарием клиенту", schema<ClaimCard>(), schema<CancelClaimRequest>())
24:     operation("get", OperatorApi.DASHBOARD, "Нагрузка и показатели (только ADMIN); секунды, доли 0–1, все время", schema<DashboardDto>())
25:     operation("get", OperatorApi.QUEUE, "Очередь обращений", schema<Page<QueueItem>>(), query = listOf(
26:         parameter("status", description = "Статусы через запятую; допускается повтор параметра"), parameter("direction"), parameter("minPriority", "integer", "1–3"),
27:         parameter("assigned", description = "me или none"), parameter("assignedTo", "integer"), parameter("eventType"),
28:         parameter("createdFrom", description = "YYYY-MM-DD включительно"), parameter("createdTo", description = "YYYY-MM-DD включительно"),
29:         parameter("tz", description = "IANA, например Asia/Krasnoyarsk"), parameter("overdue", "boolean"), parameter("manualReview", "boolean"),
30:         parameter("search"), parameter("limit", "integer", "1–200, по умолчанию 50"), parameter("offset", "integer", "По умолчанию 0")))
31:     operation("get", OperatorApi.CLAIM_FILE_CONTENT, "Содержимое файла обращения (JPEG/PNG/PDF)", obj("type" to str("string"), "format" to str("binary")), binary = true)
32: }
````

## File: server/src/main/kotlin/ru/tinsurance/server/openapi/SchemaRegistry.kt
````kotlin
 1: package ru.tinsurance.server.openapi
 2: 
 3: import kotlinx.serialization.ExperimentalSerializationApi
 4: import kotlinx.serialization.descriptors.*
 5: import kotlinx.serialization.json.*
 6: 
 7: internal fun obj(vararg pairs: Pair<String, JsonElement>) = JsonObject(mapOf(*pairs))
 8: internal fun str(value: String) = JsonPrimitive(value)
 9: internal fun strings(vararg values: String) = JsonArray(values.map(::str))
10: 
11: @OptIn(ExperimentalSerializationApi::class)
12: class SchemaRegistry {
13:     val definitions = linkedMapOf<String, JsonElement>()
14: 
15:     fun schema(d: SerialDescriptor): JsonObject {
16:         val plain = when {
17:             d.serialName.removeSuffix("?") == "kotlinx.serialization.json.JsonObject" -> obj("type" to str("object"), "additionalProperties" to JsonPrimitive(true))
18:             d.serialName.startsWith("kotlinx.serialization.json.") -> obj()
19:             d.kind is PrimitiveKind -> primitive(d.kind)
20:             d.kind == SerialKind.ENUM -> obj("type" to str("string"), "enum" to JsonArray((0 until d.elementsCount).map { str(d.getElementName(it)) }))
21:             d.kind == StructureKind.LIST -> obj("type" to str("array"), "items" to schema(d.getElementDescriptor(0)))
22:             d.kind == StructureKind.MAP -> obj("type" to str("object"), "additionalProperties" to schema(d.getElementDescriptor(1)))
23:             d.kind == StructureKind.CLASS -> reference(d)
24:             else -> error("Unsupported OpenAPI descriptor: ${d.serialName}")
25:         }
26:         return if (d.isNullable) obj("anyOf" to JsonArray(listOf(plain, obj("type" to str("null"))))) else plain
27:     }
28: 
29:     private fun reference(d: SerialDescriptor): JsonObject {
30:         val name = d.serialName.removeSuffix("?").substringAfterLast('.')
31:         if (name !in definitions) {
32:             definitions[name] = obj()
33:             val properties = (0 until d.elementsCount).associate { d.getElementName(it) to schema(d.getElementDescriptor(it)) }
34:             val required = (0 until d.elementsCount).filter { !d.isElementOptional(it) }.map { str(d.getElementName(it)) }
35:             definitions[name] = obj("type" to str("object"), "properties" to JsonObject(properties), "required" to JsonArray(required))
36:         }
37:         return obj("\$ref" to str("#/components/schemas/$name"))
38:     }
39: 
40:     private fun primitive(kind: SerialKind): JsonObject = when (kind) {
41:         PrimitiveKind.BOOLEAN -> obj("type" to str("boolean"))
42:         PrimitiveKind.LONG -> obj("type" to str("integer"), "format" to str("int64"))
43:         PrimitiveKind.INT, PrimitiveKind.SHORT, PrimitiveKind.BYTE -> obj("type" to str("integer"), "format" to str("int32"))
44:         PrimitiveKind.FLOAT, PrimitiveKind.DOUBLE -> obj("type" to str("number"))
45:         else -> obj("type" to str("string"))
46:     }
47: }
````

## File: server/src/main/kotlin/ru/tinsurance/server/operator/actions/MaterialsRequestValidator.kt
````kotlin
 1: package ru.tinsurance.server.operator.actions
 2: 
 3: import org.jetbrains.exposed.v1.core.ResultRow
 4: import ru.tinsurance.api.FileStatus
 5: import ru.tinsurance.api.operator.RequestMaterialsRequest
 6: import ru.tinsurance.server.claims.ClaimRules
 7: import ru.tinsurance.server.common.ValidationException
 8: import ru.tinsurance.server.db.ClaimFiles
 9: import ru.tinsurance.server.db.Claims
10: import ru.tinsurance.server.files.FileRepository
11: 
12: object MaterialsRequestValidator {
13:     fun text(value: String, field: String): String = value.trim().also {
14:         if (it.isEmpty() || it.length > 4000) throw ValidationException("$field: от 1 до 4000 символов")
15:     }
16: 
17:     fun validate(claim: ResultRow, request: RequestMaterialsRequest, maxFiles: Int) {
18:         text(request.message, "message")
19:         if (request.items.isEmpty() || request.items.size > 30) throw ValidationException("items: от 1 до 30 пунктов")
20:         val fields = claim[Claims.eventType]?.let { ClaimRules.fields(it).map { f -> f.code }.toSet() }.orEmpty()
21:         val keys = mutableSetOf<String>()
22:         request.items.forEach { item ->
23:             text(item.comment, "comment")
24:             if ((item.documentType == null) == (item.fieldName == null)) {
25:                 throw ValidationException("Укажите documentType или fieldName")
26:             }
27:             if (item.minCount !in 1..maxFiles) throw ValidationException("Некорректное minCount")
28:             val key = if (item.fieldName != null) {
29:                 if (item.fieldName !in fields || item.fileId != null || item.minCount != 1) {
30:                     throw ValidationException("Некорректный запрос поля")
31:                 }
32:                 "field:${item.fieldName}"
33:             } else {
34:                 if (FileRepository.documentType(item.documentType!!) == null) throw ValidationException("Неизвестный тип документа")
35:                 if (item.fileId != null) {
36:                     val file = FileRepository.find(claim[Claims.id], item.fileId!!)
37:                         ?: throw ValidationException("Файл не принадлежит обращению")
38:                     if (file[ClaimFiles.status] !in setOf(FileStatus.ACCEPTED, FileStatus.REJECTED) ||
39:                         file[ClaimFiles.documentType] != item.documentType || item.minCount != 1) {
40:                         throw ValidationException("Некорректный запрос замены файла")
41:                     }
42:                     "file:${item.fileId}"
43:                 } else "document:${item.documentType}"
44:             }
45:             if (!keys.add(key)) throw ValidationException("Повторяющийся пункт запроса")
46:         }
47:         val files = FileRepository.rows(claim[Claims.id])
48:         val additions = request.items.sumOf { item ->
49:             when {
50:                 item.fieldName != null -> 0
51:                 item.fileId == null -> item.minCount
52:                 files[item.fileId]?.get(ClaimFiles.status) == FileStatus.REJECTED -> 1
53:                 else -> 0
54:             }
55:         }
56:         if (files.values.count { it[ClaimFiles.status] == FileStatus.ACCEPTED } + additions > maxFiles) {
57:             throw ValidationException("Запрос превышает лимит файлов обращения")
58:         }
59:     }
60: }
````

## File: server/src/main/kotlin/ru/tinsurance/server/operator/actions/OperatorActionRoutes.kt
````kotlin
 1: package ru.tinsurance.server.operator.actions
 2: 
 3: import io.ktor.server.request.*
 4: import io.ktor.server.response.*
 5: import io.ktor.server.routing.*
 6: import ru.tinsurance.api.OperatorApi
 7: import ru.tinsurance.api.operator.*
 8: import ru.tinsurance.server.auth.actor
 9: import ru.tinsurance.server.auth.user
10: import ru.tinsurance.server.common.longParam
11: 
12: fun Route.operatorActionRoutes(actions: OperatorActionsService) {
13:     post(OperatorApi.CLAIM_REQUEST_MATERIALS) {
14:         call.respond(actions.requestMaterials(call.user.actor, call.longParam("id"), call.receive<RequestMaterialsRequest>()))
15:     }
16:     put(OperatorApi.CLAIM_REVIEW_RESULT) {
17:         call.respond(actions.reviewResult(call.user.actor, call.longParam("id"), call.receive<ReviewResultRequest>()))
18:     }
19:     post(OperatorApi.CLAIM_COMPLETE) {
20:         call.respond(actions.complete(call.user.actor, call.longParam("id")))
21:     }
22:     post(OperatorApi.CLAIM_CANCEL) {
23:         call.respond(actions.cancel(call.user.actor, call.longParam("id"), call.receive<CancelClaimRequest>()))
24:     }
25: }
````

## File: server/src/main/kotlin/ru/tinsurance/server/operator/actions/OperatorActionsService.kt
````kotlin
 1: package ru.tinsurance.server.operator.actions
 2: 
 3: import kotlinx.serialization.json.*
 4: import org.jetbrains.exposed.v1.core.ResultRow
 5: import org.jetbrains.exposed.v1.jdbc.Database
 6: import ru.tinsurance.api.*
 7: import ru.tinsurance.api.operator.*
 8: import ru.tinsurance.server.operator.ClaimCardQueries
 9: import ru.tinsurance.server.assignment.AutoAssigner
10: import ru.tinsurance.server.claims.*
11: import ru.tinsurance.server.common.*
12: import ru.tinsurance.server.db.*
13: import java.time.OffsetDateTime
14: 
15: class OperatorActionsService(
16:     private val db: Database,
17:     private val claimsConfig: ClaimsConfig,
18:     private val maxFiles: Int,
19:     private val autoAssigner: AutoAssigner,
20: ) {
21:     suspend fun requestMaterials(actor: Actor, claimId: Long, request: RequestMaterialsRequest): ClaimCard = db.tx {
22:         val claim = inReview(actor, claimId)
23:         MaterialsRequestValidator.validate(claim, request, maxFiles)
24:         val now = OffsetDateTime.now()
25:         InfoRequestRepository.closeOpen(claimId, InfoRequestStatus.CANCELLED, now)
26:         val id = ManualMaterialsRepository.create(claimId, actor.id!!, request, claimsConfig.infoRequestDueDays, now)
27:         ClaimStatusService.transition(claimId, ClaimStatus.IN_REVIEW, ClaimStatus.NEEDS_INFO, actor,
28:             clientComment = request.message.trim(), at = now)
29:         AuditWriter.record(claimId, AuditEntity.CLAIM, claimId, "REQUEST_MATERIALS", actor,
30:             newValue = buildJsonObject { put("requestId", id) }, at = now)
31:         autoAssigner.fillOperator(actor.id)
32:         ClaimCardQueries.card(claimId)
33:     }
34: 
35:     suspend fun reviewResult(actor: Actor, claimId: Long, request: ReviewResultRequest): ClaimCard = db.tx {
36:         inReview(actor, claimId)
37:         val summary = MaterialsRequestValidator.text(request.summary, "summary")
38:         val clientComment = MaterialsRequestValidator.text(request.clientComment, "clientComment")
39:         val value = buildJsonObject { put("summary", summary); put("clientComment", clientComment) }
40:         val previous = ClaimDecisionWriter.current(claimId, DecisionKind.REVIEW_RESULT)?.get(ClaimDecisions.value)
41:         val id = ClaimDecisionWriter.overrideBy(claimId, DecisionKind.REVIEW_RESULT, value, summary, actor.id!!, OffsetDateTime.now())
42:         AuditWriter.record(claimId, AuditEntity.DECISION, id, "REVIEW_RESULT", actor, newValue = value, oldValue = previous)
43:         ClaimCardQueries.card(claimId)
44:     }
45: 
46:     suspend fun complete(actor: Actor, claimId: Long): ClaimCard = db.tx {
47:         val claim = inReview(actor, claimId)
48:         val result = ClaimDecisionWriter.current(claimId, DecisionKind.REVIEW_RESULT)
49:             ?.takeIf { it[ClaimDecisions.createdAt] >= claim[Claims.statusChangedAt] }
50:             ?: throw ConflictException("Сначала сохраните итог текущего рассмотрения")
51:         if (ManualMaterialsRepository.open(claimId) != null) throw ConflictException("Запрос материалов ещё открыт")
52:         val message = (result[ClaimDecisions.value] as JsonObject).getValue("clientComment").jsonPrimitive.content
53:         ClaimStatusService.transition(claimId, ClaimStatus.IN_REVIEW, ClaimStatus.COMPLETED, actor, clientComment = message)
54:         autoAssigner.fillOperator(actor.id!!)
55:         ClaimCardQueries.card(claimId)
56:     }
57: 
58:     suspend fun cancel(actor: Actor, claimId: Long, request: CancelClaimRequest): ClaimCard = db.tx {
59:         val claim = lock(claimId)
60:         if (actor.type != ActorType.ADMIN && (actor.type != ActorType.OPERATOR || claim[Claims.assignedOperatorId] != actor.id)) {
61:             throw ForbiddenException("Закрыть обращение может назначенный оператор или администратор")
62:         }
63:         val reason = MaterialsRequestValidator.text(request.reason, "reason")
64:         val comment = MaterialsRequestValidator.text(request.clientComment, "clientComment")
65:         val now = OffsetDateTime.now()
66:         ClaimStatusService.transition(claimId, claim[Claims.status], ClaimStatus.CANCELLED, actor,
67:             reason = reason, clientComment = comment, at = now)
68:         InfoRequestRepository.closeOpen(claimId, InfoRequestStatus.CANCELLED, now)
69:         claim[Claims.assignedOperatorId]?.let { autoAssigner.fillOperator(it) }
70:         ClaimCardQueries.card(claimId)
71:     }
72: 
73:     private fun lock(claimId: Long): ResultRow = ClaimRepository.findForUpdate(claimId)
74:         ?.takeIf { it[Claims.status] != ClaimStatus.DRAFT } ?: throw NotFoundException("Обращение не найдено")
75: 
76:     private fun inReview(actor: Actor, claimId: Long): ResultRow {
77:         val claim = lock(claimId)
78:         if (actor.type != ActorType.OPERATOR || claim[Claims.assignedOperatorId] != actor.id) {
79:             throw ForbiddenException("Действие доступно назначенному оператору")
80:         }
81:         if (claim[Claims.status] != ClaimStatus.IN_REVIEW) throw ConflictException("Сначала начните рассмотрение обращения")
82:         return claim
83:     }
84: }
````

## File: server/src/main/kotlin/ru/tinsurance/server/operator/ClaimCardQueries.kt
````kotlin
  1: package ru.tinsurance.server.operator
  2: 
  3: import org.jetbrains.exposed.v1.core.*
  4: import org.jetbrains.exposed.v1.jdbc.select
  5: import org.jetbrains.exposed.v1.jdbc.selectAll
  6: import ru.tinsurance.api.ClaimStatus
  7: import ru.tinsurance.api.FileStatus
  8: import ru.tinsurance.api.MatchType
  9: import ru.tinsurance.api.operator.*
 10: import ru.tinsurance.server.analysis.ImageAnalysisRepository
 11: import ru.tinsurance.server.analysis.toImageAnalysisDto
 12: import ru.tinsurance.server.claims.InfoRequestRepository
 13: import ru.tinsurance.server.claims.ParticipantRepository
 14: import ru.tinsurance.server.claims.PolicyRepository
 15: import ru.tinsurance.server.common.NotFoundException
 16: import ru.tinsurance.server.common.iso
 17: import ru.tinsurance.server.db.*
 18: import ru.tinsurance.server.files.FileRepository
 19: import ru.tinsurance.server.users.UserRepository
 20: import java.time.OffsetDateTime
 21: 
 22: /** Карточка обращения для оператора. Вызывается внутри транзакции. */
 23: object ClaimCardQueries {
 24: 
 25:     fun card(claimId: Long): ClaimCard {
 26:         val row = Claims
 27:             .join(ClaimStatuses, JoinType.INNER, Claims.status, ClaimStatuses.code)
 28:             .join(EventTypes, JoinType.LEFT, Claims.eventType, EventTypes.code)
 29:             .selectAll()
 30:             .where { (Claims.id eq claimId) and (Claims.status neq ClaimStatus.DRAFT) }
 31:             .singleOrNull() ?: throw NotFoundException("Обращение не найдено")
 32: 
 33:         val decisions = ClaimDecisions.selectAll().where { ClaimDecisions.claimId eq claimId }.orderBy(ClaimDecisions.id).toList()
 34:         val history = ClaimStatusHistory.selectAll().where { ClaimStatusHistory.claimId eq claimId }
 35:             .orderBy(ClaimStatusHistory.createdAt to SortOrder.ASC, ClaimStatusHistory.id to SortOrder.ASC).toList()
 36:         val comments = ClaimComments.selectAll().where { ClaimComments.claimId eq claimId }.orderBy(ClaimComments.id).toList()
 37:         val names = UserRepository.namesByIds(
 38:             decisions.mapNotNull { it[ClaimDecisions.createdBy] } +
 39:                 history.mapNotNull { it[ClaimStatusHistory.actorId] } +
 40:                 comments.map { it[ClaimComments.authorId] }
 41:         )
 42: 
 43:         val statusChangedAt = row[Claims.statusChangedAt]
 44:         val dueAt = row[ClaimStatuses.slaHours]?.let { statusChangedAt.plusHours(it.toLong()) }
 45:         return ClaimCard(
 46:             id = row[Claims.id],
 47:             claimNumber = row[Claims.claimNumber],
 48:             status = row[Claims.status],
 49:             statusTitle = row[ClaimStatuses.nameForClient],
 50:             eventType = row[Claims.eventType],
 51:             eventTypeName = row.getOrNull(EventTypes.name),
 52:             eventAt = row[Claims.eventAt]?.iso(),
 53:             eventLocation = row[Claims.eventLocation],
 54:             description = row[Claims.description],
 55:             contactPhone = row[Claims.contactPhone],
 56:             directionCode = row[Claims.directionCode],
 57:             priority = row[Claims.priority]?.toInt(),
 58:             requiresManualReview = row[Claims.requiresManualReview],
 59:             assignedOperator = row[Claims.assignedOperatorId]?.let(UserRepository::get),
 60:             duplicateOfClaimId = row[Claims.duplicateOfClaimId],
 61:             statusChangedAt = statusChangedAt.iso(),
 62:             dueAt = dueAt?.iso(),
 63:             isOverdue = dueAt?.isBefore(OffsetDateTime.now()) ?: false,
 64:             details = row[Claims.eventDetails],
 65:             submittedAt = row[Claims.submittedAt]?.iso(),
 66:             createdAt = row[Claims.createdAt].iso(),
 67:             updatedAt = row[Claims.updatedAt].iso(),
 68:             version = row[Claims.version],
 69:             client = UserRepository.get(row[Claims.clientId]),
 70:             policy = row[Claims.policyId]?.let(PolicyRepository::find),
 71:             participants = ParticipantRepository.list(claimId),
 72:             files = files(claimId),
 73:             decisions = decisions.map { it.toDecisionDto(names) },
 74:             history = history.map { it.toStatusHistoryDto(names) },
 75:             comments = comments.map { it.toCommentDto(names) },
 76:             infoRequests = InfoRequestRepository.list(claimId, onlyOpen = false),
 77:         )
 78:     }
 79: 
 80:     /** Файлы с последним результатом анализа и совпадениями в других обращениях. */
 81:     private fun files(claimId: Long): List<OperatorFileDto> {
 82:         val files = FileRepository.listDtos(claimId)
 83:         if (files.isEmpty()) return emptyList()
 84:         val rows = FileRepository.rows(claimId)
 85:         val similar = similarElsewhere(claimId, rows.values)
 86:         val analyses = ImageAnalysisRepository.latestByFile(files.map { it.id })
 87:         return files.map { file ->
 88:             OperatorFileDto(
 89:                 file = file,
 90:                 analysisStatus = rows.getValue(file.id)[ClaimFiles.analysisStatus],
 91:                 analysis = analyses[file.id]?.toImageAnalysisDto(),
 92:                 foundInOtherClaim = similar[file.id],
 93:             )
 94:         }
 95:     }
 96: 
 97:     private fun similarElsewhere(claimId: Long, files: Collection<ResultRow>): Map<Long, SimilarFileDto> {
 98:         val links = files.filter { it[ClaimFiles.status] != FileStatus.DUPLICATE }
 99:             .mapNotNull { row -> row[ClaimFiles.duplicateOfFileId]?.let { row to it } }
100:         if (links.isEmpty()) return emptyMap()
101:         val targets = ClaimFiles.join(Claims, JoinType.INNER, ClaimFiles.claimId, Claims.id)
102:             .select(ClaimFiles.id, ClaimFiles.sha256, Claims.id, Claims.claimNumber)
103:             .where { (ClaimFiles.id inList links.map { it.second }) and (Claims.id neq claimId) }
104:             .associateBy { it[ClaimFiles.id] }
105:         return links.mapNotNull { (row, targetId) ->
106:             val target = targets[targetId] ?: return@mapNotNull null
107:             row[ClaimFiles.id] to SimilarFileDto(
108:                 claimId = target[Claims.id],
109:                 claimNumber = target[Claims.claimNumber],
110:                 fileId = targetId,
111:                 match = if (target[ClaimFiles.sha256] == row[ClaimFiles.sha256]) MatchType.EXACT else MatchType.SIMILAR,
112:             )
113:         }.toMap()
114:     }
115: 
116:     private fun ResultRow.toDecisionDto(names: Map<Long, String>) = DecisionDto(
117:         id = this[ClaimDecisions.id],
118:         kind = this[ClaimDecisions.kind],
119:         source = this[ClaimDecisions.decisionSource],
120:         action = this[ClaimDecisions.action],
121:         value = this[ClaimDecisions.value],
122:         confidence = this[ClaimDecisions.confidence],
123:         reason = this[ClaimDecisions.reason],
124:         ruleVersion = this[ClaimDecisions.ruleVersion],
125:         supersedesId = this[ClaimDecisions.supersedesId],
126:         isCurrent = this[ClaimDecisions.isCurrent],
127:         createdBy = this[ClaimDecisions.createdBy]?.let(names::get),
128:         createdAt = this[ClaimDecisions.createdAt].iso(),
129:     )
130: 
131:     private fun ResultRow.toStatusHistoryDto(names: Map<Long, String>) = StatusHistoryDto(
132:         fromStatus = this[ClaimStatusHistory.fromStatus],
133:         toStatus = this[ClaimStatusHistory.toStatus],
134:         actorType = this[ClaimStatusHistory.actorType],
135:         actorName = this[ClaimStatusHistory.actorId]?.let(names::get),
136:         reason = this[ClaimStatusHistory.reason],
137:         clientTitle = this[ClaimStatusHistory.clientTitle],
138:         clientComment = this[ClaimStatusHistory.clientComment],
139:         visibleToClient = this[ClaimStatusHistory.visibleToClient],
140:         at = this[ClaimStatusHistory.createdAt].iso(),
141:     )
142: 
143:     private fun ResultRow.toCommentDto(names: Map<Long, String>) = CommentDto(
144:         id = this[ClaimComments.id],
145:         authorName = names[this[ClaimComments.authorId]].orEmpty(),
146:         visibility = this[ClaimComments.visibility],
147:         body = this[ClaimComments.body],
148:         createdAt = this[ClaimComments.createdAt].iso(),
149:     )
150: }
````

## File: server/src/main/kotlin/ru/tinsurance/server/operator/ClaimWorkAccess.kt
````kotlin
 1: package ru.tinsurance.server.operator
 2: 
 3: import org.jetbrains.exposed.v1.core.ResultRow
 4: import ru.tinsurance.api.ActorType
 5: import ru.tinsurance.api.ClaimStatus
 6: import ru.tinsurance.server.claims.Actor
 7: import ru.tinsurance.server.common.ConflictException
 8: import ru.tinsurance.server.common.ForbiddenException
 9: import ru.tinsurance.server.db.Claims
10: 
11: /** Кто из сотрудников может менять обращение. */
12: object ClaimWorkAccess {
13:     private val IN_WORK = setOf(ClaimStatus.ASSIGNED, ClaimStatus.IN_REVIEW)
14:     private val ADMIN_EDITABLE = IN_WORK + ClaimStatus.QUEUED
15: 
16:     /** Оператор — только назначенное ему обращение в работе; администратор — также обращения в очереди. */
17:     fun requireCanEdit(claim: ResultRow, actor: Actor) {
18:         val status = claim[Claims.status]
19:         when (actor.type) {
20:             ActorType.ADMIN ->
21:                 if (status !in ADMIN_EDITABLE) throw ConflictException("Обращение в статусе $status изменить нельзя")
22:             ActorType.OPERATOR -> {
23:                 if (status !in IN_WORK || claim[Claims.assignedOperatorId] != actor.id) {
24:                     throw ForbiddenException("Изменять обращение может оператор, которому оно назначено")
25:                 }
26:             }
27:             else -> throw ForbiddenException("Недостаточно прав")
28:         }
29:     }
30: }
````

## File: server/src/main/kotlin/ru/tinsurance/server/operator/DecisionOverride.kt
````kotlin
 1: package ru.tinsurance.server.operator
 2: 
 3: import kotlinx.serialization.json.JsonObject
 4: import kotlinx.serialization.json.buildJsonObject
 5: import kotlinx.serialization.json.put
 6: import org.jetbrains.exposed.v1.core.eq
 7: import org.jetbrains.exposed.v1.jdbc.update
 8: import ru.tinsurance.api.DecisionKind
 9: import ru.tinsurance.api.operator.OverrideDecisionRequest
10: import ru.tinsurance.server.claims.DirectionRepository
11: import ru.tinsurance.server.common.ValidationException
12: import ru.tinsurance.server.db.Claims
13: import ru.tinsurance.server.routing.RoutingRules
14: 
15: /** Новое значение решения из запроса оператора и его применение к обращению. Внутри транзакции. */
16: object DecisionOverride {
17:     private val PRIORITIES = 1..3
18: 
19:     fun value(request: OverrideDecisionRequest): JsonObject = when (request.kind) {
20:         DecisionKind.PRIORITY -> {
21:             val priority = request.priority ?: throw ValidationException("Укажите priority")
22:             if (priority !in PRIORITIES) throw ValidationException("priority: от ${PRIORITIES.first} до ${PRIORITIES.last}")
23:             buildJsonObject { put("priority", priority) }
24:         }
25:         DecisionKind.ROUTING -> {
26:             val direction = request.direction?.trim()?.takeIf { it.isNotEmpty() } ?: throw ValidationException("Укажите direction")
27:             if (!DirectionRepository.exists(direction)) throw ValidationException("Неизвестное направление: $direction")
28:             buildJsonObject {
29:                 put("direction", direction)
30:                 put("manualReview", direction == RoutingRules.MANUAL_REVIEW)
31:             }
32:         }
33:         DecisionKind.DAMAGE -> {
34:             val damage = request.damageType ?: throw ValidationException("Укажите damageType")
35:             buildJsonObject { put("damageType", damage.name) }
36:         }
37:         else -> throw ValidationException("Оператор подтверждает или исправляет только DAMAGE, ROUTING и PRIORITY")
38:     }
39: 
40:     /** Направление и приоритет хранятся и в самом обращении — по ним строится очередь. */
41:     fun applyToClaim(claimId: Long, request: OverrideDecisionRequest) {
42:         when (request.kind) {
43:             DecisionKind.PRIORITY -> Claims.update({ Claims.id eq claimId }) { it[priority] = request.priority!!.toShort() }
44:             DecisionKind.ROUTING -> {
45:                 val direction = request.direction!!.trim()
46:                 Claims.update({ Claims.id eq claimId }) {
47:                     it[directionCode] = direction
48:                     it[requiresManualReview] = direction == RoutingRules.MANUAL_REVIEW
49:                 }
50:             }
51:             else -> Unit
52:         }
53:     }
54: }
````

## File: server/src/main/kotlin/ru/tinsurance/server/operator/DecisionReviewService.kt
````kotlin
 1: package ru.tinsurance.server.operator
 2: 
 3: import kotlinx.serialization.json.JsonObject
 4: import org.jetbrains.exposed.v1.jdbc.Database
 5: import ru.tinsurance.api.DecisionKind
 6: import ru.tinsurance.api.DecisionSource
 7: import ru.tinsurance.api.operator.ClaimCard
 8: import ru.tinsurance.api.operator.ConfirmDecisionRequest
 9: import ru.tinsurance.api.operator.OverrideDecisionRequest
10: import ru.tinsurance.server.claims.*
11: import ru.tinsurance.server.common.ConflictException
12: import ru.tinsurance.server.common.NotFoundException
13: import ru.tinsurance.server.common.ValidationException
14: import ru.tinsurance.server.common.tx
15: import ru.tinsurance.server.db.ClaimDecisions
16: import java.time.OffsetDateTime
17: 
18: /**
19:  * Оператор подтверждает или исправляет решение системы. Исходное решение остаётся в истории,
20:  * при исправлении нужна причина; всё пишется в журнал.
21:  */
22: class DecisionReviewService(private val db: Database) {
23: 
24:     suspend fun confirm(actor: Actor, claimId: Long, request: ConfirmDecisionRequest): ClaimCard = db.tx {
25:         requireReviewable(request.kind)
26:         editableClaim(claimId, actor)
27:         val current = ClaimDecisionWriter.current(claimId, request.kind)
28:             ?: throw ConflictException("Решения «${request.kind}» пока нет — его можно только задать с причиной")
29:         if (current[ClaimDecisions.decisionSource] != DecisionSource.SYSTEM) {
30:             throw ConflictException("Это решение уже проверено сотрудником")
31:         }
32:         val id = ClaimDecisionWriter.confirm(current, actor.id!!, OffsetDateTime.now())
33:         AuditWriter.record(claimId, AuditEntity.DECISION, id, "DECISION_CONFIRM", actor, newValue = current[ClaimDecisions.value])
34:         ClaimCardQueries.card(claimId)
35:     }
36: 
37:     suspend fun override(actor: Actor, claimId: Long, request: OverrideDecisionRequest): ClaimCard = db.tx {
38:         requireReviewable(request.kind)
39:         val reason = request.reason.trim().takeIf { it.isNotEmpty() }
40:             ?: throw ValidationException("Укажите причину исправления — она попадёт в журнал")
41:         editableClaim(claimId, actor)
42:         val value = DecisionOverride.value(request)
43:         val old = ClaimDecisionWriter.current(claimId, request.kind)?.get(ClaimDecisions.value) as? JsonObject
44:         if (old != null && sameValue(old, value)) throw ValidationException("Значение не изменилось — подтвердите решение")
45: 
46:         val id = ClaimDecisionWriter.overrideBy(claimId, request.kind, value, reason, actor.id!!, OffsetDateTime.now())
47:         DecisionOverride.applyToClaim(claimId, request)
48:         AuditWriter.record(claimId, AuditEntity.DECISION, id, "DECISION_OVERRIDE", actor, newValue = value, oldValue = old, comment = reason)
49:         ClaimCardQueries.card(claimId)
50:     }
51: 
52:     private fun requireReviewable(kind: DecisionKind) {
53:         if (!kind.isReviewable) throw ValidationException("Оператор подтверждает или исправляет только DAMAGE, ROUTING и PRIORITY")
54:     }
55: 
56:     private fun editableClaim(claimId: Long, actor: Actor) {
57:         val claim = ClaimRepository.findForUpdate(claimId) ?: throw NotFoundException("Обращение не найдено")
58:         ClaimWorkAccess.requireCanEdit(claim, actor)
59:     }
60: 
61:     /** Сравниваются только ключи нового значения: у решения системы бывают дополнительные поля (фото, причины). */
62:     private fun sameValue(old: JsonObject, new: JsonObject) = new.all { (key, value) -> old[key] == value }
63: }
````

## File: server/src/main/kotlin/ru/tinsurance/server/operator/OperatorClaimService.kt
````kotlin
 1: package ru.tinsurance.server.operator
 2: 
 3: import org.jetbrains.exposed.v1.jdbc.Database
 4: import ru.tinsurance.api.Page
 5: import ru.tinsurance.api.operator.ClaimCard
 6: import ru.tinsurance.api.operator.DirectionDto
 7: import ru.tinsurance.api.operator.QueueItem
 8: import ru.tinsurance.server.claims.DirectionRepository
 9: import ru.tinsurance.server.common.tx
10: import java.time.ZoneId
11: 
12: class OperatorClaimService(private val db: Database, private val defaultZone: ZoneId) {
13: 
14:     suspend fun queue(operatorId: Long, filter: QueueFilter): Page<QueueItem> =
15:         db.tx { QueueRepository.page(operatorId, filter, defaultZone) }
16: 
17:     suspend fun card(claimId: Long): ClaimCard = db.tx { ClaimCardQueries.card(claimId) }
18: 
19:     suspend fun directions(): List<DirectionDto> = db.tx { DirectionRepository.list() }
20: }
````

## File: server/src/main/kotlin/ru/tinsurance/server/operator/OperatorRoutes.kt
````kotlin
 1: package ru.tinsurance.server.operator
 2: 
 3: import io.ktor.server.auth.*
 4: import io.ktor.server.request.*
 5: import io.ktor.server.response.*
 6: import io.ktor.server.routing.*
 7: import ru.tinsurance.server.operator.actions.OperatorActionsService
 8: import ru.tinsurance.server.operator.actions.operatorActionRoutes
 9: import ru.tinsurance.api.OperatorApi
10: import ru.tinsurance.api.operator.ConfirmDecisionRequest
11: import ru.tinsurance.api.operator.OverrideDecisionRequest
12: import ru.tinsurance.server.assignment.AssignmentService
13: import ru.tinsurance.server.assignment.assignmentRoutes
14: import ru.tinsurance.server.auth.AUTH_OPERATOR
15: import ru.tinsurance.server.auth.AuthService
16: import ru.tinsurance.server.auth.Channel
17: import ru.tinsurance.server.auth.actor
18: import ru.tinsurance.server.auth.authRoutes
19: import ru.tinsurance.server.auth.user
20: import ru.tinsurance.server.common.longParam
21: import ru.tinsurance.server.files.FileAccessService
22: import ru.tinsurance.server.files.respondStoredFile
23: 
24: fun Route.operatorRoutes(
25:     auth: AuthService,
26:     claims: OperatorClaimService,
27:     decisions: DecisionReviewService,
28:     assignments: AssignmentService,
29:     files: FileAccessService,
30:     actions: OperatorActionsService,
31: ) {
32:     authRoutes(auth, Channel.WEB, OperatorApi.LOGIN, OperatorApi.REFRESH, OperatorApi.LOGOUT)
33: 
34:     authenticate(AUTH_OPERATOR) {
35:         get(OperatorApi.ME) { call.respond(auth.me(call.user.userId)) }
36:         get(OperatorApi.DIRECTIONS) { call.respond(claims.directions()) }
37:         get(OperatorApi.QUEUE) { call.respond(claims.queue(call.user.userId, QueueFilter.from(call.request.queryParameters))) }
38:         get(OperatorApi.CLAIM) { call.respond(claims.card(call.longParam("id"))) }
39:         get(OperatorApi.CLAIM_FILE_CONTENT) {
40:             call.respondStoredFile(files.openForOperator(call.longParam("id"), call.longParam("fileId")))
41:         }
42:         post(OperatorApi.CLAIM_DECISION_CONFIRM) {
43:             call.respond(decisions.confirm(call.user.actor, call.longParam("id"), call.receive<ConfirmDecisionRequest>()))
44:         }
45:         post(OperatorApi.CLAIM_DECISION_OVERRIDE) {
46:             call.respond(decisions.override(call.user.actor, call.longParam("id"), call.receive<OverrideDecisionRequest>()))
47:         }
48:         assignmentRoutes(assignments)
49:         operatorActionRoutes(actions)
50:     }
51: }
````

## File: server/src/main/kotlin/ru/tinsurance/server/operator/QueueFilter.kt
````kotlin
 1: package ru.tinsurance.server.operator
 2: 
 3: import io.ktor.http.*
 4: import ru.tinsurance.api.ClaimStatus
 5: import ru.tinsurance.server.common.ValidationException
 6: import ru.tinsurance.server.common.parseDate
 7: import ru.tinsurance.server.common.parseZone
 8: import java.time.LocalDate
 9: import java.time.ZoneId
10: 
11: enum class AssignedFilter { ME, NONE }
12: 
13: data class QueueFilter(
14:     val statuses: List<ClaimStatus> = emptyList(),
15:     val direction: String? = null,
16:     val minPriority: Int? = null,
17:     val assigned: AssignedFilter? = null,
18:     val assignedTo: Long? = null,
19:     val eventType: String? = null,
20:     /** Дата создания, включительно, в поясе [zone]. */
21:     val createdFrom: LocalDate? = null,
22:     val createdTo: LocalDate? = null,
23:     /** null — пояс по умолчанию (app.timeZone). */
24:     val zone: ZoneId? = null,
25:     val overdueOnly: Boolean = false,
26:     val manualReviewOnly: Boolean = false,
27:     /** Номер обращения, номер полиса или имя клиента. */
28:     val search: String? = null,
29:     val limit: Int = 50,
30:     val offset: Long = 0,
31: ) {
32:     companion object {
33:         /**
34:          * ?status=QUEUED,IN_REVIEW&direction=STANDARD&minPriority=2&eventType=CAR_ACCIDENT&assigned=me|none
35:          * &assignedTo=5&createdFrom=2026-10-01&createdTo=2026-10-14&tz=Asia/Novosibirsk&overdue=true
36:          * &manualReview=true&search=TS-00&limit=50&offset=0
37:          */
38:         fun from(p: Parameters) = QueueFilter(
39:             statuses = p.getAll("status").orEmpty().flatMap { it.split(',') }
40:                 .map { it.trim().uppercase() }.filter { it.isNotEmpty() }.map(::parseStatus),
41:             direction = p["direction"],
42:             minPriority = p["minPriority"]?.toIntOrNull(),
43:             assigned = p["assigned"]?.let(::parseAssigned),
44:             assignedTo = p["assignedTo"]?.let { it.toLongOrNull() ?: throw ValidationException("assignedTo: ожидается id сотрудника") },
45:             eventType = p["eventType"],
46:             createdFrom = p["createdFrom"]?.let { parseDate(it, "createdFrom") },
47:             createdTo = p["createdTo"]?.let { parseDate(it, "createdTo") },
48:             zone = p["tz"]?.let { parseZone(it, "tz") },
49:             overdueOnly = p["overdue"] == "true",
50:             manualReviewOnly = p["manualReview"] == "true",
51:             search = p["search"]?.trim()?.takeIf { it.isNotEmpty() },
52:             limit = (p["limit"]?.toIntOrNull() ?: 50).coerceIn(1, 200),
53:             offset = (p["offset"]?.toLongOrNull() ?: 0).coerceAtLeast(0),
54:         )
55: 
56:         private fun parseAssigned(value: String) = when (value) {
57:             "me" -> AssignedFilter.ME
58:             "none" -> AssignedFilter.NONE
59:             else -> throw ValidationException("assigned: допустимо me или none")
60:         }
61: 
62:         private fun parseStatus(value: String) =
63:             ClaimStatus.entries.firstOrNull { it.name == value }
64:                 ?: throw ValidationException("status: допустимо ${ClaimStatus.entries.joinToString()}")
65:     }
66: }
````

## File: server/src/main/kotlin/ru/tinsurance/server/operator/QueueRepository.kt
````kotlin
 1: package ru.tinsurance.server.operator
 2: 
 3: import org.jetbrains.exposed.v1.core.*
 4: import org.jetbrains.exposed.v1.jdbc.selectAll
 5: import ru.tinsurance.api.ClaimStatus
 6: import ru.tinsurance.api.Page
 7: import ru.tinsurance.api.operator.QueueItem
 8: import ru.tinsurance.server.common.containsPattern
 9: import ru.tinsurance.server.common.iso
10: import ru.tinsurance.server.db.OperatorClaimListView
11: import java.time.ZoneId
12: 
13: /** Очередь обращений для оператора. Вызывается внутри транзакции. */
14: object QueueRepository {
15:     private val v = OperatorClaimListView
16:     private val CLOSED = listOf(ClaimStatus.COMPLETED, ClaimStatus.CANCELLED)
17: 
18:     fun page(operatorId: Long, filter: QueueFilter, defaultZone: ZoneId): Page<QueueItem> {
19:         val where = conditions(operatorId, filter, filter.zone ?: defaultZone).reduce { acc, op -> acc and op }
20:         val total = v.selectAll().where(where).count()
21:         val items = v.selectAll().where(where)
22:             // сначала срочные, внутри — у кого раньше истекает срок
23:             .orderBy(
24:                 v.priority to SortOrder.DESC_NULLS_LAST,
25:                 v.dueAt to SortOrder.ASC_NULLS_LAST,
26:                 v.submittedAt to SortOrder.ASC_NULLS_LAST,
27:             )
28:             .limit(filter.limit)
29:             .offset(filter.offset)
30:             .map { it.toQueueItem() }
31:         return Page(items, total, filter.limit, filter.offset)
32:     }
33: 
34:     private fun conditions(operatorId: Long, f: QueueFilter, zone: ZoneId): List<Op<Boolean>> = buildList {
35:         add(if (f.statuses.isNotEmpty()) v.status inList f.statuses else v.status notInList CLOSED)
36:         f.direction?.let { add(v.directionCode eq it) }
37:         f.minPriority?.let { add(v.priority greaterEq it.toShort()) }
38:         when (f.assigned) {
39:             AssignedFilter.ME -> add(v.assignedOperatorId eq operatorId)
40:             AssignedFilter.NONE -> add(v.assignedOperatorId.isNull())
41:             null -> Unit
42:         }
43:         f.assignedTo?.let { add(v.assignedOperatorId eq it) }
44:         f.eventType?.let { add(v.eventType eq it) }
45:         f.createdFrom?.let { add(v.createdAt greaterEq it.atStartOfDay(zone).toOffsetDateTime()) }
46:         f.createdTo?.let { add(v.createdAt less it.plusDays(1).atStartOfDay(zone).toOffsetDateTime()) }
47:         if (f.overdueOnly) add(v.isOverdue eq true)
48:         if (f.manualReviewOnly) add(v.requiresManualReview eq true)
49:         f.search?.let { q ->
50:             val pattern = containsPattern(q)
51:             add((v.claimNumber.lowerCase() like pattern) or (v.policyNumber.lowerCase() like pattern) or (v.clientName.lowerCase() like pattern))
52:         }
53:     }
54: 
55:     private fun ResultRow.toQueueItem() = QueueItem(
56:         id = this[v.id],
57:         claimNumber = this[v.claimNumber],
58:         status = this[v.status],
59:         directionCode = this[v.directionCode],
60:         directionName = this[v.directionName],
61:         priority = this[v.priority]?.toInt(),
62:         requiresManualReview = this[v.requiresManualReview],
63:         eventType = this[v.eventType],
64:         eventTypeName = this[v.eventTypeName],
65:         clientName = this[v.clientName],
66:         policyNumber = this[v.policyNumber],
67:         assignedOperatorId = this[v.assignedOperatorId],
68:         assignedOperatorName = this[v.assignedOperatorName],
69:         submittedAt = this[v.submittedAt]?.iso(),
70:         createdAt = this[v.createdAt].iso(),
71:         statusChangedAt = this[v.statusChangedAt].iso(),
72:         dueAt = this[v.dueAt]?.iso(),
73:         isOverdue = this[v.isOverdue],
74:         filesCount = this[v.filesCount],
75:         analysesPending = this[v.analysesPending],
76:         hasDuplicate = this[v.hasDuplicate],
77:         updatedAt = this[v.updatedAt].iso(),
78:     )
79: }
````

## File: server/src/main/kotlin/ru/tinsurance/server/plugins/Http.kt
````kotlin
  1: package ru.tinsurance.server.plugins
  2: 
  3: import ru.tinsurance.api.ErrorResponse
  4: import ru.tinsurance.server.auth.TooManyAttemptsException
  5: import ru.tinsurance.server.common.ApiException
  6: import ru.tinsurance.server.common.AppMode
  7: import ru.tinsurance.server.common.long
  8: import io.ktor.http.*
  9: import io.ktor.serialization.kotlinx.json.*
 10: import io.ktor.server.application.*
 11: import io.ktor.server.config.*
 12: import io.ktor.server.plugins.*
 13: import io.ktor.server.plugins.bodylimit.*
 14: import io.ktor.server.plugins.calllogging.*
 15: import io.ktor.server.plugins.contentnegotiation.*
 16: import io.ktor.server.plugins.cors.routing.*
 17: import io.ktor.server.plugins.statuspages.*
 18: import io.ktor.server.request.*
 19: import io.ktor.server.response.*
 20: import kotlinx.serialization.json.Json
 21: import org.jetbrains.exposed.v1.exceptions.ExposedSQLException
 22: 
 23: /** Лимиты размера тела запроса: обычный JSON и загрузка файла (multipart). */
 24: data class BodyLimits(val jsonBytes: Long, val uploadBytes: Long) {
 25:     companion object {
 26:         fun from(config: ApplicationConfig) = BodyLimits(
 27:             jsonBytes = config.long("security.maxJsonBodyBytes", 256L * 1024),
 28:             uploadBytes = config.long("files.maxUploadRequestBytes", 21L * 1024 * 1024),
 29:         )
 30:     }
 31: }
 32: 
 33: /** Загрузка файла — единственный запрос, которому разрешено большое тело. */
 34: fun ApplicationCall.isFileUpload() =
 35:     request.httpMethod == HttpMethod.Post && request.path().endsWith("/files")
 36: 
 37: fun Application.configureHttp(corsAllowedHosts: List<String>, mode: AppMode, limits: BodyLimits) {
 38:     install(ContentNegotiation) {
 39:         json(Json { ignoreUnknownKeys = true })
 40:     }
 41:     install(CallLogging)
 42: 
 43:     install(RequestBodyLimit) {
 44:         bodyLimit { call -> if (call.isFileUpload()) limits.uploadBytes else limits.jsonBytes }
 45:     }
 46: 
 47:     // веб оператора открывается с другого адреса (dev-сервер); мобильному приложению CORS не нужен
 48:     install(CORS) {
 49:         corsAllowedHosts.forEach { allowHost(it, schemes = listOf("http", "https")) }
 50:         allowHeader(HttpHeaders.Authorization)
 51:         allowHeader(HttpHeaders.ContentType)
 52:         allowMethod(HttpMethod.Put)
 53:         allowMethod(HttpMethod.Patch)
 54:         allowMethod(HttpMethod.Delete)
 55:     }
 56: 
 57:     install(StatusPages) {
 58:         exception<TooManyAttemptsException> { call, cause ->
 59:             call.response.header(HttpHeaders.RetryAfter, cause.retryAfterSeconds.toString())
 60:             call.respond(cause.status, ErrorResponse(cause.code, cause.message))
 61:         }
 62:         exception<ApiException> { call, cause ->
 63:             call.respond(cause.status, ErrorResponse(cause.code, cause.message))
 64:         }
 65:         exception<PayloadTooLargeException> { call, _ ->
 66:             call.respond(HttpStatusCode.PayloadTooLarge, ErrorResponse("PAYLOAD_TOO_LARGE", "Слишком большой запрос"))
 67:         }
 68:         exception<BadRequestException> { call, cause ->
 69:             // детали разбора JSON — только в dev
 70:             val detail = if (mode == AppMode.DEV) cause.rootMessage() else null
 71:             call.respond(HttpStatusCode.BadRequest, ErrorResponse("BAD_REQUEST", detail ?: "Некорректный запрос: проверьте формат и обязательные поля"))
 72:         }
 73:         // нарушение правил БД: клиенту — понятный текст без имён таблиц, подробности — в лог
 74:         exception<ExposedSQLException> { call, cause ->
 75:             val (status, code, message) = when (cause.sqlState) {
 76:                 "23514" -> Triple(HttpStatusCode.Conflict, "RULE_VIOLATION", "Действие нарушает правила обработки обращения")
 77:                 "42501" -> Triple(HttpStatusCode.Forbidden, "FORBIDDEN_TRANSITION", "Недостаточно прав для этого действия")
 78:                 "23505" -> Triple(HttpStatusCode.Conflict, "DUPLICATE", "Такая запись уже существует")
 79:                 "23503" -> Triple(HttpStatusCode.BadRequest, "INVALID_REFERENCE", "Ссылка на несуществующий объект")
 80:                 else -> Triple(HttpStatusCode.InternalServerError, "INTERNAL_ERROR", null)
 81:             }
 82:             if (status == HttpStatusCode.InternalServerError) {
 83:                 call.application.environment.log.error("Database error", cause)
 84:             } else {
 85:                 call.application.environment.log.warn("Rejected by database rule [${cause.sqlState}]: ${cause.cause?.message?.lineSequence()?.firstOrNull()}")
 86:             }
 87:             call.respond(status, ErrorResponse(code, message))
 88:         }
 89:         exception<Throwable> { call, cause ->
 90:             call.application.environment.log.error("Unhandled error", cause)
 91:             call.respond(HttpStatusCode.InternalServerError, ErrorResponse("INTERNAL_ERROR"))
 92:         }
 93:     }
 94: }
 95: 
 96: private fun Throwable.rootMessage(): String? {
 97:     var e: Throwable = this
 98:     while (e.cause != null && e.cause !== e) e = e.cause!!
 99:     return e.message
100: }
````

## File: server/src/main/kotlin/ru/tinsurance/server/plugins/Routing.kt
````kotlin
 1: package ru.tinsurance.server.plugins
 2: 
 3: import io.ktor.server.application.*
 4: import io.ktor.server.response.*
 5: import io.ktor.server.routing.*
 6: import kotlinx.serialization.Serializable
 7: import ru.tinsurance.server.AppContainer
 8: import ru.tinsurance.server.openapi.openApiRoutes
 9: import ru.tinsurance.server.dashboard.dashboardRoutes
10: import ru.tinsurance.server.common.tx
11: import ru.tinsurance.server.mobile.mobileRoutes
12: import ru.tinsurance.server.notifications.notificationRoutes
13: import ru.tinsurance.server.operator.operatorRoutes
14: 
15: @Serializable
16: data class HealthResponse(val status: String, val schemaVersion: String?)
17: 
18: fun Application.configureRouting(app: AppContainer) {
19:     routing {
20:         openApiRoutes()
21:         get("/health") {
22:             val schemaVersion = app.database.tx {
23:                 exec("select max(version::int)::text from flyway_schema_history where success") { rs ->
24:                     if (rs.next()) rs.getString(1) else null
25:                 }
26:             }
27:             call.respond(HealthResponse(status = "UP", schemaVersion = schemaVersion))
28:         }
29:         dashboardRoutes(app.dashboard)
30:         notificationRoutes(app.notifications)
31:         mobileRoutes(app.auth, app.mobileClaims, app.uploads, app.fileAccess)
32:         operatorRoutes(app.auth, app.operatorClaims, app.decisions, app.assignments, app.fileAccess, app.operatorActions)
33:     }
34: }
````

## File: server/src/main/kotlin/ru/tinsurance/server/routing/RouteClaimHandler.kt
````kotlin
  1: package ru.tinsurance.server.routing
  2: 
  3: import org.jetbrains.exposed.v1.core.JoinType
  4: import org.jetbrains.exposed.v1.core.ResultRow
  5: import org.jetbrains.exposed.v1.core.and
  6: import org.jetbrains.exposed.v1.core.eq
  7: import org.jetbrains.exposed.v1.jdbc.Database
  8: import org.jetbrains.exposed.v1.jdbc.JdbcTransaction
  9: import org.jetbrains.exposed.v1.jdbc.select
 10: import ru.tinsurance.api.AnalysisStatus
 11: import ru.tinsurance.api.ClaimStatus
 12: import ru.tinsurance.api.FileStatus
 13: import ru.tinsurance.server.analysis.AnalysisConfig
 14: import ru.tinsurance.server.analysis.ImageAnalysisRepository
 15: import ru.tinsurance.server.assignment.AutoAssigner
 16: import ru.tinsurance.api.InfoRequestStatus
 17: import ru.tinsurance.server.claims.InfoRequestRepository
 18: import ru.tinsurance.server.claims.ClaimIntake
 19: import ru.tinsurance.server.claims.ClaimRepository
 20: import ru.tinsurance.server.claims.ClaimsConfig
 21: import ru.tinsurance.server.claims.CompletenessChecker
 22: import ru.tinsurance.server.common.tx
 23: import ru.tinsurance.server.db.ClaimFiles
 24: import ru.tinsurance.server.db.Claims
 25: import ru.tinsurance.server.db.DocumentTypes
 26: import ru.tinsurance.server.db.ImageAnalyses
 27: import ru.tinsurance.server.jobs.*
 28: import java.time.Duration
 29: import java.time.OffsetDateTime
 30: 
 31: /**
 32:  * Задача ROUTE_CLAIM — ставится, когда обращение переходит в IN_ANALYSIS. Ждёт анализ всех фото, но не дольше
 33:  * maxWait. Дальше: фото отклонено — запрос клиенту (NEEDS_INFO), иначе — очередь по правилам маршрутизации
 34:  * и автоназначение оператору на смене.
 35:  */
 36: class RouteClaimHandler(
 37:     private val db: Database,
 38:     private val analysis: AnalysisConfig,
 39:     private val routing: RoutingConfig,
 40:     private val claims: ClaimsConfig,
 41:     private val autoAssigner: AutoAssigner,
 42: ) : JobHandler {
 43:     override val type = JobType.ROUTE_CLAIM
 44: 
 45:     override suspend fun handle(job: Job): JobOutcome = db.tx {
 46:         val claimId = job.long("claimId")
 47:         val claim = ClaimRepository.findForUpdate(claimId)
 48:         if (claim == null || claim[Claims.status] != ClaimStatus.IN_ANALYSIS) return@tx JobOutcome.Done
 49: 
 50:         val photos = photos(claimId)
 51:         val now = OffsetDateTime.now()
 52:         val waited = Duration.between(claim[Claims.statusChangedAt], now)
 53:         if (photos.any { it.analysisStatus == AnalysisStatus.PENDING } && waited < analysis.maxWait) {
 54:             return@tx JobOutcome.Later(analysis.routeRecheck)
 55:         }
 56: 
 57:         if (ClaimIntake.returnForManualMaterials(claimId, now)) return@tx JobOutcome.Done
 58:         val completeness = CompletenessChecker.check(claim)
 59:         if (!completeness.complete) {
 60:             ClaimIntake.recordCompleteness(claimId, completeness, now)
 61:             ClaimIntake.requestMaterials(claimId, ClaimStatus.IN_ANALYSIS, completeness, claims.infoRequestDueDays, now)
 62:             return@tx JobOutcome.Done
 63:         }
 64:         InfoRequestRepository.closeOpen(claimId, InfoRequestStatus.FULFILLED, now)
 65:         val decision = RoutingRules.decide(RoutingInput(photos, duplicateClaimNumber(claim)), routing)
 66:         RoutingDecisionWriter.apply(claimId, decision, photos, now)
 67:         autoAssigner.assignQueued(claimId)
 68:         JobOutcome.Done
 69:     }
 70: 
 71:     /** Повторы кончились из-за ошибок — обращение не остаётся в IN_ANALYSIS, а уходит на ручную проверку. */
 72:     override suspend fun giveUp(job: Job, error: String) {
 73:         db.tx {
 74:             val claimId = job.long("claimId")
 75:             val claim = ClaimRepository.findForUpdate(claimId) ?: return@tx
 76:             if (claim[Claims.status] != ClaimStatus.IN_ANALYSIS) return@tx
 77:             if (ClaimIntake.returnForManualMaterials(claimId, OffsetDateTime.now())) return@tx
 78:             InfoRequestRepository.closeOpen(claimId, InfoRequestStatus.FULFILLED, OffsetDateTime.now())
 79:             val decision = RoutingDecision(
 80:                 direction = RoutingRules.MANUAL_REVIEW, priority = 2, manualReview = true,
 81:                 reasons = listOf("Ошибка автоматической обработки — нужна ручная проверка"),
 82:                 confidence = null, damageType = null,
 83:             )
 84:             RoutingDecisionWriter.apply(claimId, decision, emptyList(), OffsetDateTime.now())
 85:             autoAssigner.assignQueued(claimId)
 86:         }
 87:     }
 88: 
 89:     /** Принятые фото обращения и последний результат анализа каждого. */
 90:     private fun photos(claimId: Long): List<PhotoAnalysis> {
 91:         val files = ClaimFiles.join(DocumentTypes, JoinType.INNER, ClaimFiles.documentType, DocumentTypes.code)
 92:             .select(ClaimFiles.id, ClaimFiles.analysisStatus)
 93:             .where { (ClaimFiles.claimId eq claimId) and (ClaimFiles.status eq FileStatus.ACCEPTED) and (DocumentTypes.isImage eq true) }
 94:             .associate { it[ClaimFiles.id] to it[ClaimFiles.analysisStatus] }
 95:         val latest = ImageAnalysisRepository.latestByFile(files.keys)
 96:         return files.map { (fileId, status) ->
 97:             val analysis = latest[fileId]
 98:             PhotoAnalysis(fileId, status, analysis?.get(ImageAnalyses.damageType), analysis?.get(ImageAnalyses.damageConfidence))
 99:         }
100:     }
101: 
102:     private fun duplicateClaimNumber(claim: ResultRow): String? = claim[Claims.duplicateOfClaimId]?.let { other ->
103:         Claims.select(Claims.claimNumber).where { Claims.id eq other }.singleOrNull()?.get(Claims.claimNumber)
104:     }
105: 
106:     companion object {
107:         /** Обращения в IN_ANALYSIS без активной задачи (например, после сбоя) получают новую. */
108:         fun scheduleMissing(tx: JdbcTransaction) {
109:             tx.exec(
110:                 """
111:                 insert into background_jobs (type, payload, dedup_key, status, attempts, max_attempts, run_after)
112:                 select 'ROUTE_CLAIM', jsonb_build_object('claimId', c.id),
113:                        'ROUTE_CLAIM:claim:' || c.id,
114:                        'PENDING', 0, ${JobType.ROUTE_CLAIM.maxAttempts}, now()
115:                   from claims c
116:                  where c.status = 'IN_ANALYSIS'
117:                    and not exists (select 1 from background_jobs j
118:                                     where j.type = 'ROUTE_CLAIM' and j.status in ('PENDING', 'RUNNING')
119:                                       and (j.payload ->> 'claimId')::bigint = c.id)
120:                 on conflict (dedup_key) where status in ('PENDING', 'RUNNING') do nothing
121:                 """.trimIndent(),
122:             )
123:         }
124:     }
125: }
````

## File: server/src/main/kotlin/ru/tinsurance/server/routing/RoutingConfig.kt
````kotlin
 1: package ru.tinsurance.server.routing
 2: 
 3: import io.ktor.server.config.*
 4: import ru.tinsurance.server.common.float
 5: 
 6: data class RoutingConfig(
 7:     /** Уверенность модели ниже порога — ручная проверка. */
 8:     val confidenceThreshold: Float,
 9: ) {
10:     companion object {
11:         fun from(config: ApplicationConfig) = RoutingConfig(
12:             confidenceThreshold = config.float("routing.confidenceThreshold", 0.65f),
13:         )
14:     }
15: }
````

## File: server/src/main/kotlin/ru/tinsurance/server/routing/RoutingDecisionWriter.kt
````kotlin
 1: package ru.tinsurance.server.routing
 2: 
 3: import kotlinx.serialization.json.*
 4: import org.jetbrains.exposed.v1.core.eq
 5: import org.jetbrains.exposed.v1.jdbc.update
 6: import ru.tinsurance.api.ClaimStatus
 7: import ru.tinsurance.api.DecisionKind
 8: import ru.tinsurance.server.assignment.ClaimAssigner
 9: import ru.tinsurance.server.claims.Actor
10: import ru.tinsurance.server.claims.ClaimDecisionWriter
11: import ru.tinsurance.server.claims.ClaimStatusService
12: import ru.tinsurance.server.db.Claims
13: import java.time.OffsetDateTime
14: 
15: /** Записывает решение маршрутизации и ставит обращение в очередь. Вызывается внутри транзакции. */
16: object RoutingDecisionWriter {
17: 
18:     fun apply(claimId: Long, decision: RoutingDecision, photos: List<PhotoAnalysis>, at: OffsetDateTime) {
19:         decision.damageType?.let { recordDamage(claimId, it, decision.confidence, photos, at) }
20:         ClaimDecisionWriter.setBySystem(
21:             claimId, DecisionKind.ROUTING,
22:             value = buildJsonObject {
23:                 put("direction", decision.direction)
24:                 put("manualReview", decision.manualReview)
25:                 putJsonArray("reasons") { decision.reasons.forEach { add(it) } }
26:             },
27:             confidence = decision.confidence,
28:             reason = decision.reasons.joinToString("; "),
29:             ruleVersion = RoutingRules.VERSION, at = at,
30:         )
31:         ClaimDecisionWriter.setBySystem(
32:             claimId, DecisionKind.PRIORITY,
33:             value = buildJsonObject { put("priority", decision.priority) },
34:             confidence = null,
35:             reason = if (decision.manualReview) "Ручная проверка — приоритет повышен" else "Обычный приоритет",
36:             ruleVersion = RoutingRules.VERSION, at = at,
37:         )
38:         Claims.update({ Claims.id eq claimId }) {
39:             it[directionCode] = decision.direction
40:             it[priority] = decision.priority.toShort()
41:             it[requiresManualReview] = decision.manualReview
42:         }
43:         ClaimAssigner.clearForRouting(claimId, at)
44:         ClaimStatusService.transition(
45:             claimId, ClaimStatus.IN_ANALYSIS, ClaimStatus.QUEUED, Actor.SYSTEM,
46:             reason = decision.reasons.joinToString("; "), at = at,
47:         )
48:     }
49: 
50:     private fun recordDamage(claimId: Long, damage: String, confidence: Float?, photos: List<PhotoAnalysis>, at: OffsetDateTime) {
51:         ClaimDecisionWriter.setBySystem(
52:             claimId, DecisionKind.DAMAGE,
53:             value = buildJsonObject {
54:                 put("damageType", damage)
55:                 putJsonArray("photos") {
56:                     photos.filter { it.damageType != null }.forEach { p ->
57:                         addJsonObject { put("fileId", p.fileId); put("damageType", p.damageType); put("confidence", p.confidence) }
58:                     }
59:                 }
60:             },
61:             confidence = confidence,
62:             reason = "Модель: $damage",
63:             ruleVersion = RoutingRules.VERSION, at = at,
64:         )
65:     }
66: }
````

## File: server/src/main/kotlin/ru/tinsurance/server/routing/RoutingRules.kt
````kotlin
 1: package ru.tinsurance.server.routing
 2: 
 3: import ru.tinsurance.api.AnalysisStatus
 4: 
 5: /** Анализ одного фото на момент маршрутизации. */
 6: data class PhotoAnalysis(
 7:     val fileId: Long,
 8:     val analysisStatus: AnalysisStatus,
 9:     val damageType: String? = null,
10:     val confidence: Float? = null,
11: )
12: 
13: data class RoutingInput(
14:     val photos: List<PhotoAnalysis>,
15:     /** Номер обращения, в котором уже встречалось фото. */
16:     val duplicateOfClaimNumber: String?,
17: )
18: 
19: data class RoutingDecision(
20:     /** STANDARD или MANUAL_REVIEW (справочник directions). */
21:     val direction: String,
22:     /** 1 — обычный, 2 — повышенный. */
23:     val priority: Int,
24:     val manualReview: Boolean,
25:     /** Сработавшие правила — оператор видит, почему принято решение. */
26:     val reasons: List<String>,
27:     /** Наименьшая уверенность модели по фото. */
28:     val confidence: Float?,
29:     /** Вид повреждения с наибольшей уверенностью. */
30:     val damageType: String?,
31: )
32: 
33: /** Куда отправить обращение после анализа фото. Чистая функция: правила легко объяснить и проверить. */
34: object RoutingRules {
35:     const val VERSION = "routing-v1"
36:     const val STANDARD = "STANDARD"
37:     const val MANUAL_REVIEW = "MANUAL_REVIEW"
38: 
39:     fun decide(input: RoutingInput, config: RoutingConfig): RoutingDecision {
40:         val threshold = config.confidenceThreshold
41:         val reasons = mutableListOf<String>()
42: 
43:         val notAnalyzed = input.photos.filter { it.analysisStatus != AnalysisStatus.DONE }
44:         if (notAnalyzed.isNotEmpty()) reasons += "Автоматический анализ недоступен для ${notAnalyzed.size} фото"
45: 
46:         val analyzed = input.photos.filter { it.analysisStatus == AnalysisStatus.DONE }
47:         val unclassified = analyzed.filter { it.damageType == null || it.confidence == null }
48:         if (unclassified.isNotEmpty()) reasons += "Вид повреждения не определён на ${unclassified.size} фото"
49: 
50:         val classified = analyzed - unclassified.toSet()
51:         val minConfidence = classified.mapNotNull { it.confidence }.minOrNull()
52:         if (minConfidence != null && minConfidence < threshold) {
53:             reasons += "Уверенность модели ${percent(minConfidence)} ниже порога ${percent(threshold)}"
54:         }
55: 
56:         input.duplicateOfClaimNumber?.let { reasons += "Фото уже встречалось в обращении $it" }
57: 
58:         val manual = reasons.isNotEmpty()
59:         if (!manual) {
60:             reasons += if (input.photos.isEmpty()) "Фото для анализа нет" else "Все фото проанализированы, уверенность не ниже порога ${percent(threshold)}"
61:         }
62:         return RoutingDecision(
63:             direction = if (manual) MANUAL_REVIEW else STANDARD,
64:             priority = if (manual) 2 else 1,
65:             manualReview = manual,
66:             reasons = reasons,
67:             confidence = minConfidence,
68:             damageType = classified.maxByOrNull { it.confidence ?: 0f }?.damageType,
69:         )
70:     }
71: 
72:     private fun percent(value: Float) = "${(value * 100).toInt()}%"
73: }
````

## File: server/src/main/kotlin/ru/tinsurance/server/users/UserRepository.kt
````kotlin
 1: package ru.tinsurance.server.users
 2: 
 3: import org.jetbrains.exposed.v1.core.ResultRow
 4: import org.jetbrains.exposed.v1.core.and
 5: import org.jetbrains.exposed.v1.core.eq
 6: import org.jetbrains.exposed.v1.core.inList
 7: import org.jetbrains.exposed.v1.core.lowerCase
 8: import org.jetbrains.exposed.v1.jdbc.select
 9: import org.jetbrains.exposed.v1.jdbc.selectAll
10: import org.jetbrains.exposed.v1.jdbc.update
11: import ru.tinsurance.api.Role
12: import ru.tinsurance.api.UserDto
13: import ru.tinsurance.server.db.Users
14: import java.time.OffsetDateTime
15: 
16: /** Вызывается внутри транзакции. */
17: object UserRepository {
18: 
19:     fun get(id: Long): UserDto = Users.selectAll().where { Users.id eq id }.single().toUserDto()
20: 
21:     fun findActive(id: Long): ResultRow? =
22:         Users.selectAll().where { (Users.id eq id) and (Users.isActive eq true) }.singleOrNull()
23: 
24:     fun findActiveClientByPhone(phone: String): ResultRow? =
25:         Users.selectAll()
26:             .where { (Users.phone eq phone) and (Users.role eq Role.CLIENT) and (Users.isActive eq true) }
27:             .singleOrNull()
28: 
29:     fun findActiveStaffByEmail(email: String): ResultRow? =
30:         Users.selectAll()
31:             .where { (Users.email.lowerCase() eq email) and (Users.role inList STAFF) and (Users.isActive eq true) }
32:             .singleOrNull()
33: 
34:     fun phone(id: Long): String? = Users.select(Users.phone).where { Users.id eq id }.single()[Users.phone]
35: 
36:     /** Имена пользователей одним запросом — для карточек и журналов. */
37:     fun namesByIds(ids: Collection<Long>): Map<Long, String> =
38:         if (ids.isEmpty()) emptyMap()
39:         else Users.select(Users.id, Users.fullName).where { Users.id inList ids.distinct() }
40:             .associate { it[Users.id] to it[Users.fullName] }
41: 
42:     fun touchLastSeen(id: Long, at: OffsetDateTime) {
43:         Users.update({ Users.id eq id }) { it[lastSeenAt] = at }
44:     }
45: 
46:     private val STAFF = listOf(Role.OPERATOR, Role.ADMIN)
47: }
48: 
49: fun ResultRow.toUserDto() = UserDto(
50:     id = this[Users.id],
51:     role = this[Users.role],
52:     fullName = this[Users.fullName],
53:     phone = this[Users.phone],
54:     email = this[Users.email],
55:     availability = this[Users.availability],
56: )
````

## File: server/src/main/kotlin/ru/tinsurance/server/AppContainer.kt
````kotlin
 1: package ru.tinsurance.server
 2: 
 3: import io.ktor.server.config.*
 4: import org.jetbrains.exposed.v1.jdbc.Database
 5: import ru.tinsurance.server.analysis.AnalysisConfig
 6: import ru.tinsurance.server.analysis.AnalyzeImageHandler
 7: import ru.tinsurance.server.analysis.HttpImageAnalyzer
 8: import ru.tinsurance.server.analysis.ImageAnalyzer
 9: import ru.tinsurance.server.analysis.LocalImageAnalyzer
10: import ru.tinsurance.server.assignment.AssignmentConfig
11: import ru.tinsurance.server.assignment.AssignmentService
12: import ru.tinsurance.server.assignment.AutoAssigner
13: import ru.tinsurance.server.assignment.OperatorRepository
14: import ru.tinsurance.server.auth.AuthService
15: import ru.tinsurance.server.auth.LoginThrottle
16: import ru.tinsurance.server.auth.LoginThrottleConfig
17: import ru.tinsurance.server.auth.SessionRepository
18: import ru.tinsurance.server.auth.TokenService
19: import ru.tinsurance.server.claims.ClaimsConfig
20: import ru.tinsurance.server.common.days
21: import ru.tinsurance.server.common.tx
22: import ru.tinsurance.server.files.FileAccessService
23: import ru.tinsurance.server.files.FilesConfig
24: import ru.tinsurance.server.files.storage.FileStorageFactory
25: import ru.tinsurance.server.files.UploadService
26: import ru.tinsurance.server.jobs.JobWorker
27: import ru.tinsurance.server.jobs.WorkerConfig
28: import ru.tinsurance.server.mobile.MobileClaimService
29: import ru.tinsurance.server.operator.DecisionReviewService
30: import ru.tinsurance.server.operator.OperatorClaimService
31: import ru.tinsurance.server.operator.actions.OperatorActionsService
32: import ru.tinsurance.server.routing.RouteClaimHandler
33: import ru.tinsurance.server.routing.RoutingConfig
34: import ru.tinsurance.server.notifications.NotificationService
35: import ru.tinsurance.server.notifications.SendNotificationHandler
36: import ru.tinsurance.server.notifications.SimulatedNotificationSender
37: import ru.tinsurance.server.dashboard.DashboardConfig
38: import ru.tinsurance.server.dashboard.DashboardService
39: import java.time.OffsetDateTime
40: import java.time.ZoneId
41: 
42: /** Все сервисы приложения — создаются один раз и передаются через конструкторы. */
43: class AppContainer(
44:     config: ApplicationConfig,
45:     val database: Database,
46:     val tokens: TokenService,
47:     timeZone: ZoneId,
48: ) : AutoCloseable {
49:     private val claimsConfig = ClaimsConfig.from(config)
50:     private val filesConfig = FilesConfig.from(config)
51:     private val storage = FileStorageFactory.create(config, filesConfig)
52: 
53:     val notifications = NotificationService(database)
54:     val auth = AuthService(database, tokens, LoginThrottle(LoginThrottleConfig.from(config)))
55:     val mobileClaims = MobileClaimService(database, claimsConfig)
56:     val operatorClaims = OperatorClaimService(database, timeZone)
57:     val uploads = UploadService(database, storage, filesConfig)
58:     val fileAccess = FileAccessService(database, storage)
59:     val decisions = DecisionReviewService(database)
60:     private val assignmentConfig = AssignmentConfig.from(config)
61:     private val operators = OperatorRepository(assignmentConfig.defaultMaxActiveClaims)
62:     val dashboard = DashboardService(database, operators, DashboardConfig.from(config))
63:     private val autoAssigner = AutoAssigner(operators, assignmentConfig.autoAssign)
64:     val assignments = AssignmentService(database, operators, autoAssigner)
65:     val operatorActions = OperatorActionsService(database, claimsConfig, filesConfig.maxFilesPerClaim, autoAssigner)
66:     private val sessionRetention = config.days("security.sessionRetentionDays", 30)
67: 
68:     val analysisConfig = AnalysisConfig.from(config)
69:     val workerConfig = WorkerConfig.from(config)
70:     val jobWorker = JobWorker(
71:         database,
72:         handlers = listOf(
73:             SendNotificationHandler(database, SimulatedNotificationSender()),
74:             AnalyzeImageHandler(database, imageAnalyzer(), analysisConfig),
75:             RouteClaimHandler(database, analysisConfig, RoutingConfig.from(config), claimsConfig, autoAssigner),
76:         ),
77:         config = workerConfig,
78:         maintenanceTasks = listOf(
79:             { database.tx { RouteClaimHandler.scheduleMissing(this) } },
80:             { database.tx { SessionRepository.deleteStale(OffsetDateTime.now().minus(sessionRetention)) } },
81:             { database.tx { autoAssigner.sweep() } },
82:         ),
83:     )
84: 
85:     override fun close() = storage.close()
86: 
87:     /** Без ML_URL — локальная проверка качества, вид повреждения не определяется. */
88:     private fun imageAnalyzer(): ImageAnalyzer =
89:         analysisConfig.mlUrl?.let { HttpImageAnalyzer(it, analysisConfig.timeout, analysisConfig.modelVersion) }
90:             ?: LocalImageAnalyzer(storage)
91: }
````

## File: server/src/main/kotlin/ru/tinsurance/server/Application.kt
````kotlin
 1: package ru.tinsurance.server
 2: 
 3: import io.ktor.server.application.*
 4: import io.ktor.server.netty.*
 5: import io.ktor.util.*
 6: import ru.tinsurance.server.auth.JwtConfig
 7: import ru.tinsurance.server.auth.TokenService
 8: import ru.tinsurance.server.auth.configureSecurity
 9: import ru.tinsurance.server.common.appMode
10: import ru.tinsurance.server.common.appTimeZone
11: import ru.tinsurance.server.common.int
12: import ru.tinsurance.server.common.list
13: import ru.tinsurance.server.db.DatabaseConfig
14: import ru.tinsurance.server.db.configureDatabase
15: import ru.tinsurance.server.demo.DemoData
16: import ru.tinsurance.server.demo.DemoSettings
17: import ru.tinsurance.server.jobs.JobWorker
18: import ru.tinsurance.server.plugins.BodyLimits
19: import ru.tinsurance.server.plugins.configureHttp
20: import ru.tinsurance.server.plugins.configureRouting
21: 
22: fun main(args: Array<String>) = EngineMain.main(args)
23: 
24: /** Фоновый воркер; тесты запускают его вручную через runReady(). */
25: val JobWorkerKey = AttributeKey<JobWorker>("JobWorker")
26: 
27: fun Application.module() {
28:     val config = environment.config
29:     val mode = appMode
30:     log.info("Режим запуска: $mode")
31: 
32:     // проверки конфигурации до подключения к БД: в prod без секретов сервер не стартует
33:     val tokens = TokenService(JwtConfig.from(config, mode))
34:     val demoPassword = DemoSettings.demoPassword(config, mode)
35:     val database = configureDatabase(DatabaseConfig.from(config))
36:     demoPassword?.let { DemoData.seedIfEmpty(database, it) }
37: 
38:     val app = AppContainer(config, database, tokens, appTimeZone)
39:     monitor.subscribe(ApplicationStopped) { app.close() }
40:     configureHttp(config.list("cors.allowedHosts"), mode, BodyLimits.from(config))
41:     configureSecurity(tokens, config.int("security.authRequestsPerMinute", 30), app.auth::isSessionActive)
42:     configureRouting(app)
43:     startJobs(app)
44: }
45: 
46: private fun Application.startJobs(app: AppContainer) {
47:     log.info(
48:         app.analysisConfig.mlUrl?.let { "Анализ фото: ML-сервис $it" }
49:             ?: "Анализ фото: локальная проверка качества (ML_URL не задан, вид повреждения не определяется)"
50:     )
51:     attributes.put(JobWorkerKey, app.jobWorker)
52:     if (app.workerConfig.enabled) {
53:         val loop = app.jobWorker.start(this)
54:         monitor.subscribe(ApplicationStopping) { loop.cancel() }
55:     }
56: }
````

## File: server/src/main/resources/db/migration/V1__init_schema.sql
````sql
  1: -- =====================================================================
  2: -- Т-Страхование: сопровождение страхового случая
  3: -- V1: базовая схема
  4: -- Справочники (статусы, переходы, типы документов, направления) — в V2.
  5: -- Все данные в системе вымышленные.
  6: -- =====================================================================
  7: 
  8: -- ---------------------------------------------------------------------
  9: -- Справочники
 10: -- ---------------------------------------------------------------------
 11: 
 12: -- Статусы обращения (конечный автомат)
 13: create table claim_statuses (
 14:     code             text primary key,
 15:     name_for_client  text    not null,          -- что видит клиент в timeline
 16:     is_final         boolean not null default false,
 17:     sort_order       smallint not null
 18: );
 19: 
 20: -- Разрешённые переходы и кто может их выполнять.
 21: -- Источник правды для БД; в Kotlin держим тот же граф (и тест, что они совпадают).
 22: create table status_transitions (
 23:     from_status     text   not null references claim_statuses (code),
 24:     to_status       text   not null references claim_statuses (code),
 25:     allowed_actors  text[] not null,            -- SYSTEM | CLIENT | OPERATOR | ADMIN
 26:     primary key (from_status, to_status),
 27:     check (from_status <> to_status),
 28:     check (allowed_actors <@ array['SYSTEM', 'CLIENT', 'OPERATOR', 'ADMIN'])
 29: );
 30: 
 31: -- Типы страховых событий
 32: create table event_types (
 33:     code  text primary key,
 34:     name  text not null
 35: );
 36: 
 37: -- Типы документов/материалов
 38: create table document_types (
 39:     code               text primary key,
 40:     name               text    not null,
 41:     is_image           boolean not null,        -- отправлять ли в ML-анализ
 42:     allowed_mime_types text[]  not null,
 43:     max_size_bytes     bigint  not null check (max_size_bytes > 0)
 44: );
 45: 
 46: -- Правила комплектности: какой минимум документов нужен для типа события
 47: create table required_documents (
 48:     event_type     text     not null references event_types (code),
 49:     document_type  text     not null references document_types (code),
 50:     min_count      smallint not null default 1 check (min_count > 0),
 51:     primary key (event_type, document_type)
 52: );
 53: 
 54: -- Направления обработки (очереди)
 55: create table directions (
 56:     code         text primary key,
 57:     name         text not null,
 58:     description  text
 59: );
 60: 
 61: -- ---------------------------------------------------------------------
 62: -- Пользователи и договоры
 63: -- ---------------------------------------------------------------------
 64: 
 65: create table users (
 66:     id                 bigint generated always as identity primary key,
 67:     role               text    not null check (role in ('CLIENT', 'OPERATOR', 'ADMIN')),
 68:     full_name          text    not null,
 69:     email              text    not null unique,
 70:     phone              text,
 71:     password_hash      text    not null,
 72:     max_active_claims  smallint check (max_active_claims > 0),  -- лимит для оператора
 73:     is_active          boolean not null default true,
 74:     created_at         timestamptz not null default now()
 75: );
 76: 
 77: -- Специализации операторов
 78: create table operator_directions (
 79:     operator_id     bigint not null references users (id) on delete cascade,
 80:     direction_code  text   not null references directions (code),
 81:     primary key (operator_id, direction_code)
 82: );
 83: create index operator_directions_direction_idx on operator_directions (direction_code);
 84: 
 85: -- Вымышленные полисы
 86: create table policies (
 87:     id              bigint generated always as identity primary key,
 88:     policy_number   text  not null unique,
 89:     client_id       bigint not null references users (id),
 90:     product         text  not null check (product in ('OSAGO', 'KASKO', 'PROPERTY')),
 91:     insured_object  jsonb not null default '{}'::jsonb,   -- марка/модель/VIN (вымышленные)
 92:     valid_from      date  not null,
 93:     valid_to        date  not null,
 94:     created_at      timestamptz not null default now(),
 95:     check (valid_to >= valid_from)
 96: );
 97: create index policies_client_id_idx on policies (client_id);
 98: 
 99: -- ---------------------------------------------------------------------
100: -- Обращения
101: -- ---------------------------------------------------------------------
102: 
103: create sequence claim_number_seq;
104: 
105: create table claims (
106:     id                     bigint generated always as identity primary key,
107:     claim_number           text not null unique
108:                            default ('TS-' || lpad(nextval('claim_number_seq')::text, 7, '0')),
109:     client_id              bigint not null references users (id),
110:     policy_id              bigint references policies (id),          -- может быть пустым в черновике
111:     event_type             text   references event_types (code),
112:     event_at               timestamptz,
113:     event_location         text,
114:     description            text,
115:     contact_phone          text,
116: 
117:     status                 text not null default 'DRAFT' references claim_statuses (code),
118: 
119:     -- Действующие (эффективные) значения маршрутизации — денормализация для очереди.
120:     -- Полная история «система vs оператор» лежит в claim_decisions.
121:     direction_code         text references directions (code),
122:     priority               smallint check (priority between 1 and 4), -- 1 низкий … 4 критический
123:     requires_manual_review boolean not null default false,
124:     assigned_operator_id   bigint references users (id),
125:     duplicate_of_claim_id  bigint references claims (id),
126: 
127:     client_request_id      uuid unique,           -- идемпотентность создания с мобильного клиента
128:     sla_due_at             timestamptz,
129:     submitted_at           timestamptz,
130:     assigned_at            timestamptz,
131:     closed_at              timestamptz,
132: 
133:     version                integer not null default 0,  -- оптимистическая блокировка
134:     created_at             timestamptz not null default now(),
135:     updated_at             timestamptz not null default now(),
136: 
137:     -- после отправки обязательные поля должны быть заполнены
138:     constraint claims_required_fields_chk check (
139:         status in ('DRAFT', 'CANCELLED')
140:         or (policy_id is not null and event_type is not null and event_at is not null)
141:     ),
142:     -- в работе у оператора — значит оператор назначен
143:     constraint claims_assignee_chk check (
144:         status not in ('ASSIGNED', 'IN_REVIEW') or assigned_operator_id is not null
145:     )
146: );
147: create index claims_client_idx       on claims (client_id, created_at desc);
148: create index claims_policy_idx       on claims (policy_id);
149: create index claims_operator_idx     on claims (assigned_operator_id) where assigned_operator_id is not null;
150: create index claims_duplicate_of_idx on claims (duplicate_of_claim_id) where duplicate_of_claim_id is not null;
151: create index claims_status_idx       on claims (status, created_at);
152: -- Очередь: внутри направления — сначала срочные, потом у кого раньше SLA
153: create index claims_queue_idx        on claims (direction_code, priority desc, sla_due_at)
154:     where status = 'QUEUED';
155: 
156: -- Участники события (вымышленные)
157: create table claim_participants (
158:     id         bigint generated always as identity primary key,
159:     claim_id   bigint not null references claims (id) on delete cascade,
160:     role       text   not null check (role in ('APPLICANT_DRIVER', 'OTHER_DRIVER', 'VICTIM', 'WITNESS')),
161:     full_name  text   not null,
162:     phone      text,
163:     vehicle    jsonb,          -- марка/модель, госномер (вымышленный)
164:     insurer    text,
165:     note       text
166: );
167: create index claim_participants_claim_idx on claim_participants (claim_id);
168: 
169: -- ---------------------------------------------------------------------
170: -- Материалы
171: -- Сам файл лежит в S3/MinIO, в БД — только метаданные.
172: -- ---------------------------------------------------------------------
173: 
174: create table claim_files (
175:     id                    bigint generated always as identity primary key,
176:     claim_id              bigint not null references claims (id),
177:     document_type         text   not null references document_types (code),
178:     storage_key           text   not null unique,
179:     original_name         text   not null,
180:     mime_type             text   not null,      -- определяется по сигнатуре файла, а не по расширению
181:     size_bytes            bigint not null check (size_bytes > 0),
182:     sha256                text   not null,      -- точные дубли
183:     phash                 bigint,               -- перцептивный хеш: «та же картинка, другой размер»
184:     width                 integer,
185:     height                integer,
186:     status                text   not null default 'UPLOADED'
187:                           check (status in ('UPLOADED', 'ACCEPTED', 'REJECTED', 'DUPLICATE', 'REPLACED')),
188:     rejection_reason      text,                 -- CORRUPTED | UNSUPPORTED_FORMAT | TOO_LARGE | LOW_QUALITY ...
189:     duplicate_of_file_id  bigint references claim_files (id),
190:     replaced_by_file_id   bigint references claim_files (id),
191:     uploaded_by           bigint not null references users (id),
192:     client_request_id     uuid unique,          -- повтор загрузки при плохой сети не создаёт дубль
193:     uploaded_at           timestamptz not null default now(),
194:     check (status <> 'REJECTED' or rejection_reason is not null),
195:     check (status <> 'DUPLICATE' or duplicate_of_file_id is not null)
196: );
197: create index claim_files_claim_idx        on claim_files (claim_id, document_type);
198: create index claim_files_sha256_idx       on claim_files (sha256);
199: create index claim_files_uploaded_by_idx  on claim_files (uploaded_by);
200: create index claim_files_duplicate_of_idx on claim_files (duplicate_of_file_id) where duplicate_of_file_id is not null;
201: create index claim_files_replaced_by_idx  on claim_files (replaced_by_file_id) where replaced_by_file_id is not null;
202: 
203: -- Результат ML-анализа изображения (может быть несколько: повторный прогон, новая модель)
204: create table image_analyses (
205:     id                 bigint generated always as identity primary key,
206:     file_id            bigint not null references claim_files (id),
207:     model_version      text   not null,
208:     quality_ok         boolean not null,
209:     quality_score      real   check (quality_score between 0 and 1),
210:     quality_issues     text[] not null default '{}',   -- BLURRY | DARK | LOW_RESOLUTION | NO_VEHICLE
211:     vehicle_detected   boolean,
212:     damage_type        text,                           -- SCRATCH | DENT | GLASS | LAMP | BUMPER ...
213:     damage_confidence  real   check (damage_confidence between 0 and 1),
214:     raw_result         jsonb,                          -- полный ответ ML-сервиса
215:     created_at         timestamptz not null default now()
216: );
217: create index image_analyses_file_idx on image_analyses (file_id, created_at desc);
218: 
219: -- ---------------------------------------------------------------------
220: -- Решения системы и ручные исправления
221: -- Append-only: исправление оператора — НОВАЯ строка со ссылкой на исходную.
222: -- Первоначальное решение никогда не перезаписывается.
223: -- ---------------------------------------------------------------------
224: 
225: create table claim_decisions (
226:     id             bigint generated always as identity primary key,
227:     claim_id       bigint not null references claims (id),
228:     kind           text   not null
229:                    check (kind in ('COMPLETENESS', 'DUPLICATE', 'DAMAGE', 'ROUTING', 'PRIORITY')),
230:     source         text   not null check (source in ('SYSTEM', 'OPERATOR')),
231:     value          jsonb  not null,       -- {"direction":"AUTO_SIMPLE"} / {"missing":[...]} / ...
232:     confidence     real   check (confidence between 0 and 1),
233:     reason         text,                  -- для SYSTEM — сработавшие правила, для OPERATOR — комментарий
234:     rule_version   text,
235:     supersedes_id  bigint references claim_decisions (id),
236:     is_current     boolean not null default true,
237:     created_by     bigint references users (id),
238:     created_at     timestamptz not null default now(),
239:     -- ручное исправление: обязателен автор и причина
240:     check (source = 'SYSTEM' or (created_by is not null and reason is not null and length(trim(reason)) > 0))
241: );
242: -- одно действующее решение каждого вида на обращение
243: create unique index claim_decisions_current_uq on claim_decisions (claim_id, kind) where is_current;
244: create index claim_decisions_claim_idx      on claim_decisions (claim_id, created_at);
245: create index claim_decisions_supersedes_idx on claim_decisions (supersedes_id) where supersedes_id is not null;
246: create index claim_decisions_created_by_idx on claim_decisions (created_by) where created_by is not null;
247: 
248: -- ---------------------------------------------------------------------
249: -- История статусов (основа клиентской временной шкалы)
250: -- FK на status_transitions: недопустимый переход физически не попадёт в историю.
251: -- from_status = NULL — создание обращения.
252: -- ---------------------------------------------------------------------
253: 
254: create table claim_status_history (
255:     id                 bigint generated always as identity primary key,
256:     claim_id           bigint not null references claims (id),
257:     from_status        text,
258:     to_status          text   not null references claim_statuses (code),
259:     actor_type         text   not null check (actor_type in ('SYSTEM', 'CLIENT', 'OPERATOR', 'ADMIN')),
260:     actor_id           bigint references users (id),
261:     reason             text,
262:     visible_to_client  boolean not null default true,
263:     created_at         timestamptz not null default now(),
264:     foreign key (from_status, to_status) references status_transitions (from_status, to_status),
265:     check (actor_type = 'SYSTEM' or actor_id is not null)
266: );
267: create index claim_status_history_claim_idx on claim_status_history (claim_id, created_at);
268: create index claim_status_history_actor_idx on claim_status_history (actor_id) where actor_id is not null;
269: 
270: -- ---------------------------------------------------------------------
271: -- Общий журнал изменений (кто, что, было → стало, комментарий)
272: -- ---------------------------------------------------------------------
273: 
274: create table audit_log (
275:     id           bigint generated always as identity primary key,
276:     claim_id     bigint references claims (id),
277:     entity_type  text   not null,      -- CLAIM | FILE | DECISION | ASSIGNMENT ...
278:     entity_id    bigint,
279:     action       text   not null,      -- CREATE | UPDATE | STATUS_CHANGE | OVERRIDE | ASSIGN ...
280:     old_value    jsonb,
281:     new_value    jsonb,
282:     actor_type   text   not null check (actor_type in ('SYSTEM', 'CLIENT', 'OPERATOR', 'ADMIN')),
283:     actor_id     bigint references users (id),
284:     comment      text,
285:     created_at   timestamptz not null default now()
286: );
287: create index audit_log_claim_idx  on audit_log (claim_id, created_at) where claim_id is not null;
288: create index audit_log_entity_idx on audit_log (entity_type, entity_id);
289: create index audit_log_actor_idx  on audit_log (actor_id) where actor_id is not null;
290: 
291: -- ---------------------------------------------------------------------
292: -- Уведомления клиенту (in-app; push/email — через тот же журнал)
293: -- ---------------------------------------------------------------------
294: 
295: create table notifications (
296:     id          bigint generated always as identity primary key,
297:     user_id     bigint not null references users (id),
298:     claim_id    bigint references claims (id),
299:     type        text   not null,      -- STATUS_CHANGED | DOCUMENTS_REQUIRED | OPERATOR_ASSIGNED ...
300:     title       text   not null,
301:     body        text   not null,
302:     channel     text   not null default 'IN_APP' check (channel in ('IN_APP', 'PUSH', 'EMAIL')),
303:     created_at  timestamptz not null default now(),
304:     sent_at     timestamptz,
305:     read_at     timestamptz
306: );
307: create index notifications_user_idx   on notifications (user_id, created_at desc);
308: create index notifications_unread_idx on notifications (user_id) where read_at is null;
309: create index notifications_claim_idx  on notifications (claim_id) where claim_id is not null;
310: 
311: -- ---------------------------------------------------------------------
312: -- Фоновые задачи (ML-анализ, маршрутизация, рассылка).
313: -- Забираются воркером через FOR UPDATE SKIP LOCKED.
314: -- Если ML недоступен — задача остаётся PENDING и повторяется с backoff.
315: -- ---------------------------------------------------------------------
316: 
317: create table background_jobs (
318:     id            bigint generated always as identity primary key,
319:     type          text    not null check (type in ('ANALYZE_IMAGE', 'ROUTE_CLAIM', 'SEND_NOTIFICATION')),
320:     payload       jsonb   not null,
321:     dedup_key     text    unique,        -- напр. 'ANALYZE_IMAGE:file:42' — не ставим задачу дважды
322:     status        text    not null default 'PENDING'
323:                   check (status in ('PENDING', 'RUNNING', 'DONE', 'FAILED')),
324:     attempts      integer not null default 0,
325:     max_attempts  integer not null default 5,
326:     run_after     timestamptz not null default now(),
327:     locked_at     timestamptz,
328:     locked_by     text,
329:     last_error    text,
330:     created_at    timestamptz not null default now(),
331:     finished_at   timestamptz
332: );
333: create index background_jobs_pending_idx on background_jobs (run_after) where status = 'PENDING';
334: create index background_jobs_running_idx on background_jobs (locked_at) where status = 'RUNNING';
335: 
336: -- ---------------------------------------------------------------------
337: -- Триггеры: защитная сетка конечного автомата на уровне БД
338: -- (основная логика переходов — в сервисе на Kotlin)
339: -- ---------------------------------------------------------------------
340: 
341: create function claims_before_update() returns trigger
342: language plpgsql as $$
343: begin
344:     if new.status is distinct from old.status then
345:         if not exists (
346:             select 1 from status_transitions
347:             where from_status = old.status and to_status = new.status
348:         ) then
349:             raise exception 'Недопустимый переход статуса: % -> %', old.status, new.status
350:                 using errcode = 'check_violation';
351:         end if;
352:     end if;
353:     new.updated_at := now();
354:     return new;
355: end;
356: $$;
357: 
358: create trigger claims_before_update_trg
359:     before update on claims
360:     for each row execute function claims_before_update();
361: 
362: create function status_history_check_actor() returns trigger
363: language plpgsql as $$
364: begin
365:     if new.from_status is not null and not exists (
366:         select 1 from status_transitions
367:         where from_status = new.from_status
368:           and to_status   = new.to_status
369:           and new.actor_type = any (allowed_actors)
370:     ) then
371:         raise exception 'Актор % не может выполнить переход % -> %',
372:             new.actor_type, new.from_status, new.to_status
373:             using errcode = 'insufficient_privilege';
374:     end if;
375:     return new;
376: end;
377: $$;
378: 
379: create trigger status_history_check_actor_trg
380:     before insert on claim_status_history
381:     for each row execute function status_history_check_actor();
382: 
383: -- ---------------------------------------------------------------------
384: -- Представления
385: -- ---------------------------------------------------------------------
386: 
387: -- Временная шкала для клиента: только видимые клиенту события
388: create view claim_client_timeline as
389: select h.claim_id,
390:        h.created_at,
391:        h.to_status          as status,
392:        s.name_for_client    as title,
393:        h.reason             as comment
394: from claim_status_history h
395: join claim_statuses s on s.code = h.to_status
396: where h.visible_to_client;
397: 
398: -- Нагрузка на очередь по направлениям (для детекта перегрузки)
399: create view queue_load as
400: select d.code                                              as direction_code,
401:        count(c.id)                                         as queued,
402:        count(c.id) filter (where c.priority >= 3)          as queued_urgent,
403:        count(c.id) filter (where c.sla_due_at < now())     as overdue,
404:        min(c.submitted_at)                                 as oldest_submitted_at
405: from directions d
406: left join claims c on c.direction_code = d.code and c.status = 'QUEUED'
407: group by d.code;
408: 
409: -- Загрузка операторов
410: create view operator_load as
411: select u.id                    as operator_id,
412:        u.full_name,
413:        u.max_active_claims,
414:        count(c.id)             as active_claims
415: from users u
416: left join claims c on c.assigned_operator_id = u.id and c.status in ('ASSIGNED', 'IN_REVIEW')
417: where u.role = 'OPERATOR' and u.is_active
418: group by u.id;
````

## File: server/src/main/resources/db/migration/V2__reference_data.sql
````sql
 1: -- =====================================================================
 2: -- V2: справочные данные
 3: -- Значения — предварительные, уточняются по вопросам 2, 13, 25, 31, 32.
 4: -- =====================================================================
 5: 
 6: insert into claim_statuses (code, name_for_client, is_final, sort_order) values
 7:     ('DRAFT',       'Черновик',                              false, 10),
 8:     ('SUBMITTED',   'Обращение отправлено',                  false, 20),
 9:     ('NEEDS_INFO',  'Нужны дополнительные материалы',        false, 30),
10:     ('IN_ANALYSIS', 'Проверяем материалы',                   false, 40),
11:     ('QUEUED',      'Ожидает рассмотрения',                  false, 50),
12:     ('ASSIGNED',    'Назначен специалист',                   false, 60),
13:     ('IN_REVIEW',   'Специалист рассматривает обращение',    false, 70),
14:     ('COMPLETED',   'Рассмотрение завершено',                true,  80),
15:     ('CANCELLED',   'Обращение отозвано',                    true,  90);
16: 
17: insert into status_transitions (from_status, to_status, allowed_actors) values
18:     -- клиент
19:     ('DRAFT',       'SUBMITTED',   array['CLIENT']),
20:     ('DRAFT',       'CANCELLED',   array['CLIENT']),
21:     ('NEEDS_INFO',  'SUBMITTED',   array['CLIENT']),               -- дозагрузил материалы
22:     ('NEEDS_INFO',  'CANCELLED',   array['CLIENT', 'SYSTEM']),     -- отозвал / истёк срок
23:     -- система: проверка формата и комплектности
24:     ('SUBMITTED',   'NEEDS_INFO',  array['SYSTEM']),               -- неполный комплект
25:     ('SUBMITTED',   'IN_ANALYSIS', array['SYSTEM']),
26:     -- система: анализ изображений и маршрутизация
27:     ('IN_ANALYSIS', 'NEEDS_INFO',  array['SYSTEM']),               -- плохое качество фото
28:     ('IN_ANALYSIS', 'QUEUED',      array['SYSTEM']),
29:     -- назначение
30:     ('QUEUED',      'ASSIGNED',    array['SYSTEM', 'OPERATOR', 'ADMIN']),
31:     ('ASSIGNED',    'QUEUED',      array['OPERATOR', 'ADMIN']),    -- снять назначение
32:     ('ASSIGNED',    'IN_REVIEW',   array['OPERATOR']),
33:     -- работа оператора
34:     ('IN_REVIEW',   'NEEDS_INFO',  array['OPERATOR']),             -- запрос документов
35:     ('IN_REVIEW',   'QUEUED',      array['OPERATOR', 'ADMIN']),    -- смена направления
36:     ('IN_REVIEW',   'COMPLETED',   array['OPERATOR']);
37: 
38: insert into event_types (code, name) values
39:     ('CAR_ACCIDENT', 'ДТП'),
40:     ('CAR_DAMAGE',   'Повреждение автомобиля без ДТП (град, падение предмета, вандализм)'),
41:     ('CAR_GLASS',    'Повреждение стекла');
42: 
43: insert into document_types (code, name, is_image, allowed_mime_types, max_size_bytes) values
44:     ('DAMAGE_PHOTO',         'Фото повреждений',                       true,
45:         array['image/jpeg', 'image/png', 'image/heic'],                     20 * 1024 * 1024),
46:     ('ACCIDENT_NOTICE',      'Извещение о ДТП',                        false,
47:         array['image/jpeg', 'image/png', 'application/pdf'],                20 * 1024 * 1024),
48:     ('DRIVER_LICENSE',       'Водительское удостоверение',             false,
49:         array['image/jpeg', 'image/png', 'application/pdf'],                10 * 1024 * 1024),
50:     ('VEHICLE_REGISTRATION', 'Свидетельство о регистрации ТС',         false,
51:         array['image/jpeg', 'image/png', 'application/pdf'],                10 * 1024 * 1024),
52:     ('POLICE_REPORT',        'Справка из полиции',                     false,
53:         array['image/jpeg', 'image/png', 'application/pdf'],                20 * 1024 * 1024),
54:     ('OTHER',                'Прочие документы',                       false,
55:         array['image/jpeg', 'image/png', 'application/pdf'],                20 * 1024 * 1024);
56: 
57: insert into required_documents (event_type, document_type, min_count) values
58:     ('CAR_ACCIDENT', 'DAMAGE_PHOTO',         3),
59:     ('CAR_ACCIDENT', 'ACCIDENT_NOTICE',      1),
60:     ('CAR_ACCIDENT', 'DRIVER_LICENSE',       1),
61:     ('CAR_ACCIDENT', 'VEHICLE_REGISTRATION', 1),
62:     ('CAR_DAMAGE',   'DAMAGE_PHOTO',         3),
63:     ('CAR_DAMAGE',   'VEHICLE_REGISTRATION', 1),
64:     ('CAR_DAMAGE',   'POLICE_REPORT',        1),
65:     ('CAR_GLASS',    'DAMAGE_PHOTO',         2),
66:     ('CAR_GLASS',    'VEHICLE_REGISTRATION', 1);
67: 
68: insert into directions (code, name, description) values
69:     ('AUTO_SIMPLE',   'Простые автокейсы',   'Один участник, лёгкие повреждения, высокая уверенность модели'),
70:     ('AUTO_COMPLEX',  'Сложные автокейсы',   'Несколько участников, серьёзные/множественные повреждения'),
71:     ('GLASS',         'Стёкла',              'Повреждение стекла без других повреждений'),
72:     ('MANUAL_REVIEW', 'Ручная проверка',     'Сомнительные случаи: низкая уверенность, дубли, противоречия');
````

## File: server/src/main/resources/db/migration/V3__mobile_client_web_operator.sql
````sql
  1: -- =====================================================================
  2: -- V3: разделение каналов — клиент в мобильном приложении, оператор в веб-интерфейсе
  3: -- =====================================================================
  4: 
  5: -- ---------------------------------------------------------------------
  6: -- Пользователи: клиент входит по телефону, сотрудник — по email
  7: -- ---------------------------------------------------------------------
  8: 
  9: alter table users alter column email drop not null;
 10: 
 11: create unique index users_phone_uq on users (phone) where phone is not null;
 12: 
 13: alter table users
 14:     add column availability text check (availability in ('ONLINE', 'BREAK', 'OFFLINE')),  -- только для сотрудников
 15:     add column last_seen_at timestamptz,
 16:     add constraint users_login_by_role_chk check (
 17:         (role = 'CLIENT' and phone is not null)
 18:         or (role <> 'CLIENT' and email is not null)
 19:     ),
 20:     add constraint users_availability_staff_only_chk check (
 21:         role <> 'CLIENT' or availability is null
 22:     );
 23: 
 24: -- ---------------------------------------------------------------------
 25: -- Устройства клиента (push через FCM / APNs)
 26: -- ---------------------------------------------------------------------
 27: 
 28: create table user_devices (
 29:     id            bigint generated always as identity primary key,
 30:     user_id       bigint  not null references users (id) on delete cascade,
 31:     platform      text    not null check (platform in ('ANDROID', 'IOS')),
 32:     installation_id text  not null,          -- id установки приложения, генерирует само приложение
 33:     push_token    text,                      -- обновляется приложением; null — push отключён
 34:     app_version   text,
 35:     os_version    text,
 36:     is_active     boolean not null default true,   -- false, если FCM/APNs сообщили, что токен недействителен
 37:     created_at    timestamptz not null default now(),
 38:     last_seen_at  timestamptz not null default now(),
 39:     unique (user_id, installation_id)
 40: );
 41: create unique index user_devices_push_token_uq on user_devices (push_token) where push_token is not null;
 42: 
 43: -- ---------------------------------------------------------------------
 44: -- Сессии: долгие на телефоне (refresh-токен на устройство), короткие в вебе
 45: -- Хранится только хеш refresh-токена.
 46: -- ---------------------------------------------------------------------
 47: 
 48: create table auth_sessions (
 49:     id                  bigint generated always as identity primary key,
 50:     user_id             bigint not null references users (id) on delete cascade,
 51:     client_type         text   not null check (client_type in ('MOBILE', 'WEB')),
 52:     device_id           bigint references user_devices (id) on delete cascade,
 53:     refresh_token_hash  text   not null unique,
 54:     user_agent          text,
 55:     created_at          timestamptz not null default now(),
 56:     last_used_at        timestamptz not null default now(),
 57:     expires_at          timestamptz not null,
 58:     revoked_at          timestamptz,
 59:     check (client_type = 'WEB' or device_id is not null)
 60: );
 61: create index auth_sessions_user_idx   on auth_sessions (user_id) where revoked_at is null;
 62: create index auth_sessions_device_idx on auth_sessions (device_id) where device_id is not null;
 63: 
 64: -- ---------------------------------------------------------------------
 65: -- Запросы дополнительных материалов
 66: -- Клиент в приложении видит чек-лист «что загрузить», оператор создаёт запрос в вебе.
 67: -- Система создаёт такой же запрос, если не прошла проверка комплектности.
 68: -- ---------------------------------------------------------------------
 69: 
 70: create table info_requests (
 71:     id            bigint generated always as identity primary key,
 72:     claim_id      bigint not null references claims (id),
 73:     source        text   not null check (source in ('SYSTEM', 'OPERATOR')),
 74:     requested_by  bigint references users (id),
 75:     message       text   not null,                 -- текст для клиента
 76:     status        text   not null default 'OPEN' check (status in ('OPEN', 'FULFILLED', 'CANCELLED')),
 77:     due_at        timestamptz,
 78:     created_at    timestamptz not null default now(),
 79:     closed_at     timestamptz,
 80:     check (source = 'SYSTEM' or requested_by is not null),
 81:     check ((status = 'OPEN') = (closed_at is null))
 82: );
 83: -- у обращения не больше одного открытого запроса — клиенту всегда ясно, что делать
 84: create unique index info_requests_one_open_uq on info_requests (claim_id) where status = 'OPEN';
 85: create index info_requests_claim_idx        on info_requests (claim_id, created_at);
 86: create index info_requests_requested_by_idx on info_requests (requested_by) where requested_by is not null;
 87: 
 88: create table info_request_items (
 89:     id             bigint generated always as identity primary key,
 90:     request_id     bigint   not null references info_requests (id) on delete cascade,
 91:     document_type  text     references document_types (code),  -- нужен документ/фото
 92:     field_name     text,                                        -- или нужно заполнить поле (event_location, ...)
 93:     min_count      smallint not null default 1 check (min_count > 0),
 94:     comment        text,                                        -- «сфотографируйте задний бампер ближе»
 95:     is_fulfilled   boolean  not null default false,
 96:     check (document_type is not null or field_name is not null)
 97: );
 98: create index info_request_items_request_idx on info_request_items (request_id);
 99: 
100: -- ---------------------------------------------------------------------
101: -- Комментарии по обращению
102: -- INTERNAL — заметки сотрудников в веб-карточке, клиенту не отдаются никогда.
103: -- CLIENT   — сообщение, которое клиент увидит в приложении.
104: -- ---------------------------------------------------------------------
105: 
106: create table claim_comments (
107:     id          bigint generated always as identity primary key,
108:     claim_id    bigint not null references claims (id),
109:     author_id   bigint not null references users (id),
110:     visibility  text   not null check (visibility in ('INTERNAL', 'CLIENT')),
111:     body        text   not null check (length(trim(body)) > 0),
112:     created_at  timestamptz not null default now()
113: );
114: create index claim_comments_claim_idx  on claim_comments (claim_id, created_at);
115: create index claim_comments_author_idx on claim_comments (author_id);
116: 
117: -- ---------------------------------------------------------------------
118: -- Уведомления: данные для перехода по push в нужный экран приложения
119: -- ---------------------------------------------------------------------
120: 
121: alter table notifications
122:     add column payload jsonb not null default '{}'::jsonb;   -- {"screen":"claim","claimId":42}
123: 
124: -- ---------------------------------------------------------------------
125: -- Представления под интерфейсы
126: -- ---------------------------------------------------------------------
127: 
128: -- Мобильное приложение: список обращений клиента
129: create view client_claim_list as
130: select c.id,
131:        c.client_id,
132:        c.claim_number,
133:        c.status,
134:        s.name_for_client                         as status_title,
135:        s.is_final,
136:        et.name                                   as event_type_name,
137:        c.event_at,
138:        c.created_at,
139:        c.updated_at,
140:        (r.id is not null)                        as action_required,   -- есть открытый запрос материалов
141:        r.message                                 as action_message
142: from claims c
143: join claim_statuses s    on s.code = c.status
144: left join event_types et on et.code = c.event_type
145: left join info_requests r on r.claim_id = c.id and r.status = 'OPEN';
146: 
147: -- Веб оператора: строки таблицы очереди и «моих» обращений
148: create view operator_claim_list as
149: select c.id,
150:        c.claim_number,
151:        c.status,
152:        c.direction_code,
153:        d.name                                    as direction_name,
154:        c.priority,
155:        c.requires_manual_review,
156:        c.event_type,
157:        et.name                                   as event_type_name,
158:        c.client_id,
159:        u.full_name                               as client_name,
160:        p.policy_number,
161:        c.assigned_operator_id,
162:        op.full_name                              as assigned_operator_name,
163:        c.submitted_at,
164:        c.sla_due_at,
165:        (c.sla_due_at is not null and c.sla_due_at < now() and not s.is_final) as is_overdue,
166:        (select count(*) from claim_files f
167:          where f.claim_id = c.id and f.status = 'ACCEPTED')                  as files_count,
168:        c.duplicate_of_claim_id is not null                                  as has_duplicate,
169:        c.updated_at
170: from claims c
171: join claim_statuses s    on s.code = c.status
172: join users u             on u.id = c.client_id
173: left join policies p     on p.id = c.policy_id
174: left join directions d   on d.code = c.direction_code
175: left join event_types et on et.code = c.event_type
176: left join users op       on op.id = c.assigned_operator_id
177: where c.status <> 'DRAFT';   -- черновики оператору не видны
````

## File: server/src/main/resources/db/migration/V4__align_with_answers.sql
````sql
  1: -- =====================================================================
  2: -- V4: приведение схемы к ответам на вопросы документа уточнений
  3: -- Номера в комментариях — номера вопросов. Решения сведены в docs/OPEN_QUESTIONS.md.
  4: -- =====================================================================
  5: 
  6: -- ---------------------------------------------------------------------
  7: -- Статусы (31, 32, 12, 34)
  8: -- ---------------------------------------------------------------------
  9: 
 10: alter table claim_statuses
 11:     add column visible_to_client boolean not null default true,   -- 12: что клиент видит в таймлайне
 12:     add column sla_hours         integer check (sla_hours > 0);    -- 34: учебный срок нахождения в статусе
 13: 
 14: -- 12: очередь и назначение сотрудника — внутренние этапы
 15: update claim_statuses set visible_to_client = false where code in ('QUEUED', 'ASSIGNED');
 16: update claim_statuses set name_for_client = 'Обращение закрыто без рассмотрения' where code = 'CANCELLED';
 17: 
 18: -- 34: учебные пороги (часы). Финальные статусы и черновик без срока.
 19: update claim_statuses set sla_hours = case code
 20:     when 'SUBMITTED'   then 1
 21:     when 'IN_ANALYSIS' then 1
 22:     when 'NEEDS_INFO'  then 168
 23:     when 'QUEUED'      then 4
 24:     when 'ASSIGNED'    then 2
 25:     when 'IN_REVIEW'   then 24
 26: end;
 27: 
 28: -- История: подпись события для клиента, если она отличается от названия статуса
 29: -- (повторная отправка после запроса — «Получены дополнительные материалы»)
 30: alter table claim_status_history add column client_title text;
 31: 
 32: update claim_status_history set visible_to_client = false where to_status in ('QUEUED', 'ASSIGNED');
 33: 
 34: -- 31, 32: закрыть без обработки может оператор/администратор; администратор может исправить ошибочное состояние
 35: update status_transitions set allowed_actors = array['CLIENT', 'SYSTEM', 'OPERATOR', 'ADMIN']
 36:     where from_status = 'NEEDS_INFO' and to_status = 'CANCELLED';
 37: update status_transitions set allowed_actors = array['SYSTEM', 'ADMIN']
 38:     where from_status = 'IN_ANALYSIS' and to_status = 'QUEUED';
 39: 
 40: insert into status_transitions (from_status, to_status, allowed_actors) values
 41:     ('QUEUED',      'CANCELLED', array['OPERATOR', 'ADMIN']),   -- закрыть без обработки (дубль, вне договора…)
 42:     ('ASSIGNED',    'CANCELLED', array['OPERATOR', 'ADMIN']),
 43:     ('IN_REVIEW',   'CANCELLED', array['OPERATOR', 'ADMIN']),
 44:     ('IN_ANALYSIS', 'CANCELLED', array['ADMIN']),
 45:     ('NEEDS_INFO',  'QUEUED',    array['ADMIN']),               -- исправление: материалы не нужны
 46:     ('COMPLETED',   'IN_REVIEW', array['ADMIN']),               -- исправление: переоткрыть рассмотрение
 47:     ('CANCELLED',   'QUEUED',    array['ADMIN']);               -- исправление: закрыто по ошибке
 48: 
 49: -- 32, 38: действия администратора и закрытие сотрудником — только с причиной (запись в журнале)
 50: alter table claim_status_history add constraint claim_status_history_reason_chk check (
 51:     (actor_type <> 'ADMIN' and (to_status <> 'CANCELLED' or actor_type = 'CLIENT'))
 52:     or length(trim(coalesce(reason, ''))) > 0
 53: );
 54: 
 55: -- 34: время входа в текущий статус; от него считается превышение срока
 56: alter table claims add column status_changed_at timestamptz;
 57: update claims c set status_changed_at = coalesce(
 58:     (select max(h.created_at) from claim_status_history h where h.claim_id = c.id), c.created_at);
 59: alter table claims alter column status_changed_at set not null,
 60:                    alter column status_changed_at set default now();
 61: 
 62: -- ---------------------------------------------------------------------
 63: -- Приоритет (27): обычный, повышенный, высокий
 64: -- ---------------------------------------------------------------------
 65: 
 66: alter table claims drop constraint claims_priority_check;
 67: alter table claims add constraint claims_priority_check check (priority between 1 and 3);  -- 1 обычный, 2 повышенный, 3 высокий
 68: 
 69: -- ---------------------------------------------------------------------
 70: -- Направления (25): обычная обработка и ручная проверка; «запрос материалов» — статус NEEDS_INFO
 71: -- ---------------------------------------------------------------------
 72: 
 73: insert into directions (code, name, description) values
 74:     ('STANDARD', 'Обычная обработка', 'Комплект полный, автоматическая проверка без замечаний');
 75: 
 76: -- Перенос с прежних демо-направлений (данные вымышленные, промышленной эксплуатации ещё не было)
 77: update claims set direction_code = 'STANDARD' where direction_code in ('AUTO_SIMPLE', 'AUTO_COMPLEX', 'GLASS');
 78: insert into operator_directions (operator_id, direction_code)
 79:     select distinct operator_id, 'STANDARD' from operator_directions
 80:     where direction_code in ('AUTO_SIMPLE', 'AUTO_COMPLEX', 'GLASS')
 81:     on conflict do nothing;
 82: delete from operator_directions where direction_code in ('AUTO_SIMPLE', 'AUTO_COMPLEX', 'GLASS');
 83: update claim_decisions set value = jsonb_set(value, '{direction}', '"STANDARD"')
 84:     where kind = 'ROUTING' and value ->> 'direction' in ('AUTO_SIMPLE', 'AUTO_COMPLEX', 'GLASS');
 85: delete from directions where code in ('AUTO_SIMPLE', 'AUTO_COMPLEX', 'GLASS');
 86: update directions set description = 'Сомнительный результат: низкая уверенность модели, плохое качество, дубль, противоречия'
 87:     where code = 'MANUAL_REVIEW';
 88: 
 89: -- ---------------------------------------------------------------------
 90: -- Решения (36, 37, 38, 1): подтверждение без причины, исправление с причиной, итог рассмотрения
 91: -- ---------------------------------------------------------------------
 92: 
 93: alter table claim_decisions
 94:     add column action text not null default 'SET' check (action in ('SET', 'CONFIRM', 'OVERRIDE'));
 95: 
 96: -- прежние ручные исправления (демо) — это OVERRIDE
 97: update claim_decisions set action = 'OVERRIDE' where source = 'OPERATOR' and supersedes_id is not null;
 98: 
 99: alter table claim_decisions drop constraint claim_decisions_check;
100: alter table claim_decisions add constraint claim_decisions_action_chk check (
101:     (source = 'SYSTEM' and action = 'SET')
102:     or (source = 'OPERATOR' and created_by is not null
103:         and (action = 'CONFIRM' or length(trim(coalesce(reason, ''))) > 0)   -- 38: причина для SET и OVERRIDE
104:         and (action = 'SET' or supersedes_id is not null))                    -- подтверждение/исправление ссылается на исходное
105: );
106: 
107: -- 1, 36: итог рассмотрения фиксирует оператор (это не решение о выплате)
108: alter table claim_decisions drop constraint claim_decisions_kind_check;
109: alter table claim_decisions add constraint claim_decisions_kind_check
110:     check (kind in ('COMPLETENESS', 'DUPLICATE', 'DAMAGE', 'ROUTING', 'PRIORITY', 'REVIEW_RESULT'));
111: 
112: -- ---------------------------------------------------------------------
113: -- Поля по типу события (6, 7, 2): общие поля едины, дополнительные — из справочника
114: -- ---------------------------------------------------------------------
115: 
116: -- Дополнительные сведения, специфичные для типа события (обстоятельства, вызывали ли ГИБДД, …)
117: alter table claims add column event_details jsonb not null default '{}'::jsonb;
118: 
119: create table event_type_fields (
120:     event_type  text     not null references event_types (code),
121:     field_code  text     not null,         -- для CORE — имя поля API (eventLocation…), для DETAIL — ключ в event_details
122:     title       text     not null,
123:     kind        text     not null check (kind in ('CORE', 'DETAIL')),
124:     value_type  text     not null default 'STRING' check (value_type in ('STRING', 'BOOLEAN', 'NUMBER', 'LIST')),
125:     required    boolean  not null,
126:     sort_order  smallint not null,
127:     primary key (event_type, field_code)
128: );
129: 
130: insert into event_type_fields (event_type, field_code, title, kind, value_type, required, sort_order)
131: select t.code, f.field_code, f.title, 'CORE', f.value_type, true, f.sort_order
132: from event_types t
133: cross join (values
134:     ('eventLocation', 'Место события',               'STRING', 10),
135:     ('description',   'Описание события',            'STRING', 20),
136:     ('contactPhone',  'Телефон для уведомлений',     'STRING', 30)
137: ) as f (field_code, title, value_type, sort_order);
138: 
139: insert into event_type_fields (event_type, field_code, title, kind, value_type, required, sort_order) values
140:     ('CAR_ACCIDENT', 'participants',  'Участники происшествия',        'CORE',   'LIST',    true,  40),
141:     ('CAR_ACCIDENT', 'circumstances', 'Обстоятельства происшествия',   'DETAIL', 'STRING',  true,  50),
142:     ('CAR_ACCIDENT', 'policeCalled',  'Вызывали ГИБДД',                'DETAIL', 'BOOLEAN', false, 60),
143:     ('CAR_ACCIDENT', 'europrotocol',  'Оформлено по европротоколу',    'DETAIL', 'BOOLEAN', false, 70),
144:     ('CAR_DAMAGE',   'circumstances', 'Обстоятельства повреждения',    'DETAIL', 'STRING',  true,  50);
145: 
146: -- ---------------------------------------------------------------------
147: -- Документы (13, 14, 2)
148: -- ---------------------------------------------------------------------
149: 
150: -- 13: для ДТП — фотографии и извещение/заявление; сведения о ТС берутся из договора, обстоятельства — поле формы
151: delete from required_documents where event_type = 'CAR_ACCIDENT' and document_type in ('DRIVER_LICENSE', 'VEHICLE_REGISTRATION');
152: delete from required_documents where event_type in ('CAR_DAMAGE', 'CAR_GLASS') and document_type in ('VEHICLE_REGISTRATION', 'POLICE_REPORT');
153: update document_types set name = 'Извещение о ДТП / заявление' where code = 'ACCIDENT_NOTICE';
154: 
155: -- 14: база — JPEG, PNG, PDF; HEIC не поддерживаем
156: update document_types set allowed_mime_types = array_remove(allowed_mime_types, 'image/heic');
157: 
158: -- ---------------------------------------------------------------------
159: -- Запрос материалов (15, 16, 22): различаем «нет файла», «неверный формат», «плохое качество»
160: -- ---------------------------------------------------------------------
161: 
162: alter table info_request_items
163:     add column issue   text not null default 'MISSING' check (issue in ('MISSING', 'INVALID_FORMAT', 'LOW_QUALITY')),
164:     add column hint    text,                                        -- 22: подсказка, как исправить
165:     add column file_id bigint references claim_files (id);          -- 16: какой файл заменить
166: create index info_request_items_file_idx on info_request_items (file_id) where file_id is not null;
167: 
168: -- ---------------------------------------------------------------------
169: -- Анализ изображений (19, 23, 51)
170: -- ---------------------------------------------------------------------
171: 
172: alter table image_analyses
173:     add column damage_detected boolean,     -- 19: есть ли видимая область повреждения (обязательный минимум)
174:     add column car_part        text,        -- 19: часть автомобиля (рекомендуется)
175:     add column damage_area     jsonb;       -- рамка области повреждения для показа оператору
176: 
177: -- 51: оператор видит, что анализ ещё не завершён
178: alter table claim_files
179:     add column analysis_status text not null default 'NOT_REQUIRED'
180:         check (analysis_status in ('NOT_REQUIRED', 'PENDING', 'DONE', 'FAILED'));
181: 
182: -- ---------------------------------------------------------------------
183: -- Уведомления (44): каналы кроме внутреннего центра — имитация
184: -- ---------------------------------------------------------------------
185: 
186: alter table notifications drop constraint notifications_channel_check;
187: alter table notifications add constraint notifications_channel_check
188:     check (channel in ('IN_APP', 'PUSH', 'EMAIL', 'SMS'));
189: 
190: -- ---------------------------------------------------------------------
191: -- Сроки (34): единственный срок sla_due_at заменён на «время входа в статус + срок статуса»
192: -- ---------------------------------------------------------------------
193: 
194: drop view operator_claim_list;
195: drop view queue_load;
196: drop view claim_client_timeline;
197: drop index claims_queue_idx;
198: alter table claims drop column sla_due_at;
199: 
200: create index claims_queue_idx on claims (direction_code, priority desc, status_changed_at) where status = 'QUEUED';
201: 
202: create view claim_client_timeline as
203: select h.claim_id,
204:        h.id                                        as history_id,
205:        h.created_at,
206:        h.to_status                                 as status,
207:        coalesce(h.client_title, s.name_for_client) as title,
208:        h.reason                                    as comment
209: from claim_status_history h
210: join claim_statuses s on s.code = h.to_status
211: where h.visible_to_client;
212: 
213: create view operator_claim_list as
214: select c.id,
215:        c.claim_number,
216:        c.status,
217:        c.direction_code,
218:        d.name                                    as direction_name,
219:        c.priority,
220:        c.requires_manual_review,
221:        c.event_type,
222:        et.name                                   as event_type_name,
223:        c.client_id,
224:        u.full_name                               as client_name,
225:        p.policy_number,
226:        c.assigned_operator_id,
227:        op.full_name                              as assigned_operator_name,
228:        c.submitted_at,
229:        c.created_at,
230:        c.status_changed_at,
231:        c.status_changed_at + make_interval(hours => s.sla_hours)                  as due_at,
232:        (s.sla_hours is not null
233:             and c.status_changed_at + make_interval(hours => s.sla_hours) < now()) as is_overdue,
234:        (select count(*) from claim_files f
235:          where f.claim_id = c.id and f.status = 'ACCEPTED')                      as files_count,
236:        (select count(*) from claim_files f
237:          where f.claim_id = c.id and f.analysis_status = 'PENDING')              as analyses_pending,
238:        c.duplicate_of_claim_id is not null                                      as has_duplicate,
239:        c.updated_at
240: from claims c
241: join claim_statuses s    on s.code = c.status
242: join users u             on u.id = c.client_id
243: left join policies p     on p.id = c.policy_id
244: left join directions d   on d.code = c.direction_code
245: left join event_types et on et.code = c.event_type
246: left join users op       on op.id = c.assigned_operator_id
247: where c.status <> 'DRAFT';
248: 
249: create view queue_load as
250: select d.code                                                    as direction_code,
251:        count(c.id)                                               as queued,
252:        count(c.id) filter (where c.priority >= 3)                as queued_urgent,
253:        count(c.id) filter (where c.status_changed_at + make_interval(hours => s.sla_hours) < now()) as overdue,
254:        min(c.status_changed_at)                                  as oldest_queued_at
255: from directions d
256: left join claims c on c.direction_code = d.code and c.status = 'QUEUED'
257: left join claim_statuses s on s.code = c.status
258: group by d.code;
````

## File: server/src/main/resources/db/migration/V5__client_comment.sql
````sql
 1: -- =====================================================================
 2: -- V5: текст для клиента отдельно от внутренней причины (вопрос 12)
 3: -- reason        — внутренняя причина перехода (журнал, карточка оператора)
 4: -- client_comment — что клиент видит в таймлайне; null — ничего не показываем
 5: -- =====================================================================
 6: 
 7: alter table claim_status_history add column client_comment text;
 8: 
 9: -- Прежние системные пояснения о недостающих материалах предназначались клиенту
10: update claim_status_history set client_comment = reason
11:     where actor_type = 'SYSTEM' and to_status = 'NEEDS_INFO' and reason is not null;
12: 
13: drop view claim_client_timeline;
14: create view claim_client_timeline as
15: select h.claim_id,
16:        h.id                                        as history_id,
17:        h.created_at,
18:        h.to_status                                 as status,
19:        coalesce(h.client_title, s.name_for_client) as title,
20:        h.client_comment                            as comment
21: from claim_status_history h
22: join claim_statuses s on s.code = h.to_status
23: where h.visible_to_client;
````

## File: server/src/main/resources/db/migration/V6__drop_unused_views.sql
````sql
1: -- =====================================================================
2: -- V6: удаление неиспользуемого представления.
3: -- claim_client_timeline дублировало запрос таймлайна клиента, который сервер строит сам.
4: -- =====================================================================
5: 
6: drop view if exists claim_client_timeline;
````

## File: server/src/main/resources/db/migration/V7__review_fixes.sql
````sql
 1: -- =====================================================================
 2: -- V7: правки по ревью.
 3: -- 1. Клиент может удалить лишний файл из черновика — статус DELETED (содержимое удаляется из хранилища).
 4: -- 2. dedup_key уникален только среди активных задач: завершённая задача не мешает поставить такую же снова.
 5: -- =====================================================================
 6: 
 7: alter table claim_files drop constraint claim_files_status_check;
 8: alter table claim_files add constraint claim_files_status_check
 9:     check (status in ('UPLOADED', 'ACCEPTED', 'REJECTED', 'DUPLICATE', 'REPLACED', 'DELETED'));
10: 
11: alter table background_jobs drop constraint background_jobs_dedup_key_key;
12: create unique index background_jobs_dedup_active_uq on background_jobs (dedup_key)
13:     where status in ('PENDING', 'RUNNING');
````

## File: server/src/main/resources/openapi/index.html
````html
1: <!doctype html>
2: <html lang="ru"><head><meta charset="utf-8"><meta name="viewport" content="width=device-width, initial-scale=1"><title>Т-Страхование API</title><link rel="stylesheet" href="/swagger/swagger-ui.css"></head>
3: <body><div id="swagger-ui"></div><script src="/swagger/swagger-ui-bundle.js"></script><script>
4: SwaggerUIBundle({url: '/openapi.json', dom_id: '#swagger-ui', deepLinking: true, persistAuthorization: false, validatorUrl: null});
5: </script></body></html>
````

## File: server/src/main/resources/application.yaml
````yaml
  1: ktor:
  2:   deployment:
  3:     port: "$PORT:8080"
  4:   application:
  5:     modules:
  6:       - ru.tinsurance.server.ApplicationKt.module
  7: 
  8: # Режим: dev — локальная разработка, prod — всё остальное.
  9: # Если APP_MODE не задан: dev при режиме разработки Ktor (запуск из IntelliJ и ./gradlew :server:run), иначе prod.
 10: app:
 11:   mode: "$APP_MODE:"
 12:   # Часовой пояс для фильтров очереди «с даты по дату», если веб оператора не передал свой (?tz=)
 13:   timeZone: "$APP_TIME_ZONE:Europe/Moscow"
 14: 
 15: # Значения по умолчанию совпадают с docker-compose.yml в корне проекта.
 16: # В другом окружении переопределяются переменными DB_URL / DB_USER / DB_PASSWORD.
 17: db:
 18:   url: "$DB_URL:jdbc:postgresql://localhost:5432/tstrah"
 19:   user: "$DB_USER:tstrah"
 20:   password: "$DB_PASSWORD:tstrah"
 21:   maxPoolSize: 10
 22: 
 23: jwt:
 24:   # Обязателен в prod (не короче 32 символов). В dev, если не задан, генерируется случайный на время запуска.
 25:   secret: "$JWT_SECRET:"
 26:   issuer: "tstrah-backend"
 27:   accessTokenTtlMinutes: 15
 28:   mobileRefreshTtlDays: 60   # телефон: вход живёт долго
 29:   webRefreshTtlHours: 12     # веб оператора: примерно рабочий день
 30: 
 31: # Откуда разрешено открывать веб оператора (dev-серверы React/Vite/Angular)
 32: cors:
 33:   allowedHosts:
 34:     - "localhost:3000"
 35:     - "localhost:5173"
 36:     - "localhost:4200"
 37: 
 38: # Правила обращений. Обязательные поля и документы по типу события — в справочниках БД
 39: # (event_type_fields, required_documents), см. docs/OPEN_QUESTIONS.md
 40: claims:
 41:   # Вопрос 34: срок на дозагрузку материалов, дней
 42:   infoRequestDueDays: 7
 43: 
 44: # Вымышленные тестовые данные (учётки описаны в demo/DemoData.kt).
 45: # По умолчанию: dev — создаются с dev-паролем, prod — нет. В prod DEMO_SEED=true требует DEMO_PASSWORD.
 46: demo:
 47:   seed: "$DEMO_SEED:"
 48:   password: "$DEMO_PASSWORD:"
 49: 
 50: # Файлы обращений: локальный диск или закрытый S3-бакет.
 51: storage:
 52:   provider: "$STORAGE_PROVIDER:local"
 53:   s3:
 54:     endpoint: "$S3_ENDPOINT:"
 55:     region: "$S3_REGION:ru-central-1"
 56:     bucket: "$S3_BUCKET:"
 57:     accessKeyId: "$S3_ACCESS_KEY_ID:"
 58:     secretAccessKey: "$S3_SECRET_ACCESS_KEY:"
 59:     pathStyle: "$S3_PATH_STYLE:true"
 60:     timeoutSeconds: "$S3_TIMEOUT_SECONDS:30"
 61:     connectTimeoutSeconds: "$S3_CONNECT_TIMEOUT_SECONDS:5"
 62:   # По умолчанию ~/.tstrah/files — не зависит от того, откуда запущен сервер
 63:   localDir: "$STORAGE_DIR:"
 64: 
 65: files:
 66:   # Вопрос 14: лимиты задаёт команда. Размер одного файла — в справочнике document_types.
 67:   maxFilesPerClaim: 15
 68:   maxTotalBytesPerClaim: 104857600   # 100 МБ
 69:   maxImagePixels: 50000000           # защита от «бомб» в изображениях
 70:   maxUploadRequestBytes: 22020096    # 21 МБ: самый большой файл (20 МБ) + служебная часть multipart
 71:   maxConcurrentProcessing: 4         # сколько загрузок одновременно проверяются в памяти, остальные ждут
 72:   phashMaxDistance: 5                # фото из разных обращений с отличием хэша до 5 бит из 64 — один снимок
 73: 
 74: # Шаг 3: фоновый анализ фото (раздел 6 требований)
 75: analysis:
 76:   # Адрес ML Image Service (POST {mlUrl}/analyze). Пусто — локальная проверка качества без определения вида повреждения
 77:   mlUrl: "$ML_URL:"
 78:   timeoutSeconds: 10            # 6.5: не ответил за 10 с — повтор
 79:   retryDelaysSeconds: "30,90,270"  # 6.5: паузы между повторами, потом «анализ недоступен»
 80:   modelVersion: "latest"
 81:   maxWaitMinutes: 15            # дольше обращение не ждёт анализ — уходит оператору с пометкой
 82:   routeRecheckSeconds: 30
 83: 
 84: routing:
 85:   confidenceThreshold: 0.65     # 6.4: уверенность ниже порога — ручная проверка (обоснование — за ML-инженером)
 86: 
 87: assignment:
 88:   autoAssign: true              # назначать обращения операторам на смене автоматически
 89:   # лимит обращений в работе, если у оператора не задан свой (users.max_active_claims)
 90:   defaultMaxActiveClaims: 5
 91: 
 92: jobs:
 93:   enabled: true                 # фоновый воркер
 94:   pollIntervalMs: 1000
 95:   batchSize: 10
 96:   concurrency: 4                # одновременно задач (и запросов к ML-сервису)
 97:   leaseSeconds: 300             # задача «зависла» у упавшего воркера дольше — возвращается в очередь
 98:   maintenanceSeconds: 60
 99: 
100: security:
101:   # Запросов к /auth/* в минуту с одного адреса
102:   authRequestsPerMinute: 30
103:   # Блокировка логина: столько неудачных попыток за окно → вход по нему закрыт на loginLockMinutes
104:   maxFailedLogins: 5
105:   failedLoginWindowMinutes: 15
106:   loginLockMinutes: 5
107:   # Максимальный размер JSON-запроса, байт
108:   maxJsonBodyBytes: 262144
109:   # Через сколько дней после истечения или выхода сессия удаляется из БД
110:   sessionRetentionDays: 30
111: 
112: dashboard:
113:   queuedThreshold: 20
114:   overdueThreshold: 5
````

## File: server/src/main/resources/logback.xml
````xml
 1: <configuration>
 2:     <appender name="STDOUT" class="ch.qos.logback.core.ConsoleAppender">
 3:         <encoder>
 4:             <pattern>%d{YYYY-MM-dd HH:mm:ss.SSS} [%thread] %-5level %logger{36} - %msg%n</pattern>
 5:         </encoder>
 6:     </appender>
 7:     <root level="info">
 8:         <appender-ref ref="STDOUT"/>
 9:     </root>
10:     <logger name="org.eclipse.jetty" level="INFO"/>
11:     <logger name="io.netty" level="INFO"/>
12: </configuration>
````

## File: server/src/test/kotlin/ru/tinsurance/server/files/StubS3Bucket.kt
````kotlin
 1: package ru.tinsurance.server.files
 2: 
 3: import com.sun.net.httpserver.HttpExchange
 4: import com.sun.net.httpserver.HttpServer
 5: import ru.tinsurance.server.TestDatabase
 6: import java.net.InetSocketAddress
 7: import java.util.concurrent.ConcurrentHashMap
 8: import java.util.concurrent.atomic.AtomicInteger
 9: 
10: internal class StubS3Bucket : AutoCloseable {
11:     val objects = ConcurrentHashMap<String, ByteArray>()
12:     val reads = AtomicInteger()
13:     @Volatile var deniedMethod: String? = null
14: 
15:     private val server = HttpServer.create(InetSocketAddress("127.0.0.1", 0), 0).apply {
16:         createContext("/test-bucket/", ::handle)
17:         start()
18:     }
19: 
20:     fun config() = TestDatabase.config(
21:         "storage.provider" to "s3",
22:         "storage.s3.endpoint" to "http://127.0.0.1:${server.address.port}",
23:         "storage.s3.bucket" to "test-bucket",
24:         "storage.s3.accessKeyId" to "fake-access-key",
25:         "storage.s3.secretAccessKey" to SECRET,
26:     )
27: 
28:     private fun handle(exchange: HttpExchange) = exchange.use { request ->
29:         val key = request.requestURI.path.removePrefix("/test-bucket/")
30:         if (!request.requestHeaders.getFirst("Authorization").orEmpty().startsWith("AWS4-HMAC-SHA256 ") ||
31:             request.requestMethod == deniedMethod
32:         ) {
33:             request.error(403, "AccessDenied")
34:             return@use
35:         }
36:         when (request.requestMethod) {
37:             "PUT" -> {
38:                 objects[key] = request.requestBody.use { it.readBytes() }
39:                 request.sendResponseHeaders(200, -1)
40:             }
41:             "GET" -> {
42:                 reads.incrementAndGet()
43:                 val content = objects[key]
44:                 if (content == null) {
45:                     request.error(404, "NoSuchKey")
46:                 } else {
47:                     request.sendResponseHeaders(200, content.size.toLong())
48:                     request.responseBody.write(content)
49:                 }
50:             }
51:             "DELETE" -> {
52:                 objects.remove(key)
53:                 request.sendResponseHeaders(204, -1)
54:             }
55:             else -> request.sendResponseHeaders(405, -1)
56:         }
57:     }
58: 
59:     private fun HttpExchange.error(status: Int, code: String) {
60:         val body = "<Error><Code>$code</Code><Message>$SECRET</Message></Error>".encodeToByteArray()
61:         responseHeaders.set("Content-Type", "application/xml")
62:         sendResponseHeaders(status, body.size.toLong())
63:         responseBody.write(body)
64:     }
65: 
66:     override fun close() = server.stop(0)
67: 
68:     companion object {
69:         const val SECRET = "test-s3-secret-never-in-api-response"
70:     }
71: }
````

## File: server/src/test/kotlin/ru/tinsurance/server/AnalysisTest.kt
````kotlin
  1: package ru.tinsurance.server
  2: 
  3: import ru.tinsurance.server.analysis.AnalysisRequest
  4: import ru.tinsurance.server.analysis.LocalImageAnalyzer
  5: import ru.tinsurance.api.*
  6: import ru.tinsurance.api.mobile.*
  7: import ru.tinsurance.api.operator.*
  8: import ru.tinsurance.server.demo.DemoData
  9: import ru.tinsurance.server.files.LocalFileStorage
 10: import ru.tinsurance.server.jobs.JobWorker
 11: import ru.tinsurance.server.routing.PhotoAnalysis
 12: import ru.tinsurance.server.routing.RoutingConfig
 13: import ru.tinsurance.server.routing.RoutingInput
 14: import ru.tinsurance.server.routing.RoutingRules
 15: import com.sun.net.httpserver.HttpServer
 16: import io.ktor.client.*
 17: import io.ktor.client.call.*
 18: import io.ktor.client.request.*
 19: import io.ktor.client.request.forms.*
 20: import io.ktor.http.*
 21: import kotlinx.coroutines.runBlocking
 22: import kotlinx.serialization.json.Json
 23: import kotlinx.serialization.json.JsonObject
 24: import kotlinx.serialization.json.jsonObject
 25: import kotlinx.serialization.json.jsonPrimitive
 26: import java.awt.image.BufferedImage
 27: import java.io.ByteArrayOutputStream
 28: import java.net.InetSocketAddress
 29: import java.time.OffsetDateTime
 30: import java.util.concurrent.CopyOnWriteArrayList
 31: import javax.imageio.ImageIO
 32: import kotlin.random.Random
 33: import kotlin.test.*
 34: 
 35: /**
 36:  * Шаг 3: фоновый анализ фото и маршрутизация после анализа (CHECK-004).
 37:  * ML-сервис подменён локальным HTTP-сервером, который отвечает в формате раздела 6.2 требований.
 38:  */
 39: class AnalysisTest {
 40: 
 41:     // ---------------------------------------------------------------- сценарии
 42: 
 43:     @Test
 44:     fun confidentModelSendsClaimToStandardQueue() = FakeMl().use { ml ->
 45:         claimFlowTest("analysis.mlUrl" to ml.url) {
 46:             val (claim, files) = readyClaim()
 47:             assertEquals(ClaimStatus.IN_ANALYSIS, submit(claim.id).status)
 48:             assertEquals("1", query("select count(*) from background_jobs where type = 'ROUTE_CLAIM' and status = 'PENDING' and payload ->> 'claimId' = '${claim.id}'"))
 49: 
 50:             runWorker()
 51: 
 52:             // запрос к ML — в формате раздела 6.2, без данных клиента
 53:             val request = ml.requests.first { it["document_id"]!!.jsonPrimitive.content == files[0].id.toString() }
 54:             assertEquals(claim.id.toString(), request["claim_id"]!!.jsonPrimitive.content)
 55:             assertTrue(request["storage_key"]!!.jsonPrimitive.content.startsWith("claims/${claim.id}/"))
 56: 
 57:             assertEquals("QUEUED", status(claim.id))
 58:             assertEquals("STANDARD", query("select direction_code from claims where id = ${claim.id}"))
 59:             assertEquals("1", query("select priority from claims where id = ${claim.id}"))
 60:             assertEquals("DENT", query("select value ->> 'damageType' from claim_decisions where claim_id = ${claim.id} and kind = 'DAMAGE' and is_current"))
 61:             assertEquals("DONE", query("select analysis_status from claim_files where id = ${files[1].id}"))
 62: 
 63:             // оператор видит результат анализа каждого фото
 64:             val operator = http.loginOperator().accessToken
 65:             val card = http.get("/api/operator/claims/${claim.id}") { bearerAuth(operator) }.body<ClaimCard>()
 66:             val analysis = card.files.first { it.file.id == files[0].id }.analysis
 67:             assertNotNull(analysis)
 68:             assertEquals("DENT", analysis.damageType)
 69:             assertEquals("test-1.0", analysis.modelVersion)
 70:         }
 71:     }
 72: 
 73:     @Test
 74:     fun lowConfidenceGoesToManualReviewWithRaisedPriority() = FakeMl().use { ml ->
 75:         ml.respond = { 200 to FakeMl.ok("SCRATCH", 0.41) }
 76:         claimFlowTest("analysis.mlUrl" to ml.url) {
 77:             val (claim, _) = readyClaim()
 78:             submit(claim.id)
 79:             runWorker()
 80: 
 81:             assertEquals("QUEUED", status(claim.id))
 82:             assertEquals("MANUAL_REVIEW", query("select direction_code from claims where id = ${claim.id}"))
 83:             assertEquals("2", query("select priority from claims where id = ${claim.id}"))
 84:             assertEquals("t", query("select requires_manual_review from claims where id = ${claim.id}"))
 85:             val reason = query("select reason from claim_decisions where claim_id = ${claim.id} and kind = 'ROUTING' and is_current")!!
 86:             assertTrue(reason.contains("41%") && reason.contains("65%"), reason)
 87:         }
 88:     }
 89: 
 90:     @Test
 91:     fun unusablePhotoIsRejectedWithHintAndClientIsAskedToRetake() = FakeMl().use { ml ->
 92:         claimFlowTest("analysis.mlUrl" to ml.url) {
 93:             val claim = glassDraft()
 94:             val good = upload(claim.id, noise(seed = 501))
 95:             val blurry = upload(claim.id, noise(seed = 502))
 96:             ml.respond = { req ->
 97:                 if (req["document_id"]!!.jsonPrimitive.content == blurry.id.toString()) 200 to FakeMl.badQuality("BLURRY")
 98:                 else 200 to FakeMl.ok("BROKEN_GLASS", 0.88)
 99:             }
100:             // анализ идёт ещё в черновике: клиент узнаёт о плохом фото до отправки
101:             runWorker()
102:             val draftFile = claim(claim.id).files.first { it.id == blurry.id }
103:             assertEquals(FileStatus.REJECTED, draftFile.status)
104:             assertEquals(RejectionReason.LOW_QUALITY, draftFile.rejectionReason)
105:             assertTrue(draftFile.hint!!.contains("размыт"), draftFile.hint)
106:             assertEquals(FileStatus.ACCEPTED, claim(claim.id).files.first { it.id == good.id }.status)
107: 
108:             // отправка с плохим фото → запрос переснять именно его
109:             val sent = submit(claim.id)
110:             assertEquals(ClaimStatus.NEEDS_INFO, sent.status)
111:             val item = sent.openInfoRequest!!.items.single { it.fileId == blurry.id }
112:             assertEquals(MaterialIssue.LOW_QUALITY, item.issue)
113:             assertTrue(item.hint!!.contains("размыт"))
114: 
115:             // замена фото и повторная отправка → анализ → очередь
116:             upload(claim.id, noise(seed = 503), replaces = blurry.id)
117:             assertEquals(ClaimStatus.IN_ANALYSIS, submit(claim.id).status)
118:             runWorker()
119:             assertEquals("QUEUED", status(claim.id))
120:             assertEquals("STANDARD", query("select direction_code from claims where id = ${claim.id}"))
121:         }
122:     }
123: 
124:     @Test
125:     fun photoRejectedWhileClaimIsInAnalysisReturnsItToClient() = FakeMl().use { ml ->
126:         ml.respond = { 200 to FakeMl.badQuality("LOW_LIGHT") }
127:         claimFlowTest("analysis.mlUrl" to ml.url) {
128:             // фото загружены, отправка раньше, чем закончился анализ
129:             val (claim, _) = readyClaim()
130:             assertEquals(ClaimStatus.IN_ANALYSIS, submit(claim.id).status)
131:             runWorker()
132: 
133:             assertEquals("NEEDS_INFO", status(claim.id))
134:             val request = claim(claim.id).openInfoRequest!!
135:             assertEquals(2, request.items.count { it.issue == MaterialIssue.LOW_QUALITY })
136:             assertTrue(request.items.all { it.hint!!.contains("темно") })
137:         }
138:     }
139: 
140:     @Test
141:     fun unavailableMlIsRetriedThenClaimGoesToOperatorWithoutAnalysis() = FakeMl().use { ml ->
142:         ml.respond = { 503 to """{"error":"OVERLOADED"}""" }
143:         claimFlowTest("analysis.mlUrl" to ml.url) {
144:             val (claim, files) = readyClaim()
145:             submit(claim.id)
146: 
147:             worker.runReady()
148:             // первая неудача: повтор через 30 с (раздел 6.5), обращение ждёт
149:             val delay = query(
150:                 "select extract(epoch from run_after - now())::int from background_jobs where dedup_key = 'ANALYZE_IMAGE:file:${files[0].id}'"
151:             )!!.toInt()
152:             assertTrue(delay in 25..31, "пауза до повтора: $delay с")
153:             assertEquals("IN_ANALYSIS", status(claim.id))
154: 
155:             runWorker(rounds = 4)
156:             // 1 запуск + 3 повтора, дальше — «анализ недоступен»
157:             assertEquals("4", query("select attempts from background_jobs where dedup_key = 'ANALYZE_IMAGE:file:${files[0].id}'"))
158:             assertEquals("FAILED", query("select status from background_jobs where dedup_key = 'ANALYZE_IMAGE:file:${files[0].id}'"))
159:             assertEquals("FAILED", query("select analysis_status from claim_files where id = ${files[0].id}"))
160:             assertEquals(8, ml.requests.size)
161: 
162:             // обращение не застряло: оператор обработает вручную
163:             assertEquals("QUEUED", status(claim.id))
164:             assertEquals("MANUAL_REVIEW", query("select direction_code from claims where id = ${claim.id}"))
165:             val reason = query("select reason from claim_decisions where claim_id = ${claim.id} and kind = 'ROUTING' and is_current")!!
166:             assertTrue(reason.contains("недоступен для 2 фото"), reason)
167:         }
168:     }
169: 
170:     @Test
171:     fun claimDoesNotWaitForSilentMlLongerThanLimit() = FakeMl().use { ml ->
172:         ml.respond = { 503 to "" }
173:         claimFlowTest("analysis.mlUrl" to ml.url, "analysis.maxWaitMinutes" to "0") {
174:             val (claim, files) = readyClaim()
175:             submit(claim.id)
176:             worker.runReady()
177: 
178:             // анализ ещё повторяется, но обращение уже у оператора с пометкой
179:             assertEquals("PENDING", query("select analysis_status from claim_files where id = ${files[0].id}"))
180:             assertEquals("QUEUED", status(claim.id))
181:             assertEquals("MANUAL_REVIEW", query("select direction_code from claims where id = ${claim.id}"))
182: 
183:             // поздний результат «плохое качество» уже не отклоняет файл: обращение у оператора, решает он
184:             ml.respond = { 200 to FakeMl.badQuality("BLURRY") }
185:             runWorker()
186:             assertEquals("DONE", query("select analysis_status from claim_files where id = ${files[0].id}"))
187:             assertEquals("ACCEPTED", query("select status from claim_files where id = ${files[0].id}"))
188:         }
189:     }
190: 
191:     @Test
192:     fun withoutMlServiceLocalCheckRejectsBlurryPhotoAndSendsRestToManualReview() =
193:         claimFlowTest {
194:             val claim = glassDraft()
195:             upload(claim.id, noise(seed = 601))
196:             val blurry = upload(claim.id, smooth())
197:             runWorker()
198: 
199:             val file = claim(claim.id).files.first { it.id == blurry.id }
200:             assertEquals(FileStatus.REJECTED, file.status)
201:             assertTrue(file.hint!!.contains("размыт"), file.hint)
202:             assertEquals(LocalImageAnalyzer.MODEL_VERSION, query("select model_version from image_analyses where file_id = ${blurry.id}"))
203: 
204:             upload(claim.id, noise(seed = 602), replaces = blurry.id)
205:             submit(claim.id)
206:             runWorker()
207:             // локальная проверка не определяет вид повреждения — решение за оператором
208:             assertEquals("QUEUED", status(claim.id))
209:             assertEquals("MANUAL_REVIEW", query("select direction_code from claims where id = ${claim.id}"))
210:         }
211: 
212:     @Test
213:     fun workerRecoversStuckJobsAndReschedulesForgottenClaims() = FakeMl().use { ml ->
214:         claimFlowTest("analysis.mlUrl" to ml.url) {
215:             val (claim, files) = readyClaim()
216:             submit(claim.id)
217:             // воркер «упал» посреди задачи, а задачу маршрутизации потеряли
218:             sql("update background_jobs set status = 'RUNNING', locked_at = now() - interval '1 hour', locked_by = 'dead' where dedup_key = 'ANALYZE_IMAGE:file:${files[0].id}'")
219:             sql("delete from background_jobs where type = 'ROUTE_CLAIM' and payload ->> 'claimId' = '${claim.id}'")
220: 
221:             worker.maintenance()
222:             assertEquals("PENDING", query("select status from background_jobs where dedup_key = 'ANALYZE_IMAGE:file:${files[0].id}'"))
223:             assertEquals("1", query("select count(*) from background_jobs where type = 'ROUTE_CLAIM' and status = 'PENDING' and payload ->> 'claimId' = '${claim.id}'"))
224:             sql("update background_jobs set status = 'DONE' where type = 'ROUTE_CLAIM' and status = 'PENDING' and payload ->> 'claimId' <> '${claim.id}'")
225: 
226:             runWorker()
227:             assertEquals("QUEUED", status(claim.id))
228:         }
229:     }
230: 
231:     @Test
232:     fun exhaustedStaleAnalysisFailsFileWithoutCallingMlAgain() = FakeMl().use { ml ->
233:         claimFlowTest("analysis.mlUrl" to ml.url) {
234:             val (claim, files) = readyClaim()
235:             submit(claim.id)
236:             val key = "ANALYZE_IMAGE:file:${files[0].id}"
237:             sql("update background_jobs set status = 'RUNNING', attempts = max_attempts, locked_at = now() - interval '1 hour', locked_by = 'dead' where dedup_key = '$key'")
238:             worker.maintenance()
239:             runWorker()
240:             assertEquals("FAILED", query("select status from background_jobs where dedup_key = '$key'"))
241:             assertEquals("4", query("select attempts from background_jobs where dedup_key = '$key'"))
242:             assertEquals("FAILED", query("select analysis_status from claim_files where id = ${files[0].id}"))
243:             assertEquals("0", query("select count(*) from image_analyses where file_id = ${files[0].id}"))
244:             assertEquals("QUEUED", status(claim.id))
245:             assertEquals("MANUAL_REVIEW", query("select direction_code from claims where id = ${claim.id}"))
246:         }
247:     }
248: 
249:     // ---------------------------------------------------------------- локальная проверка и правила — без сервера
250: 
251:     @Test
252:     fun localAnalyzerFindsBlurDarknessAndLowResolution() {
253:         val dir = java.nio.file.Files.createTempDirectory("analysis-")
254:         val storage = LocalFileStorage(dir)
255:         val analyzer = LocalImageAnalyzer(storage)
256:         fun issues(bytes: ByteArray): List<String> {
257:             val key = "claims/1/${System.nanoTime()}.jpg"
258:             storage.put(key, bytes)
259:             return runBlocking { analyzer.analyze(AnalysisRequest(1, 1, key, "DAMAGE_PHOTO", "CAR_GLASS")) }.qualityIssues
260:         }
261:         assertEquals(emptyList(), issues(noise(seed = 1)))
262:         assertEquals(listOf("BLURRY"), issues(smooth()))
263:         assertTrue("LOW_LIGHT" in issues(noise(seed = 2, max = 40)))
264:         assertEquals(listOf("LOW_RESOLUTION"), issues(noise(seed = 3, w = 400, h = 300)))
265:         // файла нет в хранилище — ошибка без повторов
266:         assertFailsWith<ru.tinsurance.server.analysis.AnalyzerRejectedException> {
267:             runBlocking { analyzer.analyze(AnalysisRequest(1, 1, "claims/1/missing.jpg", "DAMAGE_PHOTO", null)) }
268:         }
269:     }
270: 
271:     @Test
272:     fun routingRulesExplainEveryManualReview() {
273:         val config = RoutingConfig(confidenceThreshold = 0.65f)
274:         fun photo(conf: Float?, status: AnalysisStatus = AnalysisStatus.DONE, type: String? = "DENT") = PhotoAnalysis(Random.nextLong(), status, type, conf)
275: 
276:         val ok = RoutingRules.decide(RoutingInput(listOf(photo(0.9f), photo(0.7f)), null), config)
277:         assertEquals("STANDARD", ok.direction)
278:         assertEquals(1, ok.priority)
279:         assertEquals(0.7f, ok.confidence)
280: 
281:         val atThreshold = RoutingRules.decide(RoutingInput(listOf(photo(0.65f)), null), config)
282:         assertEquals("STANDARD", atThreshold.direction)
283: 
284:         val duplicate = RoutingRules.decide(RoutingInput(listOf(photo(0.95f)), "TS-0000007"), config)
285:         assertEquals("MANUAL_REVIEW", duplicate.direction)
286:         assertTrue(duplicate.reasons.single().contains("TS-0000007"))
287: 
288:         val mixed = RoutingRules.decide(
289:             RoutingInput(listOf(photo(0.3f), photo(null, type = null), photo(null, status = AnalysisStatus.FAILED, type = null)), null), config,
290:         )
291:         assertEquals("MANUAL_REVIEW", mixed.direction)
292:         assertEquals(2, mixed.priority)
293:         assertEquals(3, mixed.reasons.size, mixed.reasons.toString())
294:     }
295: }
````

## File: server/src/test/kotlin/ru/tinsurance/server/AnswersAlignmentTest.kt
````kotlin
  1: package ru.tinsurance.server
  2: 
  3: import ru.tinsurance.api.*
  4: import ru.tinsurance.api.mobile.*
  5: import ru.tinsurance.api.operator.*
  6: import ru.tinsurance.server.demo.DemoData
  7: import io.ktor.client.*
  8: import io.ktor.client.call.*
  9: import io.ktor.client.request.*
 10: import io.ktor.client.statement.*
 11: import io.ktor.http.*
 12: import kotlinx.serialization.json.*
 13: import java.time.OffsetDateTime
 14: import kotlin.test.*
 15: 
 16: /**
 17:  * Правила из ответов на вопросы документа уточнений (номера — в именах и комментариях).
 18:  * Клиент — Анна, чтобы не мешать тестам, которые проверяют обращения Ивана и Олега.
 19:  */
 20: class AnswersAlignmentTest {
 21: 
 22:     private class Session(val http: HttpClient, val token: String, val userId: Long, val phone: String, val policyId: Long)
 23: 
 24:     private suspend fun HttpClient.anna(): Session {
 25:         val auth = loginClient(DemoData.CLIENT_ANNA, installationId = "answers-test")
 26:         val policy = get("/api/mobile/policies") { bearerAuth(auth.accessToken) }.body<List<PolicyDto>>().first()
 27:         return Session(this, auth.accessToken, auth.user.id, auth.user.phone!!, policy.id)
 28:     }
 29: 
 30:     private suspend fun Session.accidentDraft(details: JsonObject? = null, participants: List<ParticipantInput>? = null) =
 31:         http.post("/api/mobile/claims") {
 32:             bearerAuth(token); contentType(ContentType.Application.Json)
 33:             setBody(
 34:                 CreateClaimRequest(
 35:                     policyId = policyId, eventType = "CAR_ACCIDENT", eventAt = OffsetDateTime.now().minusHours(5).toString(),
 36:                     eventLocation = "Новосибирск, Красный проспект, 1", description = "Столкновение на перекрёстке",
 37:                     details = details, participants = participants,
 38:                 )
 39:             )
 40:         }
 41: 
 42:     private suspend fun Session.submit(id: Long) = http.post("/api/mobile/claims/$id/submit") { bearerAuth(token) }.body<ClaimDetails>()
 43: 
 44:     private suspend fun Session.patch(id: Long, body: UpdateClaimRequest): HttpResponse =
 45:         http.patch("/api/mobile/claims/$id") { bearerAuth(token); contentType(ContentType.Application.Json); setBody(body) }
 46: 
 47:     private fun sql(statement: String) = TestDatabase.connection().use { c -> c.createStatement().use { it.execute(statement) } }
 48: 
 49:     private fun <T> query(sql: String, map: (java.sql.ResultSet) -> T): T = TestDatabase.connection().use { c ->
 50:         c.createStatement().use { st -> st.executeQuery(sql).use { rs -> rs.next(); map(rs) } }
 51:     }
 52: 
 53:     private fun Session.file(claimId: Long, type: String, status: String = "ACCEPTED", reason: String? = null): Long =
 54:         query(
 55:             "insert into claim_files(claim_id, document_type, storage_key, original_name, mime_type, size_bytes, sha256, status, rejection_reason, uploaded_by) " +
 56:                 "values ($claimId, '$type', 'test/${System.nanoTime()}', 'f.jpg', 'image/jpeg', 1000, 'h${System.nanoTime()}', '$status', " +
 57:                 (reason?.let { "'$it'" } ?: "null") + ", $userId) returning id"
 58:         ) { it.getLong(1) }
 59: 
 60:     @Test
 61:     fun q7_formRulesComeFromReferenceTables() = apiTest { http ->
 62:         val s = http.anna()
 63:         val types = http.get("/api/mobile/event-types") { bearerAuth(s.token) }.body<List<EventTypeDto>>()
 64:         val accident = types.single { it.code == "CAR_ACCIDENT" }
 65: 
 66:         assertEquals(
 67:             listOf("eventLocation", "description", "contactPhone", "participants", "circumstances"),
 68:             accident.fields.filter { it.required }.map { it.code },
 69:         )
 70:         assertEquals(listOf("policeCalled", "europrotocol"), accident.fields.filterNot { it.required }.map { it.code })
 71:         // вопрос 13: для ДТП — фотографии и извещение/заявление
 72:         assertEquals(listOf("ACCIDENT_NOTICE" to 1, "DAMAGE_PHOTO" to 3), accident.documents.map { it.documentType to it.minCount })
 73:         // вопрос 14: JPEG, PNG, PDF; HEIC не поддерживается
 74:         assertTrue(accident.documents.none { "image/heic" in it.allowedMimeTypes })
 75:         // вопрос 2: дополнительные поля зависят от типа
 76:         assertTrue(types.single { it.code == "CAR_GLASS" }.fields.none { it.code == "participants" })
 77:     }
 78: 
 79:     @Test
 80:     fun q6_accidentNeedsParticipantsAndCircumstances_contactDefaultsToClientPhone() = apiTest { http ->
 81:         val s = http.anna()
 82:         val claim = s.accidentDraft().body<ClaimDetails>()
 83:         assertEquals(s.phone, claim.contactPhone)
 84: 
 85:         val result = s.submit(claim.id)
 86:         assertEquals(ClaimStatus.NEEDS_INFO, result.status)
 87:         val fields = result.openInfoRequest!!.items.mapNotNull { it.fieldName }
 88:         assertEquals(listOf("participants", "circumstances"), fields)
 89:     }
 90: 
 91:     @Test
 92:     fun q7_detailsAreValidatedAgainstEventType() = apiTest { http ->
 93:         val s = http.anna()
 94:         val unknown = s.accidentDraft(details = buildJsonObject { put("hairColor", "рыжий") })
 95:         assertEquals(HttpStatusCode.BadRequest, unknown.status)
 96:         val wrongType = s.accidentDraft(details = buildJsonObject { put("policeCalled", "да") })
 97:         assertEquals(HttpStatusCode.BadRequest, wrongType.status)
 98:         val ok = s.accidentDraft(details = buildJsonObject { put("policeCalled", true); put("circumstances", "Не уступил дорогу") })
 99:         assertEquals(HttpStatusCode.Created, ok.status)
100:     }
101: 
102:     @Test
103:     fun q10_q42_afterSubmitOnlyRequestedFieldsChange_withOldAndNewInJournal() = apiTest { http ->
104:         val s = http.anna()
105:         val claim = s.accidentDraft(participants = listOf(ParticipantInput("APPLICANT_DRIVER", "Анна Смирнова"))).body<ClaimDetails>()
106:         assertEquals(ClaimStatus.NEEDS_INFO, s.submit(claim.id).status)  // не хватает обстоятельств и документов
107: 
108:         // незапрошенное поле менять нельзя
109:         val notRequested = s.patch(claim.id, UpdateClaimRequest(description = "Другое описание"))
110:         assertEquals(HttpStatusCode.Conflict, notRequested.status)
111: 
112:         // запрошенное — можно, и в журнале есть старое и новое значение
113:         val requested = s.patch(claim.id, UpdateClaimRequest(details = buildJsonObject { put("circumstances", "Второй участник не уступил дорогу") }))
114:         assertEquals(HttpStatusCode.OK, requested.status)
115:         val (oldValue, newValue, comment) = query(
116:             "select old_value::text, new_value::text, comment from audit_log where claim_id = ${claim.id} and action = 'UPDATE' order by id desc limit 1"
117:         ) { Triple(it.getString(1), it.getString(2), it.getString(3)) }
118:         assertEquals("""{"circumstances": null}""", oldValue)
119:         assertTrue(newValue.contains("Второй участник не уступил дорогу"))
120:         assertEquals("Уточнение по запросу", comment)
121:     }
122: 
123:     @Test
124:     fun q12_timelineShowsKeyStagesOnly_andResubmissionIsMaterialsReceived() = apiTest { http ->
125:         val s = http.anna()
126:         val claim = s.accidentDraft(
127:             details = buildJsonObject { put("circumstances", "Не уступил дорогу") },
128:             participants = listOf(ParticipantInput("APPLICANT_DRIVER", "Анна Смирнова")),
129:         ).body<ClaimDetails>()
130:         assertEquals(ClaimStatus.NEEDS_INFO, s.submit(claim.id).status)
131: 
132:         repeat(3) { s.file(claim.id, "DAMAGE_PHOTO") }
133:         s.file(claim.id, "ACCIDENT_NOTICE")
134:         assertEquals(ClaimStatus.IN_ANALYSIS, s.submit(claim.id).status)
135: 
136:         // система ставит в очередь и назначает — клиент этого не видит
137:         sql("update claims set status = 'QUEUED' where id = ${claim.id}")
138:         sql("insert into claim_status_history(claim_id, from_status, to_status, actor_type, visible_to_client) values (${claim.id}, 'IN_ANALYSIS', 'QUEUED', 'SYSTEM', false)")
139: 
140:         val timeline = http.get("/api/mobile/claims/${claim.id}/timeline") { bearerAuth(s.token) }.body<List<TimelineEvent>>()
141:         assertEquals(
142:             listOf("Черновик", "Обращение отправлено", "Нужны дополнительные материалы", "Получены дополнительные материалы", "Проверяем материалы"),
143:             timeline.map { it.title },
144:         )
145:     }
146: 
147:     @Test
148:     fun q12_demoClaimInReviewHidesQueueAndAssignment() = apiTest { http ->
149:         val oleg = http.loginClient(DemoData.CLIENT_OLEG, installationId = "answers-oleg").accessToken
150:         val inReview = http.get("/api/mobile/claims") { bearerAuth(oleg) }.body<List<ClaimListItem>>()
151:             .single { it.status == ClaimStatus.IN_REVIEW }
152:         val statuses = http.get("/api/mobile/claims/${inReview.id}/timeline") { bearerAuth(oleg) }.body<List<TimelineEvent>>().map { it.status }
153:         assertEquals(listOf(ClaimStatus.DRAFT, ClaimStatus.SUBMITTED, ClaimStatus.IN_ANALYSIS, ClaimStatus.IN_REVIEW), statuses)
154:     }
155: 
156:     @Test
157:     fun q15_q16_rejectedFileProducesReplaceRequestWithHint() = apiTest { http ->
158:         val s = http.anna()
159:         val claim = s.accidentDraft(
160:             details = buildJsonObject { put("circumstances", "Не уступил дорогу") },
161:             participants = listOf(ParticipantInput("APPLICANT_DRIVER", "Анна Смирнова")),
162:         ).body<ClaimDetails>()
163:         repeat(2) { s.file(claim.id, "DAMAGE_PHOTO") }
164:         val broken = s.file(claim.id, "DAMAGE_PHOTO", status = "REJECTED", reason = "CORRUPTED")
165:         s.file(claim.id, "ACCIDENT_NOTICE")
166: 
167:         val check = http.get("/api/mobile/claims/${claim.id}/completeness") { bearerAuth(s.token) }.body<CompletenessDto>()
168:         assertEquals(listOf(ProblemFileDto(broken, "DAMAGE_PHOTO", MaterialIssue.INVALID_FORMAT, RejectionReason.CORRUPTED)), check.problemFiles)
169: 
170:         val items = s.submit(claim.id).openInfoRequest!!.items
171:         val replace = items.single { it.fileId == broken }
172:         assertEquals(MaterialIssue.INVALID_FORMAT, replace.issue)
173:         assertTrue(replace.hint!!.contains("JPEG"))
174:         assertTrue(items.none { it.issue == MaterialIssue.MISSING && it.documentType == "DAMAGE_PHOTO" })  // недостающее фото = заменить битое
175:     }
176: 
177:     @Test
178:     fun q27_q34_q38_rulesEnforcedByDatabase() {
179:         apiTest { _ -> }  // миграции и демо-данные
180:         val claim = query("select id from claims where status = 'QUEUED' order by id limit 1") { it.getLong(1) }
181:         val operator = query("select id from users where email = '${DemoData.OPERATOR_1}'") { it.getLong(1) }
182:         val system = query("select id from claim_decisions where claim_id = $claim and kind = 'DAMAGE' and is_current") { it.getLong(1) }
183: 
184:         fun rejected(sql: String, constraint: String) {
185:             val e = assertFailsWith<java.sql.SQLException> { sql(sql) }
186:             assertTrue(e.message!!.contains(constraint), e.message)
187:         }
188:         // 27: три уровня приоритета
189:         rejected("update claims set priority = 4 where id = $claim", "claims_priority_check")
190:         // 32, 38: администратор и закрытие сотрудником — только с причиной
191:         rejected(
192:             "insert into claim_status_history(claim_id, from_status, to_status, actor_type, actor_id) values ($claim, 'QUEUED', 'CANCELLED', 'OPERATOR', $operator)",
193:             "claim_status_history_reason_chk",
194:         )
195:         // 38: исправление без причины — нельзя, подтверждение — можно
196:         rejected(
197:             "insert into claim_decisions(claim_id, kind, source, action, value, supersedes_id, created_by, is_current) " +
198:                 "values ($claim, 'DAMAGE', 'OPERATOR', 'OVERRIDE', '{}', $system, $operator, false)",
199:             "claim_decisions_action_chk",
200:         )
201:         TestDatabase.connection().use { c ->
202:             c.autoCommit = false
203:             c.createStatement().use {
204:                 it.execute(
205:                     "insert into claim_decisions(claim_id, kind, source, action, value, supersedes_id, created_by, is_current) " +
206:                         "values ($claim, 'DAMAGE', 'OPERATOR', 'CONFIRM', '{}', $system, $operator, false)"
207:                 )
208:             }
209:             c.rollback()
210:         }
211:         // 34: превышение срока считается от времени входа в статус
212:         assertTrue(query("select is_overdue from operator_claim_list where id = $claim") { it.getBoolean(1) })
213:     }
214: }
````

## File: server/src/test/kotlin/ru/tinsurance/server/ApiTestSupport.kt
````kotlin
 1: package ru.tinsurance.server
 2: 
 3: import ru.tinsurance.api.*
 4: import ru.tinsurance.api.mobile.*
 5: import ru.tinsurance.api.operator.*
 6: import ru.tinsurance.server.demo.DemoData
 7: import io.ktor.client.*
 8: import io.ktor.client.call.*
 9: import io.ktor.client.plugins.contentnegotiation.*
10: import io.ktor.client.request.*
11: import io.ktor.http.*
12: import io.ktor.serialization.kotlinx.json.*
13: import io.ktor.server.testing.*
14: import kotlinx.serialization.json.Json
15: import kotlin.test.assertEquals
16: 
17: fun apiTest(
18:     config: io.ktor.server.config.MapApplicationConfig = TestDatabase.config(),
19:     extra: io.ktor.server.application.Application.() -> Unit = {},
20:     block: suspend ApplicationTestBuilder.(HttpClient) -> Unit,
21: ) = testApplication {
22:     environment { this.config = config }
23:     application { module(); extra() }
24:     val client = createClient {
25:         install(ContentNegotiation) { json(Json { ignoreUnknownKeys = true }) }
26:     }
27:     block(client)
28: }
29: 
30: suspend fun HttpClient.loginClient(phone: String = DemoData.CLIENT_IVAN, installationId: String = "test-device-1"): AuthResponse {
31:     val response = post("/api/mobile/auth/login") {
32:         contentType(ContentType.Application.Json)
33:         setBody(MobileLoginRequest(phone, DemoData.DEV_DEMO_PASSWORD, DeviceInfo(installationId, DevicePlatform.ANDROID)))
34:     }
35:     assertEquals(HttpStatusCode.OK, response.status)
36:     return response.body()
37: }
38: 
39: suspend fun HttpClient.loginOperator(email: String = DemoData.OPERATOR_2): AuthResponse {
40:     val response = post("/api/operator/auth/login") {
41:         contentType(ContentType.Application.Json)
42:         setBody(OperatorLoginRequest(email, DemoData.DEV_DEMO_PASSWORD))
43:     }
44:     assertEquals(HttpStatusCode.OK, response.status)
45:     return response.body()
46: }
````

## File: server/src/test/kotlin/ru/tinsurance/server/ApplicationTest.kt
````kotlin
 1: package ru.tinsurance.server
 2: 
 3: import io.ktor.client.request.*
 4: import io.ktor.client.statement.*
 5: import io.ktor.http.*
 6: import io.ktor.server.testing.*
 7: import kotlin.test.*
 8: 
 9: class ApplicationTest {
10: 
11:     private fun withApp(block: suspend ApplicationTestBuilder.() -> Unit) = testApplication {
12:         environment { config = TestDatabase.config() }
13:         application { module() }
14:         block()
15:     }
16: 
17:     @Test
18:     fun healthShowsAppliedSchemaVersion() = withApp {
19:         val response = client.get("/health")
20:         assertEquals(HttpStatusCode.OK, response.status)
21:         assertEquals("""{"status":"UP","schemaVersion":"7"}""", response.bodyAsText())
22:     }
23: }
````

## File: server/src/test/kotlin/ru/tinsurance/server/AssignmentTest.kt
````kotlin
  1: package ru.tinsurance.server
  2: 
  3: import io.ktor.client.*
  4: import io.ktor.client.call.*
  5: import io.ktor.client.request.*
  6: import io.ktor.client.statement.*
  7: import io.ktor.http.*
  8: import kotlinx.coroutines.async
  9: import kotlinx.coroutines.coroutineScope
 10: import ru.tinsurance.api.*
 11: import ru.tinsurance.api.operator.*
 12: import ru.tinsurance.server.demo.DemoData
 13: import kotlin.test.*
 14: 
 15: /**
 16:  * Шаг 5: «Взять в работу» без двойного захвата, автоназначение, возврат в очередь, назначение администратором.
 17:  * Каждый тест заводит своих операторов и своё направление, чтобы не трогать демо-данные и очередь других тестов.
 18:  */
 19: class AssignmentTest {
 20: 
 21:     /** Обращение прошло анализ и стоит в очереди STANDARD; автоназначение включено. */
 22:     private fun assignmentTest(block: suspend ClaimFlow.(FakeMl) -> Unit) = FakeMl().use { ml ->
 23:         claimFlowTest("analysis.mlUrl" to ml.url, "assignment.autoAssign" to "true") {
 24:             sql("update users set availability = 'OFFLINE' where email like 'assign-%'")
 25:             try {
 26:                 block(ml)
 27:             } finally {
 28:                 sql("update users set availability = 'OFFLINE' where email like 'assign-%'")
 29:             }
 30:         }
 31:     }
 32: 
 33:     private suspend fun ClaimFlow.queuedClaim(direction: String? = null): Long {
 34:         val (claim, _) = readyClaim()
 35:         submit(claim.id)
 36:         runWorker()
 37:         direction?.let { sql("update claims set direction_code = '$it' where id = ${claim.id}") }
 38:         return claim.id
 39:     }
 40: 
 41:     private fun direction(): String =
 42:         "ASSIGN_${System.nanoTime()}".also { sql("insert into directions (code, name) values ('$it', 'Тест назначения')") }
 43: 
 44:     /** Новый оператор с паролем демо-учёток; по умолчанию не на смене. */
 45:     private suspend fun ClaimFlow.operator(vararg directions: String, max: Int = 5, online: Boolean = false): AuthResponse {
 46:         val email = "assign-${System.nanoTime()}@tstrah.test"
 47:         sql(
 48:             """
 49:             insert into users (role, full_name, email, password_hash, is_active, availability, max_active_claims, created_at)
 50:             select 'OPERATOR', 'Оператор $email', '$email', password_hash, true, '${if (online) "ONLINE" else "OFFLINE"}', $max, now()
 51:               from users where email = '${DemoData.OPERATOR_1}'
 52:             """.trimIndent()
 53:         )
 54:         directions.forEach { sql("insert into operator_directions (operator_id, direction_code) select id, '$it' from users where email = '$email'") }
 55:         return http.loginOperator(email)
 56:     }
 57: 
 58:     private suspend fun HttpClient.action(token: String, path: String, claimId: Long, body: Any? = null): HttpResponse =
 59:         post(path.path("id" to claimId)) {
 60:             bearerAuth(token)
 61:             body?.let { contentType(ContentType.Application.Json); setBody(it) }
 62:         }
 63: 
 64:     private fun assignee(claimId: Long) = query("select assigned_operator_id from claims where id = $claimId")?.toLong()
 65: 
 66:     @Test
 67:     fun twoOperatorsTakeTheSameClaim_onlyOneGetsIt() = assignmentTest {
 68:         val dir = direction()
 69:         val a = operator(dir)
 70:         val b = operator(dir)
 71:         val claimId = queuedClaim(dir)
 72: 
 73:         val responses = coroutineScope {
 74:             listOf(a, b).map { op -> async { http.action(op.accessToken, OperatorApi.CLAIM_TAKE, claimId) } }.map { it.await() }
 75:         }
 76:         assertEquals(listOf(HttpStatusCode.OK, HttpStatusCode.Conflict), responses.map { it.status }.sortedBy { it.value })
 77:         val winner = responses.single { it.status == HttpStatusCode.OK }.body<ClaimCard>()
 78:         assertEquals(ClaimStatus.ASSIGNED, winner.status)
 79:         assertTrue(winner.assignedOperator!!.id in listOf(a.user.id, b.user.id))
 80:         assertEquals("1", query("select count(*) from claim_status_history where claim_id = $claimId and to_status = 'ASSIGNED'"))
 81:     }
 82: 
 83:     @Test
 84:     fun takeChecksDirectionAndLimit() = assignmentTest {
 85:         val mine = direction()
 86:         val foreign = direction()
 87:         val op = operator(mine, max = 1)
 88:         val first = queuedClaim(mine)
 89:         val second = queuedClaim(mine)
 90:         val other = queuedClaim(foreign)
 91: 
 92:         assertEquals(HttpStatusCode.Forbidden, http.action(op.accessToken, OperatorApi.CLAIM_TAKE, other).status)
 93:         assertEquals(HttpStatusCode.OK, http.action(op.accessToken, OperatorApi.CLAIM_TAKE, first).status)
 94:         val overLimit = http.action(op.accessToken, OperatorApi.CLAIM_TAKE, second)
 95:         assertEquals(HttpStatusCode.Conflict, overLimit.status)
 96:         assertTrue(overLimit.bodyAsText().contains("лимит"))
 97:     }
 98: 
 99:     @Test
100:     fun startReview_release_andOnlineOperatorPicksItUp() = assignmentTest {
101:         val dir = direction()
102:         val a = operator(dir)
103:         val b = operator(dir)
104:         val claimId = queuedClaim(dir)
105:         assertEquals(HttpStatusCode.OK, http.action(a.accessToken, OperatorApi.CLAIM_TAKE, claimId).status)
106: 
107:         assertEquals(HttpStatusCode.Forbidden, http.action(b.accessToken, OperatorApi.CLAIM_START_REVIEW, claimId).status)
108:         val review = http.action(a.accessToken, OperatorApi.CLAIM_START_REVIEW, claimId)
109:         assertEquals(ClaimStatus.IN_REVIEW, review.body<ClaimCard>().status)
110: 
111:         assertEquals(HttpStatusCode.BadRequest, http.action(a.accessToken, OperatorApi.CLAIM_RELEASE, claimId, ReleaseClaimRequest(" ")).status)
112:         assertEquals(HttpStatusCode.Forbidden, http.action(b.accessToken, OperatorApi.CLAIM_RELEASE, claimId, ReleaseClaimRequest("Не моё")).status)
113:         val released = http.action(a.accessToken, OperatorApi.CLAIM_RELEASE, claimId, ReleaseClaimRequest("Ухожу в отпуск")).body<ClaimCard>()
114:         // b не на смене — обращение остаётся в очереди
115:         assertEquals(ClaimStatus.QUEUED, released.status)
116:         assertNull(released.assignedOperator)
117:         assertEquals("Ухожу в отпуск", query("select comment from audit_log where claim_id = $claimId and action = 'RELEASE'"))
118: 
119:         val me = http.put(OperatorApi.ME_AVAILABILITY) {
120:             bearerAuth(b.accessToken); contentType(ContentType.Application.Json)
121:             setBody(AvailabilityRequest(OperatorAvailability.ONLINE))
122:         }.body<UserDto>()
123:         assertEquals(OperatorAvailability.ONLINE, me.availability)
124:         assertEquals(b.user.id, assignee(claimId))
125:         assertEquals("ASSIGNED", status(claimId))
126:     }
127: 
128:     @Test
129:     fun afterAnalysisClaimGoesToLeastLoadedOnlineOperator() = assignmentTest {
130:         val a = operator("STANDARD", online = true)
131:         val b = operator("STANDARD", online = true)
132: 
133:         val first = queuedClaim()
134:         assertEquals("ASSIGNED", status(first))
135:         assertEquals(a.user.id, assignee(first))   // при равной нагрузке — первый по порядку
136:         val second = queuedClaim()
137:         assertEquals(b.user.id, assignee(second))
138:     }
139: 
140:     @Test
141:     fun claimReturnedAfterExtraMaterialsGoesBackToPreviousOperator() = assignmentTest {
142:         val idle = operator("STANDARD")             // создан раньше: при равной нагрузке выбрали бы его
143:         val previous = operator("STANDARD", online = true)
144:         val claimId = queuedClaim()
145:         assertEquals(previous.user.id, assignee(claimId))
146: 
147:         sql("update users set availability = 'ONLINE' where id = ${idle.user.id}")
148:         // до шага 6 запрос материалов оператором имитируется в БД
149:         sql("update claims set status = 'IN_REVIEW' where id = $claimId")
150:         sql("update claims set status = 'NEEDS_INFO', assigned_operator_id = null where id = $claimId")
151:         submit(claimId)
152:         runWorker()
153:         assertEquals("ASSIGNED", status(claimId))
154:         assertEquals(previous.user.id, assignee(claimId))
155:     }
156: 
157:     @Test
158:     fun returnedClaimInAnotherDirectionGoesToOperatorOfThatDirection() = assignmentTest { ml ->
159:         val previous = operator("STANDARD", online = true)
160:         val claimId = queuedClaim()
161:         assertEquals(previous.user.id, assignee(claimId))
162:         val expert = operator("MANUAL_REVIEW", online = true)
163: 
164:         sql("update claims set status = 'IN_REVIEW' where id = $claimId")
165:         sql("update claims set status = 'NEEDS_INFO', assigned_operator_id = null where id = $claimId")
166:         // новое фото модель не узнаёт уверенно — после повторной отправки обращение уходит на ручную проверку
167:         ml.respond = { 200 to FakeMl.ok("DENT", 0.3) }
168:         upload(claimId, noise(seed = 99))
169:         submit(claimId)
170:         runWorker()
171:         assertEquals("MANUAL_REVIEW", query("select direction_code from claims where id = $claimId"))
172:         assertEquals(expert.user.id, assignee(claimId))
173:     }
174: 
175:     @Test
176:     fun adminAssignsAndReassigns() = assignmentTest {
177:         val dir = direction()
178:         val a = operator(dir)
179:         val b = operator(dir)
180:         val admin = http.loginOperator(DemoData.ADMIN)
181:         val claimId = queuedClaim(dir)
182: 
183:         assertEquals(HttpStatusCode.Forbidden, http.action(a.accessToken, OperatorApi.CLAIM_ASSIGN, claimId, AssignClaimRequest(a.user.id, "Сам себе")).status)
184:         assertEquals(HttpStatusCode.BadRequest, http.action(admin.accessToken, OperatorApi.CLAIM_ASSIGN, claimId, AssignClaimRequest(a.user.id, "")).status)
185: 
186:         val assigned = http.action(admin.accessToken, OperatorApi.CLAIM_ASSIGN, claimId, AssignClaimRequest(a.user.id, "Опытный оператор"))
187:         assertEquals(HttpStatusCode.OK, assigned.status, assigned.bodyAsText())
188:         assertEquals(a.user.id, assigned.body<ClaimCard>().assignedOperator!!.id)
189: 
190:         val reassigned = http.action(admin.accessToken, OperatorApi.CLAIM_ASSIGN, claimId, AssignClaimRequest(b.user.id, "Оператор заболел")).body<ClaimCard>()
191:         assertEquals(ClaimStatus.ASSIGNED, reassigned.status)
192:         assertEquals(b.user.id, reassigned.assignedOperator!!.id)
193:         assertEquals("Оператор заболел", query("select comment from audit_log where claim_id = $claimId and action = 'REASSIGN'"))
194: 
195:         val operators = http.get(OperatorApi.OPERATORS) { bearerAuth(admin.accessToken) }.body<List<OperatorDto>>()
196:         assertEquals(1, operators.single { it.id == b.user.id }.activeClaims)
197:         assertEquals(listOf(dir), operators.single { it.id == a.user.id }.directions)
198:         assertEquals(HttpStatusCode.Forbidden, http.get(OperatorApi.OPERATORS) { bearerAuth(a.accessToken) }.status)
199:         val adminShift = http.put(OperatorApi.ME_AVAILABILITY) {
200:             bearerAuth(admin.accessToken); contentType(ContentType.Application.Json)
201:             setBody(AvailabilityRequest(OperatorAvailability.ONLINE))
202:         }
203:         assertEquals(HttpStatusCode.Forbidden, adminShift.status)
204:     }
205: }
````

## File: server/src/test/kotlin/ru/tinsurance/server/AuthTest.kt
````kotlin
  1: package ru.tinsurance.server
  2: 
  3: import ru.tinsurance.api.*
  4: import ru.tinsurance.api.mobile.*
  5: import ru.tinsurance.api.operator.*
  6: import ru.tinsurance.server.demo.DemoData
  7: import io.ktor.client.call.*
  8: import io.ktor.client.request.*
  9: import io.ktor.http.*
 10: import kotlin.test.*
 11: 
 12: class AuthTest {
 13: 
 14:     @Test
 15:     fun clientLogsInByPhoneInAnyFormat() = apiTest { client ->
 16:         val auth = client.loginClient(phone = "8 (900) 000-00-01")
 17:         assertEquals(Role.CLIENT, auth.user.role)
 18:         assertEquals(DemoData.CLIENT_IVAN, auth.user.phone)
 19: 
 20:         val me = client.get("/api/mobile/me") { bearerAuth(auth.accessToken) }
 21:         assertEquals(HttpStatusCode.OK, me.status)
 22:         assertEquals(auth.user.id, me.body<UserDto>().id)
 23:     }
 24: 
 25:     @Test
 26:     fun wrongPasswordRejected() = apiTest { client ->
 27:         val response = client.post("/api/mobile/auth/login") {
 28:             contentType(ContentType.Application.Json)
 29:             setBody(MobileLoginRequest(DemoData.CLIENT_IVAN, "wrong", DeviceInfo("d1", DevicePlatform.IOS)))
 30:         }
 31:         assertEquals(HttpStatusCode.Unauthorized, response.status)
 32:     }
 33: 
 34:     @Test
 35:     fun operatorCannotLoginToMobileAndClientCannotLoginToWeb() = apiTest { client ->
 36:         val clientOnWeb = client.post("/api/operator/auth/login") {
 37:             contentType(ContentType.Application.Json)
 38:             setBody(OperatorLoginRequest(DemoData.CLIENT_IVAN, DemoData.DEV_DEMO_PASSWORD))
 39:         }
 40:         assertEquals(HttpStatusCode.Unauthorized, clientOnWeb.status)
 41:     }
 42: 
 43:     @Test
 44:     fun tokensAreNotInterchangeableBetweenChannels() = apiTest { client ->
 45:         val clientToken = client.loginClient().accessToken
 46:         val operatorToken = client.loginOperator().accessToken
 47: 
 48:         assertEquals(HttpStatusCode.Unauthorized, client.get("/api/operator/queue") { bearerAuth(clientToken) }.status)
 49:         assertEquals(HttpStatusCode.Unauthorized, client.get("/api/mobile/claims") { bearerAuth(operatorToken) }.status)
 50:         assertEquals(HttpStatusCode.Unauthorized, client.get("/api/mobile/claims").status)
 51:     }
 52: 
 53:     @Test
 54:     fun refreshRotatesTokenAndOldOneStopsWorking() = apiTest { client ->
 55:         val first = client.loginClient()
 56: 
 57:         val refreshed = client.post("/api/mobile/auth/refresh") {
 58:             contentType(ContentType.Application.Json)
 59:             setBody(RefreshRequest(first.refreshToken))
 60:         }
 61:         assertEquals(HttpStatusCode.OK, refreshed.status)
 62:         val second = refreshed.body<AuthResponse>()
 63:         assertNotEquals(first.refreshToken, second.refreshToken)
 64: 
 65:         val reused = client.post("/api/mobile/auth/refresh") {
 66:             contentType(ContentType.Application.Json)
 67:             setBody(RefreshRequest(first.refreshToken))
 68:         }
 69:         assertEquals(HttpStatusCode.Unauthorized, reused.status)
 70:     }
 71: 
 72:     @Test
 73:     fun logoutRevokesRefreshToken() = apiTest { client ->
 74:         val auth = client.loginOperator()
 75:         assertEquals(HttpStatusCode.NoContent, client.post("/api/operator/auth/logout") { bearerAuth(auth.accessToken) }.status)
 76: 
 77:         val refresh = client.post("/api/operator/auth/refresh") {
 78:             contentType(ContentType.Application.Json)
 79:             setBody(RefreshRequest(auth.refreshToken))
 80:         }
 81:         assertEquals(HttpStatusCode.Unauthorized, refresh.status)
 82:     }
 83: 
 84:     @Test
 85:     fun accessTokenStopsWorkingRightAfterLogoutAndRotation() = apiTest { client ->
 86:         // веб: после выхода access-токен не живёт оставшиеся 15 минут
 87:         val web = client.loginOperator()
 88:         assertEquals(HttpStatusCode.OK, client.get("/api/operator/me") { bearerAuth(web.accessToken) }.status)
 89:         client.post("/api/operator/auth/logout") { bearerAuth(web.accessToken) }
 90:         assertEquals(HttpStatusCode.Unauthorized, client.get("/api/operator/me") { bearerAuth(web.accessToken) }.status)
 91: 
 92:         // телефон: после обновления пары старый access-токен больше не принимается, новый — да
 93:         val mobile = client.loginClient(DemoData.CLIENT_IVAN)
 94:         val rotated = client.post("/api/mobile/auth/refresh") {
 95:             contentType(ContentType.Application.Json)
 96:             setBody(RefreshRequest(mobile.refreshToken))
 97:         }.body<AuthResponse>()
 98:         assertEquals(HttpStatusCode.Unauthorized, client.get("/api/mobile/me") { bearerAuth(mobile.accessToken) }.status)
 99:         assertEquals(HttpStatusCode.OK, client.get("/api/mobile/me") { bearerAuth(rotated.accessToken) }.status)
100: 
101:         // заблокированный пользователь теряет доступ сразу
102:         TestDatabase.connection().use { it.createStatement().execute("update users set is_active = false where phone = '${DemoData.CLIENT_IVAN}'") }
103:         try {
104:             assertEquals(HttpStatusCode.Unauthorized, client.get("/api/mobile/me") { bearerAuth(rotated.accessToken) }.status)
105:         } finally {
106:             TestDatabase.connection().use { it.createStatement().execute("update users set is_active = true where phone = '${DemoData.CLIENT_IVAN}'") }
107:         }
108:     }
109: }
````

## File: server/src/test/kotlin/ru/tinsurance/server/ClaimFlowSupport.kt
````kotlin
  1: package ru.tinsurance.server
  2: 
  3: import com.sun.net.httpserver.HttpServer
  4: import io.ktor.client.*
  5: import io.ktor.client.call.*
  6: import io.ktor.client.request.*
  7: import io.ktor.client.request.forms.*
  8: import io.ktor.http.*
  9: import kotlinx.serialization.json.Json
 10: import kotlinx.serialization.json.JsonObject
 11: import kotlinx.serialization.json.jsonObject
 12: import ru.tinsurance.api.ClaimFileDto
 13: import ru.tinsurance.api.PolicyDto
 14: import ru.tinsurance.api.mobile.ClaimDetails
 15: import ru.tinsurance.api.mobile.CreateClaimRequest
 16: import ru.tinsurance.server.demo.DemoData
 17: import ru.tinsurance.server.jobs.JobWorker
 18: import java.awt.image.BufferedImage
 19: import java.io.ByteArrayOutputStream
 20: import java.net.InetSocketAddress
 21: import java.time.OffsetDateTime
 22: import java.util.concurrent.CopyOnWriteArrayList
 23: import javax.imageio.ImageIO
 24: import kotlin.random.Random
 25: 
 26: // Сценарий «обращение прошло анализ фото и маршрутизацию»: поддельный ML-сервис, клиент Олег, фоновый воркер.
 27: 
 28: // ---------------------------------------------------------------- поддельный ML-сервис
 29: 
 30: internal class FakeMl : AutoCloseable {
 31:     /** ответ на запрос: HTTP-код и тело; по умолчанию — фото годно, вмятина с уверенностью 90% */
 32:     @Volatile var respond: (JsonObject) -> Pair<Int, String> = { 200 to ok("DENT", 0.9) }
 33:     val requests = CopyOnWriteArrayList<JsonObject>()
 34:     private val server = HttpServer.create(InetSocketAddress("127.0.0.1", 0), 0).apply {
 35:         createContext("/analyze") { exchange ->
 36:             val request = Json.parseToJsonElement(exchange.requestBody.readBytes().decodeToString()).jsonObject
 37:             requests += request
 38:             val (code, body) = respond(request)
 39:             val bytes = body.toByteArray()
 40:             exchange.sendResponseHeaders(code, bytes.size.toLong())
 41:             exchange.responseBody.use { it.write(bytes) }
 42:         }
 43:         start()
 44:     }
 45:     val url get() = "http://127.0.0.1:${server.address.port}"
 46:     override fun close() = server.stop(0)
 47: 
 48:     companion object {
 49:         fun ok(type: String, confidence: Double) =
 50:             """{"document_id":"1","quality":{"score":0.9,"acceptable":true,"issues":[]},""" +
 51:                 """"damage":{"type":"$type","confidence":$confidence,"top_classes":[{"label":"$type","confidence":$confidence}]},""" +
 52:                 """"model_version":"test-1.0","processing_ms":5}"""
 53:         fun badQuality(vararg issues: String) =
 54:             """{"document_id":"1","quality":{"score":0.2,"acceptable":false,"issues":[${issues.joinToString { "\"$it\"" }}]},""" +
 55:                 """"damage":null,"model_version":"test-1.0"}"""
 56:     }
 57: }
 58: 
 59: // ---------------------------------------------------------------- окружение теста
 60: 
 61: internal class ClaimFlow(val http: HttpClient, val worker: JobWorker, val token: String, val userId: Long, val policyId: Long)
 62: 
 63: /** Тест с воркером; задачи, оставшиеся от других тестов, снимаются, чтобы не мешать. */
 64: internal fun claimFlowTest(vararg config: Pair<String, String>, block: suspend ClaimFlow.() -> Unit) {
 65:     lateinit var worker: JobWorker
 66:     apiTest(TestDatabase.config(*config), extra = { worker = attributes[JobWorkerKey] }) { http ->
 67:         // приложение (и миграции) стартует при первом запросе, поэтому очистка — после входа
 68:         val auth = http.loginClient(DemoData.CLIENT_OLEG, installationId = "analysis-test")
 69:         sql("update background_jobs set status = 'DONE' where status in ('PENDING', 'RUNNING')")
 70:         val policy = http.get("/api/mobile/policies") { bearerAuth(auth.accessToken) }.body<List<PolicyDto>>().first()
 71:         ClaimFlow(http, worker, auth.accessToken, auth.user.id, policy.id).block()
 72:     }
 73: }
 74: 
 75: internal suspend fun ClaimFlow.glassDraft(): ClaimDetails = http.post("/api/mobile/claims") {
 76:     bearerAuth(token); contentType(ContentType.Application.Json)
 77:     setBody(
 78:         CreateClaimRequest(
 79:             policyId = policyId, eventType = "CAR_GLASS", eventAt = OffsetDateTime.now().minusDays(1).toString(),
 80:             eventLocation = "Новосибирск, ул. Гоголя, 1", description = "Скол на лобовом стекле",
 81:         )
 82:     )
 83: }.body()
 84: 
 85: internal suspend fun ClaimFlow.upload(claimId: Long, bytes: ByteArray, replaces: Long? = null): ClaimFileDto =
 86:     http.submitFormWithBinaryData(
 87:         url = "/api/mobile/claims/$claimId/files",
 88:         formData = formData {
 89:             append("documentType", "DAMAGE_PHOTO")
 90:             replaces?.let { append("replacesFileId", it.toString()) }
 91:             append("file", bytes, Headers.build {
 92:                 append(HttpHeaders.ContentDisposition, "filename=\"photo.jpg\"")
 93:                 append(HttpHeaders.ContentType, "image/jpeg")
 94:             })
 95:         },
 96:     ) { bearerAuth(token) }.body()
 97: 
 98: internal suspend fun ClaimFlow.submit(claimId: Long): ClaimDetails =
 99:     http.post("/api/mobile/claims/$claimId/submit") { bearerAuth(token) }.body()
100: 
101: internal suspend fun ClaimFlow.claim(claimId: Long): ClaimDetails =
102:     http.get("/api/mobile/claims/$claimId") { bearerAuth(token) }.body()
103: 
104: /** Готовое к отправке обращение о повреждении стекла: два фото повреждений. */
105: internal suspend fun ClaimFlow.readyClaim(): Pair<ClaimDetails, List<ClaimFileDto>> {
106:     val claim = glassDraft()
107:     val files = List(2) { upload(claim.id, noise(seed = Random.nextInt())) }
108:     return claim to files
109: }
110: 
111: /**
112:  * Прогнать воркер, «перемотав» паузы: задачи, отложенные на потом, запускаются сразу.
113:  * Два прохода по умолчанию: маршрутизация могла проверить обращение раньше, чем закончился анализ.
114:  */
115: internal suspend fun ClaimFlow.runWorker(rounds: Int = 2) = repeat(rounds) {
116:     sql("update background_jobs set run_after = now() where status = 'PENDING'")
117:     worker.runReady()
118: }
119: 
120: // ---------------------------------------------------------------- тестовые изображения
121: 
122: /** Резкий кадр нормальной яркости: шум 800×600 (у шума перцептивного хэша нет — дублей не будет). */
123: internal fun noise(seed: Int, w: Int = 800, h: Int = 600, max: Int = 255): ByteArray {
124:     val img = BufferedImage(w, h, BufferedImage.TYPE_INT_RGB)
125:     val rnd = Random(seed)
126:     for (x in 0 until w) for (y in 0 until h) {
127:         val v = rnd.nextInt(max + 1)
128:         img.setRGB(x, y, (v shl 16) or (v shl 8) or v)
129:     }
130:     return ByteArrayOutputStream().also { ImageIO.write(img, "jpg", it) }.toByteArray()
131: }
132: 
133: /** Размытый кадр: плавный градиент без резких перепадов. */
134: internal fun smooth(w: Int = 800, h: Int = 600): ByteArray {
135:     val img = BufferedImage(w, h, BufferedImage.TYPE_INT_RGB)
136:     for (x in 0 until w) for (y in 0 until h) {
137:         val v = 60 + (x * 140 / w)
138:         img.setRGB(x, y, (v shl 16) or (v shl 8) or v)
139:     }
140:     return ByteArrayOutputStream().also { ImageIO.write(img, "jpg", it) }.toByteArray()
141: }
142: 
143: internal fun sql(statement: String) = TestDatabase.connection().use { it.createStatement().execute(statement) }
144: 
145: internal fun query(sql: String): String? = TestDatabase.connection().use { c ->
146:     c.createStatement().use { st -> st.executeQuery(sql).use { rs -> if (rs.next()) rs.getString(1) else null } }
147: }
148: 
149: internal fun status(claimId: Long) = query("select status from claims where id = $claimId")
````

## File: server/src/test/kotlin/ru/tinsurance/server/ClaimTransitionsTest.kt
````kotlin
 1: package ru.tinsurance.server
 2: 
 3: import ru.tinsurance.api.ClaimStatus
 4: import ru.tinsurance.server.claims.ClaimTransitions
 5: import io.ktor.server.testing.*
 6: import kotlin.test.*
 7: 
 8: class ClaimTransitionsTest {
 9: 
10:     @BeforeTest
11:     fun migrate() = testApplication {
12:         environment { config = TestDatabase.config() }
13:         application { module() }
14:         startApplication()
15:     }
16: 
17:     private fun <T> rows(sql: String, map: (java.sql.ResultSet) -> T): List<T> = TestDatabase.connection().use { c ->
18:         c.createStatement().use { st ->
19:             st.executeQuery(sql).use { rs -> buildList { while (rs.next()) add(map(rs)) } }
20:         }
21:     }
22: 
23:     @Test
24:     fun kotlinGraphMatchesDatabase() {
25:         val db = rows("select from_status, to_status, allowed_actors from status_transitions") { rs ->
26:             (rs.getString(1) to rs.getString(2)) to (rs.getArray(3).array as Array<*>).map { it.toString() }.toSet()
27:         }.toMap()
28:         val kotlin = ClaimTransitions.allowed.entries.associate { (k, v) ->
29:             (k.first.name to k.second.name) to v.map { it.name }.toSet()
30:         }
31:         assertEquals(db, kotlin, "Граф в ClaimTransitions.kt разошёлся с таблицей status_transitions")
32:     }
33: 
34:     @Test
35:     fun statusesMatchAndNoPayoutDecision() {
36:         val db = rows("select code from claim_statuses") { it.getString(1) }.toSet()
37:         assertEquals(ClaimStatus.entries.map { it.name }.toSet(), db)
38:         // система не принимает решение о выплате
39:         assertTrue(db.none { it.contains("PAY") || it.contains("APPROV") || it.contains("REJECT") }, db.toString())
40:     }
41: }
````

## File: server/src/test/kotlin/ru/tinsurance/server/DashboardTest.kt
````kotlin
  1: package ru.tinsurance.server
  2: 
  3: import io.ktor.client.call.*
  4: import io.ktor.client.request.*
  5: import io.ktor.http.*
  6: import ru.tinsurance.api.*
  7: import ru.tinsurance.api.operator.*
  8: import ru.tinsurance.server.claims.*
  9: import ru.tinsurance.server.common.tx
 10: import ru.tinsurance.server.dashboard.*
 11: import ru.tinsurance.server.demo.DemoData
 12: import java.time.OffsetDateTime
 13: import kotlin.test.*
 14: 
 15: class DashboardTest {
 16:     private class Rollback : RuntimeException()
 17: 
 18:     @Test
 19:     fun onlyAdminCanReadDashboardAndConfiguredThresholdsAreReturned() = apiTest(
 20:         TestDatabase.config("dashboard.queuedThreshold" to "2", "dashboard.overdueThreshold" to "1"),
 21:     ) { http ->
 22:         val admin = http.loginOperator(DemoData.ADMIN)
 23:         val response = http.get(OperatorApi.DASHBOARD) { bearerAuth(admin.accessToken) }
 24:         assertEquals(HttpStatusCode.OK, response.status)
 25:         val dashboard = response.body<DashboardDto>()
 26:         assertEquals(2, dashboard.queuedThreshold)
 27:         assertEquals(1, dashboard.overdueThreshold)
 28:         assertTrue(dashboard.queues.isNotEmpty())
 29:         assertTrue(dashboard.operators.isNotEmpty())
 30:         assertEquals(dashboard.queues.any { it.overloadWarning }, dashboard.overloadWarning)
 31:         val operator = http.loginOperator()
 32:         assertEquals(HttpStatusCode.Forbidden, http.get(OperatorApi.DASHBOARD) { bearerAuth(operator.accessToken) }.status)
 33:         val client = http.loginClient()
 34:         assertEquals(HttpStatusCode.Unauthorized, http.get(OperatorApi.DASHBOARD) { bearerAuth(client.accessToken) }.status)
 35:         assertEquals(HttpStatusCode.Unauthorized, http.get(OperatorApi.DASHBOARD).status)
 36:     }
 37: 
 38:     @Test
 39:     fun metricsUseFirstAssignmentExcludeCancelledAndCountNeedsInfoOnce() = claimFlowTest {
 40:         val completed = glassDraft().id
 41:         val cancelled = glassDraft().id
 42:         val operatorId = query("select min(id) from users where role='OPERATOR'")!!.toLong()
 43:         val at = OffsetDateTime.now().minusDays(1)
 44:         assertFailsWith<Rollback> {
 45:             TestDatabase.database.tx {
 46:                 exec("update claims set submitted_at=null")
 47:                 val empty = DashboardQueries.metrics(this)
 48:                 assertEquals(0L, empty.submittedClaims)
 49:                 assertNull(empty.averageFirstAssignmentSeconds)
 50:                 assertNull(empty.averageCompletionSeconds)
 51:                 assertNull(empty.needsInfoShare)
 52:                 val client = Actor.client(userId)
 53:                 val operator = Actor(ActorType.OPERATOR, operatorId)
 54:                 exec("update claims set assigned_operator_id=$operatorId, direction_code='STANDARD', priority=1 where id=$completed")
 55:                 fun move(id: Long, from: ClaimStatus, to: ClaimStatus, seconds: Long, actor: Actor = Actor.SYSTEM) =
 56:                     ClaimStatusService.transition(id, from, to, actor, reason = "test", at = at.plusSeconds(seconds))
 57:                 move(completed, ClaimStatus.DRAFT, ClaimStatus.SUBMITTED, 0, client)
 58:                 move(completed, ClaimStatus.SUBMITTED, ClaimStatus.IN_ANALYSIS, 1)
 59:                 move(completed, ClaimStatus.IN_ANALYSIS, ClaimStatus.QUEUED, 2)
 60:                 move(completed, ClaimStatus.QUEUED, ClaimStatus.ASSIGNED, 60)
 61:                 move(completed, ClaimStatus.ASSIGNED, ClaimStatus.QUEUED, 90, operator)
 62:                 move(completed, ClaimStatus.QUEUED, ClaimStatus.ASSIGNED, 120)
 63:                 move(completed, ClaimStatus.ASSIGNED, ClaimStatus.IN_REVIEW, 180, operator)
 64:                 move(completed, ClaimStatus.IN_REVIEW, ClaimStatus.COMPLETED, 300, operator)
 65:                 move(cancelled, ClaimStatus.DRAFT, ClaimStatus.SUBMITTED, 0, client)
 66:                 move(cancelled, ClaimStatus.SUBMITTED, ClaimStatus.NEEDS_INFO, 30)
 67:                 move(cancelled, ClaimStatus.NEEDS_INFO, ClaimStatus.SUBMITTED, 60, client)
 68:                 move(cancelled, ClaimStatus.SUBMITTED, ClaimStatus.NEEDS_INFO, 90)
 69:                 move(cancelled, ClaimStatus.NEEDS_INFO, ClaimStatus.CANCELLED, 600, client)
 70:                 val metrics = DashboardQueries.metrics(this)
 71:                 assertEquals(2L, metrics.submittedClaims)
 72:                 assertEquals(1L, metrics.assignedSamples)
 73:                 assertEquals(60.0, metrics.averageFirstAssignmentSeconds)
 74:                 assertEquals(1L, metrics.completedSamples)
 75:                 assertEquals(300.0, metrics.averageCompletionSeconds)
 76:                 assertEquals(1L, metrics.needsInfoClaims)
 77:                 assertEquals(0.5, metrics.needsInfoShare)
 78:                 throw Rollback()
 79:             }
 80:         }
 81:         assertEquals("DRAFT", status(completed))
 82:     }
 83: 
 84:     @Test
 85:     fun queueViewCountsOnlyQueuedAndUsesStatusSla() = claimFlowTest {
 86:         val id = glassDraft().id
 87:         assertFailsWith<Rollback> {
 88:             TestDatabase.database.tx {
 89:                 exec("insert into directions(code,name) values ('DASH_TEST','Dashboard test')")
 90:                 val old = OffsetDateTime.now().minusDays(10)
 91:                 ClaimStatusService.transition(id, ClaimStatus.DRAFT, ClaimStatus.SUBMITTED, Actor.client(userId), at = old)
 92:                 ClaimStatusService.transition(id, ClaimStatus.SUBMITTED, ClaimStatus.IN_ANALYSIS, Actor.SYSTEM, at = old)
 93:                 exec("update claims set direction_code='DASH_TEST', priority=3 where id=$id")
 94:                 ClaimStatusService.transition(id, ClaimStatus.IN_ANALYSIS, ClaimStatus.QUEUED, Actor.SYSTEM, at = old)
 95:                 val queued = DashboardQueries.queues().single { it.directionCode == "DASH_TEST" }
 96:                 assertEquals(1L, queued.queued)
 97:                 assertEquals(1L, queued.queuedUrgent)
 98:                 assertEquals(1L, queued.overdue)
 99:                 assertNotNull(queued.oldestQueuedAt)
100:                 exec("update claims set assigned_operator_id=(select min(id) from users where role='OPERATOR') where id=$id")
101:                 ClaimStatusService.transition(id, ClaimStatus.QUEUED, ClaimStatus.ASSIGNED, Actor.SYSTEM)
102:                 val cleared = DashboardQueries.queues().single { it.directionCode == "DASH_TEST" }
103:                 assertEquals(0L, cleared.queued)
104:                 assertNull(cleared.oldestQueuedAt)
105:                 throw Rollback()
106:             }
107:         }
108:     }
109: 
110:     @Test
111:     fun recommendationsRespectAvailabilitySpecializationAndCapacity() {
112:         val config = DashboardConfig(2, 1)
113:         val queues = DashboardRules.queues(listOf(QueueLoadDto("MANUAL_REVIEW", 2, 1, 0, null)), config)
114:         assertTrue(queues.single().overloadWarning)
115:         val operator = OperatorDto(1, "Test", OperatorAvailability.ONLINE, listOf("MANUAL_REVIEW"), 0, 5)
116:         fun code(staff: OperatorDto) = DashboardRules.recommendations(queues, listOf(staff)).single().code
117:         assertEquals("ASSIGN_AVAILABLE", code(operator))
118:         assertEquals("ADD_CAPACITY", code(operator.copy(availability = OperatorAvailability.OFFLINE)))
119:         assertEquals("ADD_CAPACITY", code(operator.copy(directions = listOf("STANDARD"))))
120:         assertEquals("ADD_CAPACITY", code(operator.copy(activeClaims = 5)))
121:         val overdue = DashboardRules.queues(listOf(QueueLoadDto("STANDARD", 1, 0, 1, null)), config)
122:         assertTrue(overdue.single().overloadWarning)
123:         assertTrue(DashboardRules.recommendations(overdue, emptyList()).any { it.code == "REVIEW_OVERDUE" })
124:         assertFalse(DashboardRules.queues(listOf(QueueLoadDto("STANDARD", 1, 0, 0, null)), config).single().overloadWarning)
125:     }
126: 
127:     @Test
128:     fun nonPositiveThresholdsAreRejected() {
129:         assertFailsWith<IllegalArgumentException> { DashboardConfig(0, 1) }
130:         assertFailsWith<IllegalArgumentException> { DashboardConfig(1, -1) }
131:     }
132: }
````

## File: server/src/test/kotlin/ru/tinsurance/server/FilesTest.kt
````kotlin
  1: package ru.tinsurance.server
  2: 
  3: import ru.tinsurance.api.*
  4: import ru.tinsurance.api.mobile.*
  5: import ru.tinsurance.api.operator.*
  6: import ru.tinsurance.server.demo.DemoData
  7: import io.ktor.client.*
  8: import io.ktor.client.call.*
  9: import io.ktor.client.request.*
 10: import io.ktor.client.request.forms.*
 11: import io.ktor.client.statement.*
 12: import io.ktor.http.*
 13: import kotlinx.coroutines.async
 14: import kotlinx.coroutines.coroutineScope
 15: import kotlinx.serialization.json.buildJsonObject
 16: import kotlinx.serialization.json.put
 17: import ru.tinsurance.server.files.FileInspector
 18: import ru.tinsurance.server.files.PerceptualHash
 19: import ru.tinsurance.server.files.StubS3Bucket
 20: import java.awt.Color
 21: import java.awt.GradientPaint
 22: import java.awt.RenderingHints
 23: import java.awt.image.BufferedImage
 24: import java.io.ByteArrayOutputStream
 25: import java.time.OffsetDateTime
 26: import java.util.UUID
 27: import java.util.zip.CRC32
 28: import javax.imageio.ImageIO
 29: import kotlin.random.Random
 30: import kotlin.test.*
 31: 
 32: /** Шаг 2: загрузка материалов (CHECK-003). Клиент — Анна. */
 33: class FilesTest {
 34: 
 35:     // ---------------------------------------------------------------- тестовые файлы
 36: 
 37:     private fun image(format: String, seed: Int, w: Int = 64, h: Int = 48): ByteArray {
 38:         val img = BufferedImage(w, h, BufferedImage.TYPE_INT_RGB)
 39:         val rnd = Random(seed)
 40:         for (x in 0 until w) for (y in 0 until h) img.setRGB(x, y, rnd.nextInt(0xFFFFFF))
 41:         return ByteArrayOutputStream().also { ImageIO.write(img, format, it) }.toByteArray()
 42:     }
 43: 
 44:     private fun jpeg(seed: Int) = image("jpg", seed)
 45:     private fun png(seed: Int) = image("png", seed)
 46: 
 47:     /** «Снимок» со структурой — градиент и фигуры: у случайного шума перцептивный хэш не имеет смысла. */
 48:     private fun scene(seed: Int, w: Int = 640, h: Int = 480): BufferedImage {
 49:         val img = BufferedImage(w, h, BufferedImage.TYPE_INT_RGB)
 50:         val rnd = Random(seed)
 51:         val g = img.createGraphics()
 52:         g.paint = GradientPaint(0f, 0f, Color(rnd.nextInt(0xFFFFFF)), w.toFloat(), h.toFloat(), Color(rnd.nextInt(0xFFFFFF)))
 53:         g.fillRect(0, 0, w, h)
 54:         repeat(6) {
 55:             g.color = Color(rnd.nextInt(0xFFFFFF))
 56:             g.fillOval(rnd.nextInt(w), rnd.nextInt(h), 60 + rnd.nextInt(w / 2), 60 + rnd.nextInt(h / 2))
 57:         }
 58:         g.dispose()
 59:         return img
 60:     }
 61: 
 62:     private fun BufferedImage.encoded(format: String = "jpg") = ByteArrayOutputStream().also { ImageIO.write(this, format, it) }.toByteArray()
 63: 
 64:     private fun BufferedImage.resized(w: Int, h: Int): BufferedImage = BufferedImage(w, h, BufferedImage.TYPE_INT_RGB).also {
 65:         val g = it.createGraphics()
 66:         g.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR)
 67:         g.drawImage(this, 0, 0, w, h, null)
 68:         g.dispose()
 69:     }
 70: 
 71:     /** Поворот на 90° по часовой — так мессенджер «применяет» EXIF-ориентацию 6 к пикселям. */
 72:     private fun BufferedImage.rotatedClockwise(): BufferedImage = BufferedImage(height, width, BufferedImage.TYPE_INT_RGB).also {
 73:         for (x in 0 until width) for (y in 0 until height) it.setRGB(height - 1 - y, x, getRGB(x, y))
 74:     }
 75: 
 76:     private fun phash(bytes: ByteArray): Long? = FileInspector(50_000_000).inspect(bytes, listOf("image/jpeg", "image/png")).phash
 77: 
 78:     /** JPEG с EXIF: ориентация 6 и «геолокация» (маркер SECRET-GPS), вставлен сразу после SOI. */
 79:     private fun jpegWithExif(seed: Int): ByteArray = withExif(jpeg(seed))
 80: 
 81:     private fun withExif(base: ByteArray): ByteArray {
 82:         val tiff = byteArrayOf(
 83:             'I'.code.toByte(), 'I'.code.toByte(), 0x2A, 0, 8, 0, 0, 0,
 84:             2, 0,
 85:             0x12, 0x01, 3, 0, 1, 0, 0, 0, 6, 0, 0, 0,             // Orientation = 6
 86:             0x25, 0x88.toByte(), 4, 0, 1, 0, 0, 0, 38, 0, 0, 0,  // GPSInfo → смещение 38
 87:             0, 0, 0, 0,
 88:         ) + "SECRET-GPS-55.0302,82.9204".toByteArray()
 89:         val data = "Exif".toByteArray() + byteArrayOf(0, 0) + tiff
 90:         val len = data.size + 2
 91:         val app1 = byteArrayOf(0xFF.toByte(), 0xE1.toByte(), (len shr 8).toByte(), len.toByte()) + data
 92:         return base.copyOfRange(0, 2) + app1 + base.copyOfRange(2, base.size)
 93:     }
 94: 
 95:     private fun pngChunk(type: String, data: ByteArray): ByteArray {
 96:         val typeBytes = type.toByteArray()
 97:         val crc = CRC32().apply { update(typeBytes); update(data) }.value
 98:         fun int(v: Long) = byteArrayOf((v shr 24).toByte(), (v shr 16).toByte(), (v shr 8).toByte(), v.toByte())
 99:         return int(data.size.toLong()) + typeBytes + data + int(crc)
100:     }
101: 
102:     /** PNG с текстовым блоком (tEXt) после IHDR. */
103:     private fun pngWithText(seed: Int): ByteArray {
104:         val base = png(seed)
105:         val ihdrEnd = 8 + 25
106:         return base.copyOfRange(0, ihdrEnd) + pngChunk("tEXt", "Comment\u0000SECRET-TEXT".toByteArray()) + base.copyOfRange(ihdrEnd, base.size)
107:     }
108: 
109:     /** «Бомба»: заголовок PNG 30000×30000 при крошечном файле. */
110:     private fun pngBomb(): ByteArray {
111:         val ihdr = byteArrayOf(0, 0, 0x75, 0x30, 0, 0, 0x75, 0x30, 8, 2, 0, 0, 0)
112:         val signature = byteArrayOf(0x89.toByte(), 'P'.code.toByte(), 'N'.code.toByte(), 'G'.code.toByte(), 0x0D, 0x0A, 0x1A, 0x0A)
113:         return signature + pngChunk("IHDR", ihdr) + pngChunk("IDAT", ByteArray(16)) + pngChunk("IEND", ByteArray(0))
114:     }
115: 
116:     private fun pdf(extra: String = "") = "%PDF-1.4\n1 0 obj << /Type /Catalog $extra >> endobj\ntrailer << /Root 1 0 R >>\n%%EOF\n".toByteArray()
117: 
118:     // ---------------------------------------------------------------- помощники API
119: 
120:     private class Session(val http: HttpClient, val token: String, val userId: Long, val policyId: Long)
121: 
122:     private suspend fun HttpClient.anna(): Session = client(DemoData.CLIENT_ANNA)
123: 
124:     private suspend fun HttpClient.client(phone: String): Session {
125:         val auth = loginClient(phone, installationId = "files-test")
126:         val policy = get("/api/mobile/policies") { bearerAuth(auth.accessToken) }.body<List<PolicyDto>>().first()
127:         return Session(this, auth.accessToken, auth.user.id, policy.id)
128:     }
129: 
130:     private suspend fun Session.accidentDraft(): ClaimDetails = http.post("/api/mobile/claims") {
131:         bearerAuth(token); contentType(ContentType.Application.Json)
132:         setBody(
133:             CreateClaimRequest(
134:                 policyId = policyId, eventType = "CAR_ACCIDENT", eventAt = OffsetDateTime.now().minusHours(3).toString(),
135:                 eventLocation = "Новосибирск, ул. Ленина, 5", description = "Столкновение",
136:                 participants = listOf(ParticipantInput("APPLICANT_DRIVER", "Анна Смирнова")),
137:                 details = buildJsonObject { put("circumstances", "Не уступил дорогу") },
138:             )
139:         )
140:     }.body()
141: 
142:     private suspend fun Session.upload(
143:         claimId: Long, type: String, bytes: ByteArray, name: String = "photo.jpg",
144:         requestId: String? = null, replaces: Long? = null,
145:     ): HttpResponse = http.submitFormWithBinaryData(
146:         url = "/api/mobile/claims/$claimId/files",
147:         formData = formData {
148:             append("documentType", type)
149:             requestId?.let { append("clientRequestId", it) }
150:             replaces?.let { append("replacesFileId", it.toString()) }
151:             append("file", bytes, Headers.build {
152:                 append(HttpHeaders.ContentDisposition, "filename=\"$name\"")
153:                 append(HttpHeaders.ContentType, "application/octet-stream")
154:             })
155:         },
156:     ) { bearerAuth(token) }
157: 
158:     private fun query(sql: String): String? = TestDatabase.connection().use { c ->
159:         c.createStatement().use { st -> st.executeQuery(sql).use { rs -> if (rs.next()) rs.getString(1) else null } }
160:     }
161: 
162:     private fun contains(haystack: ByteArray, needle: String) = String(haystack, Charsets.ISO_8859_1).contains(needle)
163: 
164:     // ---------------------------------------------------------------- тесты
165: 
166:     @Test
167:     fun acceptedPhotoIsStoredQueuedForAnalysisAndOnlyOwnerCanRead() = apiTest { http ->
168:         val s = http.anna()
169:         val claim = s.accidentDraft()
170:         val response = s.upload(claim.id, "DAMAGE_PHOTO", jpeg(1))
171:         assertEquals(HttpStatusCode.Created, response.status)
172:         val file = response.body<ClaimFileDto>()
173:         assertEquals(FileStatus.ACCEPTED, file.status)
174:         assertEquals("image/jpeg", file.mimeType)
175: 
176:         // вопрос 50–51: анализ — в фоне, задача поставлена
177:         assertEquals("PENDING", query("select analysis_status from claim_files where id = ${file.id}"))
178:         assertEquals("1", query("select count(*) from background_jobs where dedup_key = 'ANALYZE_IMAGE:file:${file.id}'"))
179:         assertEquals("FILE_ADD", query("select action from audit_log where entity_type = 'FILE' and entity_id = ${file.id}"))
180: 
181:         val content = http.get("/api/mobile/claims/${claim.id}/files/${file.id}/content") { bearerAuth(s.token) }
182:         assertEquals(HttpStatusCode.OK, content.status)
183:         assertEquals(ContentType.Image.JPEG, content.contentType()?.withoutParameters())
184:         assertEquals("nosniff", content.headers["X-Content-Type-Options"])
185:         assertTrue(content.headers[HttpHeaders.ContentDisposition]!!.contains("claim-${claim.id}-file-${file.id}.jpg"))
186:         assertNotNull(ImageIO.read(content.readRawBytes().inputStream()))
187: 
188:         // чужой клиент не видит; оператор не видит файлы черновика
189:         val ivan = http.loginClient(DemoData.CLIENT_IVAN, installationId = "files-ivan").accessToken
190:         assertEquals(HttpStatusCode.NotFound, http.get("/api/mobile/claims/${claim.id}/files/${file.id}/content") { bearerAuth(ivan) }.status)
191:         val operator = http.loginOperator().accessToken
192:         assertEquals(HttpStatusCode.NotFound, http.get("/api/operator/claims/${claim.id}/files/${file.id}/content") { bearerAuth(operator) }.status)
193:         // и чужой не может загрузить в чужое обращение
194:         val foreign = s.upload(claim.id, "DAMAGE_PHOTO", jpeg(2)).let { it.status }
195:         assertEquals(HttpStatusCode.Created, foreign)
196:         assertEquals(HttpStatusCode.NotFound, http.submitFormWithBinaryData("/api/mobile/claims/${claim.id}/files", formData {
197:             append("documentType", "DAMAGE_PHOTO")
198:             append("file", jpeg(3), Headers.build { append(HttpHeaders.ContentDisposition, "filename=\"x.jpg\"") })
199:         }) { bearerAuth(ivan) }.status)
200:     }
201: 
202:     @Test
203:     fun s3StoresDraftFilesAndDoesNotExposeThemToOtherClients() = StubS3Bucket().use { bucket ->
204:         apiTest(bucket.config()) { http ->
205:             val owner = http.anna()
206:             val claim = owner.accidentDraft()
207:             val upload = owner.upload(claim.id, "DAMAGE_PHOTO", jpeg(57))
208:             assertEquals(HttpStatusCode.Created, upload.status)
209:             val file = upload.body<ClaimFileDto>()
210:             val path = MobileApi.CLAIM_FILE.path("id" to claim.id, "fileId" to file.id)
211:             val stored = bucket.objects.values.single()
212: 
213:             val other = http.loginClient(DemoData.CLIENT_IVAN, installationId = "s3-files-ivan").accessToken
214:             assertEquals(HttpStatusCode.NotFound, http.get("$path/content") { bearerAuth(other) }.status)
215:             assertEquals(0, bucket.reads.get())
216:             val downloaded = http.get("$path/content") { bearerAuth(owner.token) }
217:             assertEquals(HttpStatusCode.OK, downloaded.status)
218:             assertContentEquals(stored, downloaded.readRawBytes())
219:             assertEquals(HttpStatusCode.NoContent, http.delete(path) { bearerAuth(owner.token) }.status)
220:             assertTrue(bucket.objects.isEmpty())
221:         }
222:     }
223: 
224:     @Test
225:     fun s3WriteFailuresLeaveDraftConsistentAndCanBeRetried() = StubS3Bucket().use { bucket ->
226:         apiTest(bucket.config()) { http ->
227:             val owner = http.anna()
228:             val claim = owner.accidentDraft()
229:             val bytes = jpeg(58)
230:             val requestId = UUID.randomUUID().toString()
231:             bucket.deniedMethod = "PUT"
232:             val failed = owner.upload(claim.id, "DAMAGE_PHOTO", bytes, requestId = requestId)
233:             assertEquals(HttpStatusCode.InternalServerError, failed.status)
234:             assertFalse(failed.bodyAsText().contains(StubS3Bucket.SECRET))
235:             assertTrue(http.get("/api/mobile/claims/${claim.id}") { bearerAuth(owner.token) }.body<ClaimDetails>().files.isEmpty())
236: 
237:             bucket.deniedMethod = null
238:             val upload = owner.upload(claim.id, "DAMAGE_PHOTO", bytes, requestId = requestId)
239:             assertEquals(HttpStatusCode.Created, upload.status)
240:             val file = upload.body<ClaimFileDto>()
241:             val path = MobileApi.CLAIM_FILE.path("id" to claim.id, "fileId" to file.id)
242:             bucket.deniedMethod = "DELETE"
243:             assertEquals(HttpStatusCode.InternalServerError, http.delete(path) { bearerAuth(owner.token) }.status)
244:             assertEquals(HttpStatusCode.OK, http.get("$path/content") { bearerAuth(owner.token) }.status)
245: 
246:             bucket.deniedMethod = null
247:             assertEquals(HttpStatusCode.NoContent, http.delete(path) { bearerAuth(owner.token) }.status)
248:             assertTrue(bucket.objects.isEmpty())
249:         }
250:     }
251: 
252:     @Test
253:     fun metadataStrippedButOrientationKept() = apiTest { http ->
254:         val s = http.anna()
255:         val claim = s.accidentDraft()
256:         val jpegFile = s.upload(claim.id, "DAMAGE_PHOTO", jpegWithExif(10)).body<ClaimFileDto>()
257:         val stored = http.get("/api/mobile/claims/${claim.id}/files/${jpegFile.id}/content") { bearerAuth(s.token) }.readRawBytes()
258:         assertFalse(contains(stored, "SECRET-GPS"), "геолокация из EXIF должна быть удалена")
259:         assertTrue(contains(stored, "Exif"), "ориентация снимка должна сохраниться")
260:         assertNotNull(ImageIO.read(stored.inputStream()))
261: 
262:         val pngFile = s.upload(claim.id, "DAMAGE_PHOTO", pngWithText(11), name = "p.png").body<ClaimFileDto>()
263:         val storedPng = http.get("/api/mobile/claims/${claim.id}/files/${pngFile.id}/content") { bearerAuth(s.token) }.readRawBytes()
264:         assertFalse(contains(storedPng, "SECRET-TEXT"))
265:         assertNotNull(ImageIO.read(storedPng.inputStream()))
266:     }
267: 
268:     @Test
269:     fun badFilesRejectedWithReasonAndHint_otherMaterialsKept() = apiTest { http ->
270:         val s = http.anna()
271:         val claim = s.accidentDraft()
272:         s.upload(claim.id, "DAMAGE_PHOTO", jpeg(20))
273: 
274:         suspend fun rejected(type: String, bytes: ByteArray, reason: String) {
275:             val response = s.upload(claim.id, type, bytes)
276:             assertEquals(HttpStatusCode.UnprocessableEntity, response.status, reason)
277:             val file = response.body<ClaimFileDto>()
278:             assertEquals(FileStatus.REJECTED, file.status)
279:             assertEquals(reason, file.rejectionReason?.name)
280:             assertNotNull(file.hint)
281:         }
282:         val good = jpeg(21)
283:         rejected("DAMAGE_PHOTO", good.copyOfRange(0, good.size / 2), "CORRUPTED")             // обрезанный
284:         rejected("DAMAGE_PHOTO", "это не картинка".toByteArray(), "UNSUPPORTED_FORMAT")        // текст с именем .jpg
285:         rejected("DAMAGE_PHOTO", pdf(), "UNSUPPORTED_FORMAT")                                  // PDF вместо фото
286:         rejected("DAMAGE_PHOTO", pngBomb(), "TOO_MANY_PIXELS")                                 // «бомба»
287:         rejected("ACCIDENT_NOTICE", pdf("/OpenAction << /S /JavaScript /JS (app.alert(1)) >>"), "ACTIVE_CONTENT")
288:         assertEquals(HttpStatusCode.Created, s.upload(claim.id, "ACCIDENT_NOTICE", pdf(), name = "notice.pdf").status)
289: 
290:         // принятый ранее файл на месте (вопрос 16)
291:         val details = http.get("/api/mobile/claims/${claim.id}") { bearerAuth(s.token) }.body<ClaimDetails>()
292:         assertEquals(2, details.files.count { it.status == FileStatus.ACCEPTED })
293:         assertEquals(5, details.files.count { it.status == FileStatus.REJECTED })
294:     }
295: 
296:     @Test
297:     fun rejectedFileCanBeReplaced() = apiTest { http ->
298:         val s = http.anna()
299:         val claim = s.accidentDraft()
300:         repeat(2) { s.upload(claim.id, "DAMAGE_PHOTO", jpeg(30 + it)) }
301:         s.upload(claim.id, "ACCIDENT_NOTICE", pdf(), name = "n.pdf")
302:         val broken = s.upload(claim.id, "DAMAGE_PHOTO", jpeg(33).copyOfRange(0, 200)).body<ClaimFileDto>()
303: 
304:         val before = http.get("/api/mobile/claims/${claim.id}/completeness") { bearerAuth(s.token) }.body<CompletenessDto>()
305:         assertEquals(listOf(broken.id), before.problemFiles.map { it.fileId })
306: 
307:         val replacement = s.upload(claim.id, "DAMAGE_PHOTO", jpeg(34), replaces = broken.id)
308:         assertEquals(HttpStatusCode.Created, replacement.status)
309:         assertEquals("REPLACED", query("select status from claim_files where id = ${broken.id}"))
310: 
311:         val after = http.get("/api/mobile/claims/${claim.id}/completeness") { bearerAuth(s.token) }.body<CompletenessDto>()
312:         assertTrue(after.complete, after.toString())
313:         // сквозной сценарий: все материалы загружены через API → отправка уходит в анализ
314:         assertEquals(ClaimStatus.IN_ANALYSIS, http.post("/api/mobile/claims/${claim.id}/submit") { bearerAuth(s.token) }.body<ClaimDetails>().status)
315: 
316:         // после отправки загружать нельзя, а оператор видит файлы
317:         assertEquals(HttpStatusCode.Conflict, s.upload(claim.id, "DAMAGE_PHOTO", jpeg(35)).status)
318:         val operator = http.loginOperator().accessToken
319:         val fileId = replacement.body<ClaimFileDto>().id
320:         assertEquals(HttpStatusCode.OK, http.get("/api/operator/claims/${claim.id}/files/$fileId/content") { bearerAuth(operator) }.status)
321:     }
322: 
323:     @Test
324:     fun duplicatesAndRetriesDoNotCreateCopies() = apiTest { http ->
325:         val s = http.anna()
326:         val claim = s.accidentDraft()
327:         val photo = jpeg(40)
328:         val first = s.upload(claim.id, "DAMAGE_PHOTO", photo).body<ClaimFileDto>()
329: 
330:         val again = s.upload(claim.id, "DAMAGE_PHOTO", photo, name = "copy.jpg")
331:         assertEquals(HttpStatusCode.OK, again.status)
332:         val duplicate = again.body<ClaimFileDto>()
333:         assertEquals(FileStatus.DUPLICATE, duplicate.status)
334:         assertEquals(first.id, duplicate.duplicateOfFileId)
335: 
336:         val requestId = UUID.randomUUID().toString()
337:         val a = s.upload(claim.id, "DAMAGE_PHOTO", jpeg(41), requestId = requestId)
338:         val b = s.upload(claim.id, "DAMAGE_PHOTO", jpeg(41), requestId = requestId)
339:         assertEquals(HttpStatusCode.Created, a.status)
340:         assertEquals(HttpStatusCode.OK, b.status)
341:         assertEquals(a.body<ClaimFileDto>().id, b.body<ClaimFileDto>().id)
342: 
343:         // то же фото в другом обращении — пометка для ручной проверки
344:         val other = s.accidentDraft()
345:         s.upload(other.id, "DAMAGE_PHOTO", photo)
346:         assertEquals(claim.id.toString(), query("select duplicate_of_claim_id from claims where id = ${other.id}"))
347:     }
348: 
349:     @Test
350:     fun limitsEnforced() = apiTest(TestDatabase.config("files.maxFilesPerClaim" to "2")) { http ->
351:         val s = http.anna()
352:         val claim = s.accidentDraft()
353:         repeat(2) { assertEquals(HttpStatusCode.Created, s.upload(claim.id, "DAMAGE_PHOTO", jpeg(50 + it)).status) }
354:         val third = s.upload(claim.id, "DAMAGE_PHOTO", jpeg(52))
355:         assertEquals(HttpStatusCode.Conflict, third.status)
356:         assertEquals("FILES_LIMIT", third.body<ErrorResponse>().error)
357: 
358:         TestDatabase.connection().use { it.createStatement().execute("update document_types set max_size_bytes = 100 where code = 'OTHER'") }
359:         try {
360:             val other = s.accidentDraft()
361:             val big = s.upload(other.id, "OTHER", pdf(" ".repeat(500)), name = "big.pdf")
362:             assertEquals(HttpStatusCode.PayloadTooLarge, big.status)
363:             assertEquals("0", query("select count(*) from claim_files where claim_id = ${other.id}"))
364:         } finally {
365:             TestDatabase.connection().use { it.createStatement().execute("update document_types set max_size_bytes = 20971520 where code = 'OTHER'") }
366:         }
367:     }
368: 
369:     @Test
370:     fun replacementAtFileCountLimitKeepsOnlyNewFileActive() = apiTest(TestDatabase.config("files.maxFilesPerClaim" to "1")) { http ->
371:         val s = http.anna()
372:         val claim = s.accidentDraft()
373:         val old = s.upload(claim.id, "DAMAGE_PHOTO", jpeg(810)).body<ClaimFileDto>()
374:         val replacement = s.upload(claim.id, "DAMAGE_PHOTO", jpeg(811), replaces = old.id)
375:         assertEquals(HttpStatusCode.Created, replacement.status)
376:         assertEquals("REPLACED", query("select status from claim_files where id = ${old.id}"))
377:         assertEquals("1", query("select count(*) from claim_files where claim_id = ${claim.id} and status = 'ACCEPTED'"))
378:         assertEquals(HttpStatusCode.Conflict, s.upload(claim.id, "DAMAGE_PHOTO", jpeg(812), replaces = old.id).status)
379:     }
380: 
381:     @Test
382:     fun concurrentReplacementsKeepOneSuccessor() = apiTest { http ->
383:         val s = http.anna()
384:         val claim = s.accidentDraft()
385:         val old = s.upload(claim.id, "DAMAGE_PHOTO", jpeg(820)).body<ClaimFileDto>()
386:         val statuses = coroutineScope {
387:             val a = async { s.upload(claim.id, "DAMAGE_PHOTO", jpeg(821), replaces = old.id).status }
388:             val b = async { s.upload(claim.id, "DAMAGE_PHOTO", jpeg(822), replaces = old.id).status }
389:             listOf(a.await(), b.await())
390:         }
391:         assertEquals(1, statuses.count { it == HttpStatusCode.Created })
392:         assertEquals(1, statuses.count { it == HttpStatusCode.Conflict })
393:         assertEquals("1", query("select count(*) from claim_files where claim_id = ${claim.id} and status = 'ACCEPTED'"))
394:         assertEquals("2", query("select count(*) from claim_files where claim_id = ${claim.id}"))
395:     }
396: 
397:     @Test
398:     fun replacementCountsFinalBytesAndStillRejectsOversize() = apiTest(TestDatabase.config("files.maxTotalBytesPerClaim" to "700")) { http ->
399:         val s = http.anna()
400:         val claim = s.accidentDraft()
401:         val old = s.upload(claim.id, "OTHER", pdf(" ".repeat(350)), name = "a.pdf").body<ClaimFileDto>()
402:         val replacement = s.upload(claim.id, "OTHER", pdf(" ".repeat(400)), name = "b.pdf", replaces = old.id)
403:         assertEquals(HttpStatusCode.Created, replacement.status)
404:         val current = replacement.body<ClaimFileDto>()
405:         val tooBig = s.upload(claim.id, "OTHER", pdf(" ".repeat(700)), name = "c.pdf", replaces = current.id)
406:         assertEquals(HttpStatusCode.Conflict, tooBig.status)
407:         assertEquals("ACCEPTED", query("select status from claim_files where id = ${current.id}"))
408:     }
409: 
410:     @Test
411:     fun clientFileNameNeverReachesStoragePath() = apiTest { http ->
412:         val s = http.anna()
413:         val claim = s.accidentDraft()
414:         val file = s.upload(claim.id, "DAMAGE_PHOTO", jpeg(60), name = "../../../etc/passwd.jpg").body<ClaimFileDto>()
415:         assertEquals("passwd.jpg", file.originalName)
416:         val key = query("select storage_key from claim_files where id = ${file.id}")!!
417:         assertTrue(key.matches(Regex("""claims/${claim.id}/[0-9a-f-]{36}\.jpg""")), key)
418:         assertTrue(java.nio.file.Files.exists(TestDatabase.storageDir.resolve(key)))
419:     }
420: 
421:     // ---------------------------------------------------------------- после ревью: фото, отклонённые анализом, и похожие снимки
422: 
423:     @Test
424:     fun photoRejectedByAnalysisStaysViewable() = apiTest { http ->
425:         val s = http.anna()
426:         val claim = s.accidentDraft()
427:         val photo = s.upload(claim.id, "DAMAGE_PHOTO", jpeg(80)).body<ClaimFileDto>()
428:         val broken = s.upload(claim.id, "DAMAGE_PHOTO", jpeg(81).copyOfRange(0, 200)).body<ClaimFileDto>()
429:         // так фото пометит фоновый анализ (шаг 3): файл принят и сохранён, но снимок плохой
430:         TestDatabase.connection().use {
431:             it.createStatement().execute("update claim_files set status = 'REJECTED', rejection_reason = 'LOW_QUALITY' where id = ${photo.id}")
432:         }
433:         http.post("/api/mobile/claims/${claim.id}/submit") { bearerAuth(s.token) }
434:         val operator = http.loginOperator().accessToken
435: 
436:         // сам снимок видят и клиент (что переснять), и оператор (подтвердить или переопределить вердикт модели)
437:         assertEquals(HttpStatusCode.OK, http.get("/api/mobile/claims/${claim.id}/files/${photo.id}/content") { bearerAuth(s.token) }.status)
438:         assertEquals(HttpStatusCode.OK, http.get("/api/operator/claims/${claim.id}/files/${photo.id}/content") { bearerAuth(operator) }.status)
439:         // отклонённый при загрузке файл не хранится — отдавать нечего
440:         assertEquals(HttpStatusCode.NotFound, http.get("/api/mobile/claims/${claim.id}/files/${broken.id}/content") { bearerAuth(s.token) }.status)
441:         assertEquals(HttpStatusCode.NotFound, http.get("/api/operator/claims/${claim.id}/files/${broken.id}/content") { bearerAuth(operator) }.status)
442:     }
443: 
444:     @Test
445:     fun perceptualHashSurvivesResizeRecompressionAndRotation() {
446:         val original = scene(90)
447:         val hash = phash(original.encoded())!!
448:         // пересжатие и уменьшение (мессенджер) — тот же снимок
449:         assertTrue(PerceptualHash.distance(hash, phash(original.resized(320, 240).encoded())!!) <= 5)
450:         assertTrue(PerceptualHash.distance(hash, phash(original.encoded("png"))!!) <= 5)
451:         // EXIF-ориентация 6 против копии, где поворот уже применён к пикселям
452:         val withOrientation = phash(withExif(original.encoded()))!!
453:         val physicallyRotated = phash(original.rotatedClockwise().encoded())!!
454:         assertTrue(PerceptualHash.distance(withOrientation, physicallyRotated) <= 5)
455:         // другой снимок — далеко
456:         assertTrue(PerceptualHash.distance(hash, phash(scene(91).encoded())!!) > 10)
457:         // однотонный кадр не сравниваем: хэш у него случайный
458:         assertNull(phash(BufferedImage(320, 240, BufferedImage.TYPE_INT_RGB).encoded()))
459:     }
460: 
461:     @Test
462:     fun resizedCopyOfPhotoFromAnotherClaimIsFlaggedForOperatorButNotShownToClient() = apiTest { http ->
463:         val anna = http.anna()
464:         val annaClaim = anna.accidentDraft()
465:         val original = scene(95)
466:         val annaFile = anna.upload(annaClaim.id, "DAMAGE_PHOTO", original.encoded()).body<ClaimFileDto>()
467: 
468:         // другой клиент загружает тот же снимок, пересжатый мессенджером: SHA-256 другой, снимок — тот же
469:         val oleg = http.client(DemoData.CLIENT_OLEG)
470:         val olegClaim = oleg.accidentDraft()
471:         val copy = oleg.upload(olegClaim.id, "DAMAGE_PHOTO", original.resized(480, 360).encoded())
472:         assertEquals(HttpStatusCode.Created, copy.status)
473:         val copyFile = copy.body<ClaimFileDto>()
474:         assertNull(copyFile.duplicateOfFileId, "клиенту не сообщаем, что снимок нашёлся в чужом обращении")
475:         assertEquals(annaClaim.id.toString(), query("select duplicate_of_claim_id from claims where id = ${olegClaim.id}"))
476: 
477:         http.post("/api/mobile/claims/${olegClaim.id}/submit") { bearerAuth(oleg.token) }
478:         val operator = http.loginOperator().accessToken
479:         val card = http.get("/api/operator/claims/${olegClaim.id}") { bearerAuth(operator) }.body<ClaimCard>()
480:         val flagged = card.files.single { it.file.id == copyFile.id }.foundInOtherClaim
481:         assertNotNull(flagged)
482:         assertEquals(annaClaim.id, flagged.claimId)
483:         assertEquals(annaFile.id, flagged.fileId)
484:         assertEquals(MatchType.SIMILAR, flagged.match)
485:     }
486: 
487:     @Test
488:     fun clientDeletesExtraFileOnlyFromDraft() = apiTest { http ->
489:         val s = http.anna()
490:         val claim = s.accidentDraft()
491:         val extra = s.upload(claim.id, "DAMAGE_PHOTO", jpeg(31)).body<ClaimFileDto>()
492:         val path = MobileApi.CLAIM_FILE.path("id" to claim.id, "fileId" to extra.id)
493:         val storageKey = query("select storage_key from claim_files where id = ${extra.id}")!!
494: 
495:         assertEquals(HttpStatusCode.NotFound, http.delete(path) { bearerAuth(http.client(DemoData.CLIENT_OLEG).token) }.status)
496:         assertEquals(HttpStatusCode.NoContent, http.delete(path) { bearerAuth(s.token) }.status)
497:         assertEquals(HttpStatusCode.NotFound, http.delete(path) { bearerAuth(s.token) }.status)
498: 
499:         val details = http.get("/api/mobile/claims/${claim.id}") { bearerAuth(s.token) }.body<ClaimDetails>()
500:         assertTrue(details.files.none { it.id == extra.id })
501:         assertEquals(HttpStatusCode.NotFound, http.get("$path/content") { bearerAuth(s.token) }.status)
502:         assertFalse(java.nio.file.Files.exists(TestDatabase.storageDir.resolve(storageKey)))
503:         assertEquals("DELETED", query("select status from claim_files where id = ${extra.id}"))
504:         assertEquals("1", query("select count(*) from audit_log where entity_id = ${extra.id} and action = 'FILE_DELETE'"))
505: 
506:         // после отправки файл не удаляется, а заменяется по запросу
507:         val kept = s.upload(claim.id, "DAMAGE_PHOTO", jpeg(32)).body<ClaimFileDto>()
508:         http.post("/api/mobile/claims/${claim.id}/submit") { bearerAuth(s.token) }
509:         val afterSubmit = http.delete(MobileApi.CLAIM_FILE.path("id" to claim.id, "fileId" to kept.id)) { bearerAuth(s.token) }
510:         assertEquals(HttpStatusCode.Conflict, afterSubmit.status)
511:     }
512: }
````

## File: server/src/test/kotlin/ru/tinsurance/server/JobWorkerTest.kt
````kotlin
 1: package ru.tinsurance.server
 2: 
 3: import io.ktor.client.request.*
 4: import kotlinx.serialization.json.buildJsonObject
 5: import org.jetbrains.exposed.v1.jdbc.transactions.transaction
 6: import ru.tinsurance.server.jobs.*
 7: import java.time.Duration
 8: import kotlin.test.*
 9: 
10: /** Очередь задач и воркер на крайних случаях: сбой при завершении, «зависшие» задачи, повторная постановка. */
11: class JobWorkerTest {
12: 
13:     private class FailingHandler : JobHandler {
14:         override val type = JobType.SEND_NOTIFICATION
15:         override suspend fun handle(job: Job) = JobOutcome.Failed("Нет получателя")
16:         override suspend fun giveUp(job: Job, error: String) = error("Сбой при завершении")
17:     }
18: 
19:     private val config = WorkerConfig(
20:         enabled = false, pollInterval = Duration.ofSeconds(1), batchSize = 10, concurrency = 1,
21:         lease = Duration.ofMinutes(5), maintenanceInterval = Duration.ofMinutes(1),
22:     )
23: 
24:     /** Приложение поднимается ради миграций; задачи других тестов снимаются, чтобы воркер их не взял. */
25:     private fun workerTest(block: suspend (JobWorker) -> Unit) = apiTest { http ->
26:         http.get("/health")
27:         sql("update background_jobs set status = 'DONE' where status in ('PENDING', 'RUNNING')")
28:         block(JobWorker(TestDatabase.database, listOf(FailingHandler()), config))
29:     }
30: 
31:     private fun insertJob(key: String, status: String, attempts: Int, maxAttempts: Int, lockedHoursAgo: Int? = null) = sql(
32:         """
33:         insert into background_jobs (type, payload, dedup_key, status, attempts, max_attempts, run_after, locked_at, locked_by)
34:         values ('SEND_NOTIFICATION', '{}', '$key', '$status', $attempts, $maxAttempts, now(),
35:                 ${lockedHoursAgo?.let { "now() - interval '$it hours'" } ?: "null"}, ${if (lockedHoursAgo != null) "'dead'" else "null"})
36:         """.trimIndent()
37:     )
38: 
39:     private fun jobStatus(key: String) = query("select status from background_jobs where dedup_key = '$key' order by id desc limit 1")
40: 
41:     @Test
42:     fun errorInGiveUpStillMarksJobFailed() = workerTest { worker ->
43:         val key = "test-give-up-${System.nanoTime()}"
44:         insertJob(key, "PENDING", attempts = 0, maxAttempts = 1)
45:         worker.runReady()
46:         assertEquals("FAILED", jobStatus(key))
47:     }
48: 
49:     @Test
50:     fun staleJobWithoutAttemptsLeftFailsInsteadOfRunningAgain() = workerTest { worker ->
51:         val exhausted = "test-stale-last-${System.nanoTime()}"
52:         val retryable = "test-stale-retry-${System.nanoTime()}"
53:         insertJob(exhausted, "RUNNING", attempts = 3, maxAttempts = 3, lockedHoursAgo = 1)
54:         insertJob(retryable, "RUNNING", attempts = 1, maxAttempts = 3, lockedHoursAgo = 1)
55: 
56:         worker.maintenance()
57:         assertEquals("PENDING", jobStatus(exhausted))
58:         assertEquals("PENDING", jobStatus(retryable))
59:         worker.runReady()
60:         assertEquals("FAILED", jobStatus(exhausted))
61:         assertEquals("3", query("select attempts from background_jobs where dedup_key = '$exhausted'"))
62:     }
63: 
64:     @Test
65:     fun sameKeyIsQueuedOnceWhileActiveAndAgainAfterCompletion() = workerTest { _ ->
66:         val key = "test-dedup-${System.nanoTime()}"
67:         fun enqueue() = transaction(TestDatabase.database) { JobQueue.enqueue(JobType.SEND_NOTIFICATION, buildJsonObject { }, key) }
68: 
69:         enqueue()
70:         enqueue()
71:         assertEquals("1", query("select count(*) from background_jobs where dedup_key = '$key'"))
72:         sql("update background_jobs set status = 'DONE' where dedup_key = '$key'")
73:         enqueue()
74:         assertEquals("2", query("select count(*) from background_jobs where dedup_key = '$key'"))
75:     }
76: }
````

## File: server/src/test/kotlin/ru/tinsurance/server/MobileApiTest.kt
````kotlin
 1: package ru.tinsurance.server
 2: 
 3: import ru.tinsurance.api.*
 4: import ru.tinsurance.api.mobile.*
 5: import ru.tinsurance.api.operator.*
 6: import ru.tinsurance.server.demo.DemoData
 7: import io.ktor.client.call.*
 8: import io.ktor.client.request.*
 9: import io.ktor.http.*
10: import java.util.UUID
11: import kotlin.test.*
12: 
13: class MobileApiTest {
14: 
15:     @Test
16:     fun createDraftIsIdempotentAndAppearsInListAndTimeline() = apiTest { client ->
17:         val token = client.loginClient().accessToken
18:         val policy = client.get("/api/mobile/policies") { bearerAuth(token) }.body<List<PolicyDto>>().first()
19:         val request = CreateClaimRequest(
20:             policyId = policy.id,
21:             eventType = "CAR_GLASS",
22:             eventAt = "2026-10-09T18:30:00+07:00",
23:             description = "Скол на лобовом стекле",
24:             clientRequestId = UUID.randomUUID().toString(),
25:         )
26: 
27:         val first = client.post("/api/mobile/claims") {
28:             bearerAuth(token); contentType(ContentType.Application.Json); setBody(request)
29:         }
30:         assertEquals(HttpStatusCode.Created, first.status)
31:         val claim = first.body<ClaimDetails>()
32:         assertEquals(ClaimStatus.DRAFT, claim.status)
33:         assertEquals("Черновик", claim.statusTitle)
34:         assertTrue(claim.claimNumber.startsWith("TS-"))
35: 
36:         // повтор с тем же clientRequestId (плохая сеть) — то же обращение, без дубля
37:         val retry = client.post("/api/mobile/claims") {
38:             bearerAuth(token); contentType(ContentType.Application.Json); setBody(request)
39:         }
40:         assertEquals(HttpStatusCode.OK, retry.status)
41:         assertEquals(claim.id, retry.body<ClaimDetails>().id)
42: 
43:         val list = client.get("/api/mobile/claims") { bearerAuth(token) }.body<List<ClaimListItem>>()
44:         assertEquals(1, list.count { it.id == claim.id })
45: 
46:         val timeline = client.get("/api/mobile/claims/${claim.id}/timeline") { bearerAuth(token) }.body<List<TimelineEvent>>()
47:         assertEquals(listOf(ClaimStatus.DRAFT), timeline.map { it.status })
48:     }
49: 
50:     @Test
51:     fun clientSeesNeedsInfoClaimWithChecklist() = apiTest { client ->
52:         val token = client.loginClient().accessToken
53:         val needsInfo = client.get("/api/mobile/claims") { bearerAuth(token) }.body<List<ClaimListItem>>()
54:             .single { it.status == ClaimStatus.NEEDS_INFO }
55:         assertTrue(needsInfo.actionRequired)
56: 
57:         val details = client.get("/api/mobile/claims/${needsInfo.id}") { bearerAuth(token) }.body<ClaimDetails>()
58:         val missing = details.openInfoRequest!!.items.map { it.documentType }
59:         assertEquals(listOf("ACCIDENT_NOTICE"), missing)
60: 
61:         val timeline = client.get("/api/mobile/claims/${needsInfo.id}/timeline") { bearerAuth(token) }.body<List<TimelineEvent>>()
62:         assertEquals(listOf(ClaimStatus.DRAFT, ClaimStatus.SUBMITTED, ClaimStatus.NEEDS_INFO), timeline.map { it.status })
63:     }
64: 
65:     @Test
66:     fun clientCannotSeeSomeoneElsesClaimOrUseForeignPolicy() = apiTest { client ->
67:         val ivan = client.loginClient(DemoData.CLIENT_IVAN).accessToken
68:         val anna = client.loginClient(DemoData.CLIENT_ANNA, installationId = "anna-phone").accessToken
69:         val annaClaim = client.get("/api/mobile/claims") { bearerAuth(anna) }.body<List<ClaimListItem>>().first()
70:         val annaPolicy = client.get("/api/mobile/policies") { bearerAuth(anna) }.body<List<PolicyDto>>().first()
71: 
72:         assertEquals(HttpStatusCode.NotFound, client.get("/api/mobile/claims/${annaClaim.id}") { bearerAuth(ivan) }.status)
73:         assertEquals(HttpStatusCode.NotFound, client.get("/api/mobile/claims/${annaClaim.id}/timeline") { bearerAuth(ivan) }.status)
74: 
75:         val foreignPolicy = client.post("/api/mobile/claims") {
76:             bearerAuth(ivan); contentType(ContentType.Application.Json); setBody(CreateClaimRequest(policyId = annaPolicy.id))
77:         }
78:         assertEquals(HttpStatusCode.BadRequest, foreignPolicy.status)
79:     }
80: }
````

## File: server/src/test/kotlin/ru/tinsurance/server/NotificationsTest.kt
````kotlin
  1: package ru.tinsurance.server
  2: 
  3: import io.ktor.client.call.*
  4: import io.ktor.client.request.*
  5: import io.ktor.http.*
  6: import kotlinx.serialization.json.buildJsonObject
  7: import kotlinx.serialization.json.put
  8: import ru.tinsurance.api.ClaimStatus
  9: import ru.tinsurance.api.mobile.*
 10: import ru.tinsurance.server.claims.*
 11: import ru.tinsurance.server.common.tx
 12: import ru.tinsurance.server.jobs.*
 13: import ru.tinsurance.server.notifications.*
 14: import kotlin.test.*
 15: 
 16: class NotificationsTest {
 17:     @Test
 18:     fun submitCreatesInboxAndDeliveryJobsWithoutTechnicalDuplicates() = claimFlowTest {
 19:         val id = glassDraft().id
 20:         submit(id)
 21:         assertEquals("2", query("select count(*) from notifications where claim_id=$id and channel='IN_APP'"))
 22:         assertEquals("3", query("select count(*) from notifications where claim_id=$id and channel in ('PUSH','SMS')"))
 23:         runWorker()
 24:         assertEquals("3", query("select count(*) from notifications where claim_id=$id and channel in ('PUSH','SMS') and sent_at is not null"))
 25:         assertEquals("0", query("select count(*) from background_jobs where type='SEND_NOTIFICATION' and status='FAILED' and (payload->>'notificationId')::bigint in (select id from notifications where claim_id=$id)"))
 26:     }
 27: 
 28:     @Test
 29:     fun ownershipReadIdempotencyAndPagination() = claimFlowTest {
 30:         submit(glassDraft().id)
 31:         val base = "/api/mobile/notifications"
 32:         val first = http.get("$base?limit=1") { bearerAuth(token) }.body<NotificationsPage>()
 33:         assertEquals(1, first.items.size)
 34:         val next = http.get("$base?limit=1&beforeId=${first.nextBeforeId}") { bearerAuth(token) }.body<NotificationsPage>()
 35:         assertTrue(next.items.single().id < first.items.single().id)
 36:         val id = first.items.single().id
 37:         val other = http.loginClient()
 38:         assertEquals(HttpStatusCode.NotFound, http.post("$base/$id/read") { bearerAuth(other.accessToken) }.status)
 39:         assertEquals(HttpStatusCode.Unauthorized, http.get(base).status)
 40:         val op = http.loginOperator()
 41:         assertEquals(HttpStatusCode.Unauthorized, http.get(base) { bearerAuth(op.accessToken) }.status)
 42:         val read = http.post("$base/$id/read") { bearerAuth(token) }.body<NotificationDto>()
 43:         assertNotNull(read.readAt)
 44:         assertEquals(read.readAt, http.post("$base/$id/read") { bearerAuth(token) }.body<NotificationDto>().readAt)
 45:         val unread = http.get("$base?unreadOnly=true&limit=100") { bearerAuth(token) }.body<NotificationsPage>()
 46:         assertTrue(unread.items.none { it.id == id })
 47:         for (q in listOf("limit=0", "limit=101", "beforeId=no", "unreadOnly=maybe")) {
 48:             assertEquals(HttpStatusCode.BadRequest, http.get("$base?$q") { bearerAuth(token) }.status)
 49:         }
 50:     }
 51: 
 52:     @Test
 53:     fun rollbackAndVisibilityDoNotLeakNotificationsOrInternalReason() = claimFlowTest {
 54:         val id = glassDraft().id
 55:         assertFailsWith<IllegalStateException> {
 56:             TestDatabase.database.tx {
 57:                 ClaimStatusService.transition(id, ClaimStatus.DRAFT, ClaimStatus.SUBMITTED, Actor.client(userId))
 58:                 error("rollback")
 59:             }
 60:         }
 61:         assertEquals("DRAFT", status(id))
 62:         assertEquals("0", query("select count(*) from notifications where claim_id=$id"))
 63:         TestDatabase.database.tx {
 64:             ClaimStatusService.transition(id, ClaimStatus.DRAFT, ClaimStatus.SUBMITTED, Actor.client(userId), visibleToClient = false)
 65:         }
 66:         assertEquals("0", query("select count(*) from notifications where claim_id=$id"))
 67:         TestDatabase.database.tx {
 68:             ClaimStatusService.transition(id, ClaimStatus.SUBMITTED, ClaimStatus.NEEDS_INFO, Actor.SYSTEM,
 69:                 reason = "internal secret", clientComment = "Добавьте фото")
 70:         }
 71:         assertEquals("Добавьте фото", query("select body from notifications where claim_id=$id and channel='IN_APP'"))
 72:     }
 73: 
 74:     @Test
 75:     fun senderRetriesAndDoesNotResendDeliveredNotification() = claimFlowTest {
 76:         val claim = glassDraft().id
 77:         submit(claim)
 78:         val id = query("select id from notifications where claim_id=$claim and channel='PUSH' order by id limit 1")!!.toLong()
 79:         val job = Job(1, JobType.SEND_NOTIFICATION, buildJsonObject { put("notificationId", id) }, 1, 5)
 80:         val failing = SendNotificationHandler(TestDatabase.database, NotificationSender { _, _ -> error("offline") })
 81:         assertIs<JobOutcome.Retry>(failing.handle(job))
 82:         assertNull(query("select sent_at from notifications where id=$id"))
 83:         var delivered = 0
 84:         val handler = SendNotificationHandler(TestDatabase.database, NotificationSender { _, _ -> delivered++ })
 85:         assertEquals(JobOutcome.Done, handler.handle(job))
 86:         assertEquals(JobOutcome.Done, handler.handle(job))
 87:         assertEquals(1, delivered)
 88:     }
 89:     @Test
 90:     fun workerStopsAfterFiveFailuresAndInboxRemainsAvailable() = claimFlowTest {
 91:         val id = glassDraft().id
 92:         submit(id)
 93:         var attempts = 0
 94:         val handler = SendNotificationHandler(TestDatabase.database, NotificationSender { _, _ ->
 95:             attempts++
 96:             error("offline")
 97:         })
 98:         val failingWorker = JobWorker(TestDatabase.database, listOf(handler), WorkerConfig.from(TestDatabase.config()))
 99:         repeat(5) {
100:             sql("update background_jobs set run_after=now() where type='SEND_NOTIFICATION' and status='PENDING'")
101:             failingWorker.runReady()
102:         }
103:         assertEquals(15, attempts)
104:         assertEquals("3", query("select count(*) from background_jobs where type='SEND_NOTIFICATION' and status='FAILED' and (payload->>'notificationId')::bigint in (select id from notifications where claim_id=$id)"))
105:         assertEquals("0", query("select count(*) from notifications where claim_id=$id and channel!='IN_APP' and sent_at is not null"))
106:         assertEquals("2", query("select count(*) from notifications where claim_id=$id and channel='IN_APP'"))
107:     }
108: 
109:     @Test
110:     fun policyIncludesOnlyKeyEvents() {
111:         for (status in ClaimStatus.entries) {
112:             val expected = when (status) {
113:                 ClaimStatus.NEEDS_INFO -> listOf("IN_APP", "PUSH", "SMS")
114:                 ClaimStatus.SUBMITTED, ClaimStatus.IN_REVIEW, ClaimStatus.COMPLETED, ClaimStatus.CANCELLED -> listOf("IN_APP", "PUSH")
115:                 else -> emptyList()
116:             }
117:             assertEquals(expected, NotificationPolicy.channels(status), status.name)
118:         }
119:     }
120: 
121: }
````

## File: server/src/test/kotlin/ru/tinsurance/server/OpenApiTest.kt
````kotlin
 1: package ru.tinsurance.server
 2: 
 3: import io.ktor.client.request.*
 4: import io.ktor.client.statement.*
 5: import io.ktor.http.*
 6: import kotlinx.serialization.json.*
 7: import ru.tinsurance.api.MobileApi
 8: import ru.tinsurance.api.OperatorApi
 9: import ru.tinsurance.server.openapi.buildOpenApi
10: import java.nio.file.Files
11: import java.nio.file.Path
12: import kotlin.test.*
13: 
14: class OpenApiTest {
15:     private val document get() = buildOpenApi()
16: 
17:     @Test
18:     fun documentAndLocalSwaggerAssetsAreServedWithoutChangingApiAuthentication() = apiTest { http ->
19:         val result = http.get("/openapi.json")
20:         assertEquals(HttpStatusCode.OK, result.status)
21:         assertEquals("3.2.1", Json.parseToJsonElement(result.bodyAsText()).jsonObject.getValue("openapi").jsonPrimitive.content)
22:         for (url in listOf("/swagger/index.html", "/swagger/swagger-ui.css", "/swagger/swagger-ui-bundle.js")) {
23:             val response = http.get(url)
24:             assertEquals(HttpStatusCode.OK, response.status, url)
25:             assertTrue(response.bodyAsText().isNotBlank())
26:         }
27:         assertEquals(HttpStatusCode.Unauthorized, http.get(MobileApi.CLAIMS).status)
28:         Files.createDirectories(Path.of("build"))
29:         Files.writeString(Path.of("build/openapi.json"), result.bodyAsText())
30:     }
31: 
32:     @Test
33:     fun everyImplementedRouteAndSharedPathIsDocumented() {
34:         val paths = document.getValue("paths").jsonObject
35:         for (type in listOf(MobileApi::class.java, OperatorApi::class.java)) {
36:             for (field in type.fields.filter { it.type == String::class.java && it.name != "BASE" }) {
37:                 assertTrue(field.get(null) in paths, field.name)
38:             }
39:         }
40:         val regex = Regex("(get|post|put|patch|delete)\\((MobileApi|OperatorApi)\\.([A-Z_]+)\\)")
41:         Files.walk(Path.of("src/main/kotlin/ru/tinsurance/server")).use { files ->
42:             files.filter { it.toString().endsWith("Routes.kt") }.forEach { file ->
43:                 regex.findAll(Files.readString(file)).forEach { match ->
44:                     val type = if (match.groupValues[2] == "MobileApi") MobileApi::class.java else OperatorApi::class.java
45:                     val path = type.getField(match.groupValues[3]).get(null) as String
46:                     assertTrue(match.groupValues[1] in paths.getValue(path).jsonObject, "$path ${match.groupValues[1]}")
47:                 }
48:             }
49:         }
50:         val ids = paths.values.flatMap { it.jsonObject.values }.map { it.jsonObject.getValue("operationId").jsonPrimitive.content }
51:         assertEquals(ids.size, ids.toSet().size)
52:     }
53: 
54:     @Test
55:     fun schemasPreserveRequiredNullableEnumsAndAllReferencesResolve() {
56:         val doc = document
57:         val schemas = doc.getValue("components").jsonObject.getValue("schemas").jsonObject
58:         val user = schemas.getValue("UserDto").jsonObject
59:         assertTrue(JsonPrimitive("phone") in user.getValue("required").jsonArray)
60:         assertTrue("anyOf" in user.getValue("properties").jsonObject.getValue("phone").jsonObject)
61:         val draft = schemas.getValue("CreateClaimRequest").jsonObject
62:         assertTrue(draft.getValue("required").jsonArray.isEmpty())
63:         val status = schemas.getValue("ClaimDetails").jsonObject.getValue("properties").jsonObject.getValue("status").jsonObject
64:         assertTrue(JsonPrimitive("NEEDS_INFO") in status.getValue("enum").jsonArray)
65:         fun check(element: JsonElement) {
66:             when (element) {
67:                 is JsonObject -> {
68:                     element["\$ref"]?.jsonPrimitive?.content?.let { assertTrue(it.substringAfterLast('/') in schemas, it) }
69:                     element.values.forEach(::check)
70:                 }
71:                 is JsonArray -> element.forEach(::check)
72:                 else -> Unit
73:             }
74:         }
75:         check(doc)
76:     }
77: 
78:     @Test
79:     fun uploadResponsesAndSeparateJwtChannelsAreDocumented() {
80:         val paths = document.getValue("paths").jsonObject
81:         fun operation(path: String, method: String) = paths.getValue(path).jsonObject.getValue(method).jsonObject
82:         val upload = operation(MobileApi.CLAIM_FILES, "post")
83:         assertTrue("multipart/form-data" in upload.getValue("requestBody").jsonObject.getValue("content").jsonObject)
84:         assertTrue("422" in upload.getValue("responses").jsonObject)
85:         assertTrue(operation(MobileApi.LOGIN, "post").getValue("security").jsonArray.isEmpty())
86:         assertTrue("MobileBearer" in operation(MobileApi.CLAIMS, "get").getValue("security").jsonArray[0].jsonObject)
87:         assertTrue("OperatorBearer" in operation(OperatorApi.DASHBOARD, "get").getValue("security").jsonArray[0].jsonObject)
88:         assertFalse("content" in operation(MobileApi.LOGOUT, "post").getValue("responses").jsonObject.getValue("204").jsonObject)
89:     }
90: }
````

## File: server/src/test/kotlin/ru/tinsurance/server/OperatorActionsTest.kt
````kotlin
  1: package ru.tinsurance.server
  2: 
  3: import io.ktor.client.call.*
  4: import io.ktor.client.request.*
  5: import io.ktor.http.*
  6: import kotlinx.coroutines.async
  7: import kotlinx.coroutines.coroutineScope
  8: import kotlinx.serialization.json.jsonPrimitive
  9: import ru.tinsurance.api.*
 10: import ru.tinsurance.api.mobile.UpdateClaimRequest
 11: import ru.tinsurance.api.operator.*
 12: import ru.tinsurance.server.demo.DemoData
 13: import kotlin.random.Random
 14: import kotlin.test.*
 15: 
 16: class OperatorActionsTest {
 17:     private fun flow(autoAssign: Boolean = false, block: suspend ClaimFlow.(Long, List<ClaimFileDto>, AuthResponse, FakeMl) -> Unit) = FakeMl().use { ml ->
 18:         claimFlowTest("analysis.mlUrl" to ml.url, "assignment.defaultMaxActiveClaims" to "100", "assignment.autoAssign" to autoAssign.toString()) {
 19:             val (claim, files) = readyClaim()
 20:             submit(claim.id)
 21:             runWorker()
 22:             val operator = http.loginOperator(DemoData.OPERATOR_1)
 23:             assertEquals(HttpStatusCode.OK, action(operator.accessToken, claim.id, "take").status)
 24:             assertEquals(HttpStatusCode.OK, action(operator.accessToken, claim.id, "start-review").status)
 25:             try { block(claim.id, files, operator, ml) } finally {
 26:                 sql("update claims set status = 'CANCELLED', closed_at = now() where id = ${claim.id} and status in ('ASSIGNED', 'IN_REVIEW', 'NEEDS_INFO')")
 27:             }
 28:         }
 29:     }
 30: 
 31:     private suspend fun ClaimFlow.action(auth: String, id: Long, suffix: String, body: Any? = null, put: Boolean = false) =
 32:         http.request("/api/operator/claims/$id/$suffix") {
 33:             method = if (put) HttpMethod.Put else HttpMethod.Post
 34:             bearerAuth(auth)
 35:             if (body != null) { contentType(ContentType.Application.Json); setBody(body) }
 36:         }
 37: 
 38:     private fun materials(vararg items: RequestedMaterial) = RequestMaterialsRequest("Уточните материалы", items.toList())
 39:     private suspend fun ClaimFlow.send(id: Long) = http.post("/api/mobile/claims/$id/submit") { bearerAuth(token) }
 40: 
 41:     @Test
 42:     fun additionalPhotoMustBeNewAndRejectedAnalysisKeepsRequestOpen() = flow { id, _, operator, ml ->
 43:         val request = materials(RequestedMaterial(documentType = "DAMAGE_PHOTO", comment = "Снимите стекло изнутри"))
 44:         assertEquals(HttpStatusCode.OK, action(operator.accessToken, id, "request-materials", request).status)
 45:         assertEquals("NEEDS_INFO", status(id))
 46:         val requestId = query("select id from info_requests where claim_id = $id and status = 'OPEN'")
 47:         assertEquals(HttpStatusCode.Conflict, send(id).status)
 48:         val file = upload(id, noise(Random.nextInt()))
 49:         ml.respond = { if (it["document_id"]!!.jsonPrimitive.content == file.id.toString()) 422 to FakeMl.badQuality("BLURRY") else 200 to FakeMl.ok("DENT", 0.9) }
 50:         assertEquals(HttpStatusCode.OK, send(id).status)
 51:         assertEquals("OPEN", query("select status from info_requests where id = $requestId"))
 52:         runWorker()
 53:         assertEquals("NEEDS_INFO", status(id))
 54:         assertEquals("OPEN", query("select status from info_requests where id = $requestId"))
 55:         ml.respond = { 200 to FakeMl.ok("DENT", 0.9) }
 56:         upload(id, noise(Random.nextInt()), replaces = file.id)
 57:         assertEquals(HttpStatusCode.OK, send(id).status)
 58:         runWorker()
 59:         assertEquals("QUEUED", status(id))
 60:         assertEquals("FULFILLED", query("select status from info_requests where id = $requestId"))
 61:         assertNull(query("select assigned_operator_id from claims where id = $id"))
 62:     }
 63: 
 64:     @Test
 65:     fun specificReplacementCannotBeSatisfiedByUnrelatedPhoto() = flow { id, files, operator, _ ->
 66:         val request = materials(RequestedMaterial(documentType = "DAMAGE_PHOTO", fileId = files.first().id, comment = "Замените этот снимок"))
 67:         assertEquals(HttpStatusCode.OK, action(operator.accessToken, id, "request-materials", request).status)
 68:         upload(id, noise(Random.nextInt()))
 69:         assertEquals(HttpStatusCode.Conflict, send(id).status)
 70:         upload(id, noise(Random.nextInt()), replaces = files.first().id)
 71:         assertEquals(HttpStatusCode.OK, send(id).status)
 72:         runWorker()
 73:         assertEquals("QUEUED", status(id))
 74:     }
 75: 
 76:     @Test
 77:     fun fieldRequestRequiresClientResponseAndRestrictsOtherFields() = flow { id, _, operator, _ ->
 78:         assertEquals(HttpStatusCode.OK, action(operator.accessToken, id, "request-materials",
 79:             materials(RequestedMaterial(fieldName = "description", comment = "Опишите обстоятельства"))).status)
 80:         assertEquals(HttpStatusCode.Conflict, send(id).status)
 81:         val forbidden = http.patch("/api/mobile/claims/$id") {
 82:             bearerAuth(token); contentType(ContentType.Application.Json); setBody(UpdateClaimRequest(eventLocation = "Другое место"))
 83:         }
 84:         assertEquals(HttpStatusCode.Conflict, forbidden.status)
 85:         val updated = http.patch("/api/mobile/claims/$id") {
 86:             bearerAuth(token); contentType(ContentType.Application.Json); setBody(UpdateClaimRequest(description = "Уточнённые обстоятельства"))
 87:         }
 88:         assertEquals(HttpStatusCode.OK, updated.status)
 89:         assertEquals(HttpStatusCode.OK, send(id).status)
 90:         runWorker()
 91:         assertEquals("QUEUED", status(id))
 92:     }
 93: 
 94:     @Test
 95:     fun resultsKeepHistoryAndCompletionShowsOnlyClientComment() = flow { id, _, operator, _ ->
 96:         assertEquals(HttpStatusCode.Conflict, action(operator.accessToken, id, "complete").status)
 97:         val internal = "Внутренняя заметка эксперта"
 98:         val publicText = "Рассмотрение материалов завершено"
 99:         repeat(2) { index ->
100:             assertEquals(HttpStatusCode.OK, action(operator.accessToken, id, "review-result",
101:                 ReviewResultRequest("$internal $index", publicText), put = true).status)
102:         }
103:         assertEquals("2", query("select count(*) from claim_decisions where claim_id = $id and kind = 'REVIEW_RESULT'"))
104:         assertEquals("1", query("select count(*) from claim_decisions where claim_id = $id and kind = 'REVIEW_RESULT' and is_current"))
105:         val responses = coroutineScope {
106:             val a = async { action(operator.accessToken, id, "complete").status }
107:             val b = async { action(operator.accessToken, id, "complete").status }
108:             listOf(a.await(), b.await())
109:         }
110:         assertEquals(1, responses.count { it == HttpStatusCode.OK })
111:         assertEquals(1, responses.count { it == HttpStatusCode.Conflict })
112:         assertEquals("COMPLETED", status(id))
113:         assertNotNull(query("select closed_at from claims where id = $id"))
114:         val timeline = http.get("/api/mobile/claims/$id/timeline") { bearerAuth(token) }.body<String>()
115:         assertFalse(timeline.contains(internal))
116:         assertTrue(timeline.contains(publicText))
117:     }
118: 
119:     @Test
120:     fun onlyAssigneeCanActAndInvalidRequestsDoNotChangeState() = flow { id, files, operator, _ ->
121:         val other = http.loginOperator(DemoData.OPERATOR_2)
122:         assertEquals(HttpStatusCode.Forbidden, action(other.accessToken, id, "review-result", ReviewResultRequest("Итог", "Готово"), true).status)
123:         assertEquals(HttpStatusCode.Unauthorized, action(token, id, "complete").status)
124:         val invalid = listOf(
125:             RequestMaterialsRequest("", emptyList()),
126:             materials(RequestedMaterial(fieldName = "unknown", comment = "Поле")),
127:             materials(RequestedMaterial(documentType = "DAMAGE_PHOTO", fileId = Long.MAX_VALUE, comment = "Чужое фото")),
128:             materials(RequestedMaterial(documentType = "DAMAGE_PHOTO", minCount = 15, comment = "Слишком много")),
129:             materials(RequestedMaterial(documentType = "DAMAGE_PHOTO", fileId = files[0].id, fieldName = "description", comment = "Оба")),
130:         )
131:         invalid.forEach { assertEquals(HttpStatusCode.BadRequest, action(operator.accessToken, id, "request-materials", it).status) }
132:         assertEquals("IN_REVIEW", status(id))
133:         assertEquals("0", query("select count(*) from info_requests where claim_id = $id"))
134:         assertEquals(HttpStatusCode.BadRequest, action(operator.accessToken, id, "cancel", CancelClaimRequest(" ", "Закрыто")).status)
135:     }
136: 
137:     @Test
138:     fun cancellationClosesRequestAndHidesInternalReason() = flow { id, _, operator, _ ->
139:         action(operator.accessToken, id, "request-materials", materials(RequestedMaterial(fieldName = "description", comment = "Уточните")))
140:         val reason = "Служебная причина закрытия"
141:         assertEquals(HttpStatusCode.OK, action(operator.accessToken, id, "cancel", CancelClaimRequest(reason, "Обращение закрыто без обработки")).status)
142:         assertEquals("CANCELLED", status(id))
143:         assertEquals("CANCELLED", query("select status from info_requests where claim_id = $id"))
144:         assertEquals(reason, query("select reason from claim_status_history where claim_id = $id and to_status = 'CANCELLED'"))
145:         assertEquals(HttpStatusCode.Conflict, action(operator.accessToken, id, "cancel", CancelClaimRequest(reason, "Закрыто")).status)
146:     }
147: 
148:     @Test
149:     fun priorResultCannotCloseNewReviewRound() = flow { id, _, operator, _ ->
150:         action(operator.accessToken, id, "review-result", ReviewResultRequest("Первый итог", "Проверено"), true)
151:         action(operator.accessToken, id, "request-materials", materials(RequestedMaterial(documentType = "DAMAGE_PHOTO", comment = "Ещё фото")))
152:         upload(id, noise(Random.nextInt()))
153:         send(id); runWorker()
154:         action(operator.accessToken, id, "take")
155:         action(operator.accessToken, id, "start-review")
156:         assertEquals(HttpStatusCode.Conflict, action(operator.accessToken, id, "complete").status)
157:     }
158:     @Test
159:     fun adminCanCancelQueuedClaimButOperatorCannot() = flow { id, _, operator, _ ->
160:         assertEquals(HttpStatusCode.OK, action(operator.accessToken, id, "release", ReleaseClaimRequest("Передача")).status)
161:         val request = CancelClaimRequest("Дубликат обращения", "Обращение закрыто: материалы уже рассматриваются")
162:         assertEquals(HttpStatusCode.Forbidden, action(operator.accessToken, id, "cancel", request).status)
163:         val admin = http.loginOperator(DemoData.ADMIN)
164:         assertEquals(HttpStatusCode.OK, action(admin.accessToken, id, "cancel", request).status)
165:         assertEquals("CANCELLED", status(id))
166:     }
167: 
168:     @Test
169:     fun resultRequiresStartedReview() = flow { id, _, operator, _ ->
170:         action(operator.accessToken, id, "release", ReleaseClaimRequest("Вернуть в очередь"))
171:         action(operator.accessToken, id, "take")
172:         assertEquals("ASSIGNED", status(id))
173:         assertEquals(HttpStatusCode.Conflict, action(operator.accessToken, id, "review-result",
174:             ReviewResultRequest("Результат", "Готово"), true).status)
175:         assertEquals(HttpStatusCode.Conflict, action(operator.accessToken, id, "request-materials",
176:             materials(RequestedMaterial(fieldName = "description", comment = "Уточните"))).status)
177:     }
178: 
179:     @Test
180:     fun completedClaimFreesSlotForNextQueuedClaim() = flow(autoAssign = true) { id, _, operator, _ ->
181:         val key = "actions_${System.nanoTime()}"
182:         val email = "$key@test.local"
183:         sql("insert into directions (code, name) values ('$key', 'Изолированная очередь')")
184:         sql("insert into users (role, full_name, email, password_hash, is_active, availability, max_active_claims, created_at) select 'OPERATOR', 'Новый оператор', '$email', password_hash, true, 'ONLINE', 1, now() from users where id = ${operator.user.id}")
185:         val dedicated = http.loginOperator(email)
186:         val opId = dedicated.user.id
187:         sql("insert into operator_directions (operator_id, direction_code) values ($opId, '$key')")
188:         sql("update claims set direction_code = '$key' where id = $id")
189:         val admin = http.loginOperator(DemoData.ADMIN)
190:         assertEquals(HttpStatusCode.OK, action(admin.accessToken, id, "assign", AssignClaimRequest(opId, "Тест освобождения места")).status)
191:         var nextId: Long? = null
192:         try {
193:             val (next, _) = readyClaim()
194:             nextId = next.id
195:             submit(next.id); runWorker()
196:             sql("update claims set direction_code = '$key' where id = ${next.id}")
197:             assertEquals("QUEUED", status(next.id))
198:             action(dedicated.accessToken, id, "review-result", ReviewResultRequest("Проверка окончена", "Готово"), true)
199:             assertEquals(HttpStatusCode.OK, action(dedicated.accessToken, id, "complete").status)
200:             assertEquals("ASSIGNED", status(next.id))
201:             assertEquals(opId.toString(), query("select assigned_operator_id from claims where id = ${next.id}"))
202:         } finally {
203:             sql("update users set availability = 'OFFLINE', max_active_claims = null where id = $opId")
204:             nextId?.let { sql("update claims set status = 'CANCELLED', closed_at = now() where id = $it and status in ('ASSIGNED', 'QUEUED')") }
205:         }
206:     }
207: 
208: }
````

## File: server/src/test/kotlin/ru/tinsurance/server/OperatorApiTest.kt
````kotlin
  1: package ru.tinsurance.server
  2: 
  3: import ru.tinsurance.api.*
  4: import ru.tinsurance.api.mobile.ClaimListItem
  5: import ru.tinsurance.api.operator.*
  6: import io.ktor.client.call.*
  7: import io.ktor.client.request.*
  8: import io.ktor.http.*
  9: import kotlin.test.*
 10: 
 11: class OperatorApiTest {
 12: 
 13:     @Test
 14:     fun queueIsSortedByPriorityAndHidesDrafts() = apiTest { client ->
 15:         val token = client.loginOperator().accessToken
 16:         val page = client.get("/api/operator/queue?status=QUEUED") { bearerAuth(token) }.body<Page<QueueItem>>()
 17: 
 18:         assertTrue(page.items.isNotEmpty())
 19:         assertTrue(page.items.all { it.status == ClaimStatus.QUEUED })
 20:         val priorities = page.items.map { it.priority ?: 0 }
 21:         assertEquals(priorities.sortedDescending(), priorities)
 22:         // первым — сомнительный случай: высокий приоритет, ручная проверка, просрочен SLA
 23:         assertTrue(page.items.first().requiresManualReview)
 24:         assertTrue(page.items.first().isOverdue)
 25: 
 26:         val all = client.get("/api/operator/queue?limit=200") { bearerAuth(token) }.body<Page<QueueItem>>()
 27:         assertTrue(all.items.none { it.status == ClaimStatus.DRAFT })
 28:     }
 29: 
 30:     @Test
 31:     fun queueFilters() = apiTest { client ->
 32:         val token = client.loginOperator().accessToken
 33:         val mine = client.get("/api/operator/queue?assigned=me") { bearerAuth(token) }.body<Page<QueueItem>>()
 34:         assertEquals(listOf(ClaimStatus.IN_REVIEW), mine.items.map { it.status })
 35: 
 36:         val standard = client.get("/api/operator/queue?direction=STANDARD") { bearerAuth(token) }.body<Page<QueueItem>>()
 37:         assertTrue(standard.items.isNotEmpty() && standard.items.all { it.directionCode == "STANDARD" })
 38: 
 39:         // вопрос 39: тип случая, дата создания, назначенный сотрудник
 40:         val accidents = client.get("/api/operator/queue?eventType=CAR_ACCIDENT") { bearerAuth(token) }.body<Page<QueueItem>>()
 41:         assertTrue(accidents.items.isNotEmpty() && accidents.items.all { it.eventType == "CAR_ACCIDENT" })
 42:         val today = java.time.LocalDate.now()
 43:         val recent = client.get("/api/operator/queue?createdFrom=${today.minusDays(1)}&createdTo=$today") { bearerAuth(token) }.body<Page<QueueItem>>()
 44:         assertTrue(recent.items.all { java.time.OffsetDateTime.parse(it.createdAt).toLocalDate() >= today.minusDays(2) })
 45:         val me = client.get("/api/operator/me") { bearerAuth(token) }.body<ru.tinsurance.api.UserDto>()
 46:         val byId = client.get("/api/operator/queue?assignedTo=${me.id}") { bearerAuth(token) }.body<Page<QueueItem>>()
 47:         assertEquals(mine.items.map { it.id }, byId.items.map { it.id })
 48: 
 49:         val search = client.get("/api/operator/queue?search=kasko-2026-000102") { bearerAuth(token) }.body<Page<QueueItem>>()
 50:         assertTrue(search.items.isNotEmpty() && search.items.all { it.policyNumber == "KASKO-2026-000102" })
 51: 
 52:         assertEquals(HttpStatusCode.BadRequest, client.get("/api/operator/queue?assigned=bob") { bearerAuth(token) }.status)
 53:     }
 54: 
 55:     @Test
 56:     fun dateFilterUsesOperatorTimeZoneNotServerOne() = apiTest { client ->
 57:         val token = client.loginOperator().accessToken
 58:         val claim = client.get("/api/operator/queue") { bearerAuth(token) }.body<Page<QueueItem>>().items.first()
 59:         val created = java.time.OffsetDateTime.parse(claim.createdAt).toInstant()
 60:         // пояса с разницей 25 часов: один и тот же момент — всегда разные календарные дни
 61:         val east = java.time.ZoneId.of("Pacific/Kiritimati")
 62:         val west = java.time.ZoneId.of("Pacific/Pago_Pago")
 63:         val day = created.atZone(east).toLocalDate()
 64: 
 65:         suspend fun ids(tz: java.time.ZoneId) =
 66:             client.get("/api/operator/queue?createdFrom=$day&createdTo=$day&tz=${tz.id}&limit=200") { bearerAuth(token) }
 67:                 .body<Page<QueueItem>>().items.map { it.id }
 68:         assertTrue(claim.id in ids(east))
 69:         assertFalse(claim.id in ids(west))
 70:         assertEquals(HttpStatusCode.BadRequest, client.get("/api/operator/queue?tz=Mars/Olympus") { bearerAuth(token) }.status)
 71:     }
 72: 
 73:     @Test
 74:     fun cardShowsOriginalDecisionNextToOperatorCorrection() = apiTest { client ->
 75:         val token = client.loginOperator().accessToken
 76:         val inReview = client.get("/api/operator/queue?assigned=me") { bearerAuth(token) }.body<Page<QueueItem>>().items.single()
 77: 
 78:         val card = client.get("/api/operator/claims/${inReview.id}") { bearerAuth(token) }.body<ClaimCard>()
 79:         val priority = card.decisions.filter { it.kind == DecisionKind.PRIORITY }
 80:         val system = priority.single { it.source == DecisionSource.SYSTEM }
 81:         val operator = priority.single { it.source == DecisionSource.OPERATOR }
 82: 
 83:         assertFalse(system.isCurrent)
 84:         assertTrue(operator.isCurrent)
 85:         assertEquals(DecisionAction.OVERRIDE, operator.action)
 86:         assertEquals(system.id, operator.supersedesId)
 87:         assertEquals("Дмитрий Соколов", operator.createdBy)
 88:         assertEquals(2, card.priority)
 89: 
 90:         // вопросы 34, 35: срок статуса, дополнительные сведения, статус анализа по каждому файлу
 91:         assertNotNull(card.dueAt)
 92:         assertTrue(card.isOverdue)
 93:         assertTrue(card.details["circumstances"] != null)
 94:         assertTrue(card.files.all { it.analysisStatus == AnalysisStatus.NOT_REQUIRED })
 95: 
 96:         assertEquals(ClaimStatus.IN_REVIEW, card.history.last().toStatus)
 97:         assertTrue(card.comments.any { it.visibility == CommentVisibility.INTERNAL })
 98:         assertTrue(card.files.isNotEmpty())
 99:         assertNotNull(card.policy)
100:         assertEquals(listOf("APPLICANT_DRIVER", "OTHER_DRIVER"), card.participants.map { it.role })
101:     }
102: 
103:     @Test
104:     fun draftCardNotAvailableToOperator() = apiTest { client ->
105:         val clientToken = client.loginClient().accessToken
106:         val draft = client.get("/api/mobile/claims") { bearerAuth(clientToken) }
107:             .body<List<ClaimListItem>>()
108:             .first { it.status == ClaimStatus.DRAFT }
109: 
110:         val token = client.loginOperator().accessToken
111:         assertEquals(HttpStatusCode.NotFound, client.get("/api/operator/claims/${draft.id}") { bearerAuth(token) }.status)
112:     }
113: }
````

## File: server/src/test/kotlin/ru/tinsurance/server/OperatorDecisionsTest.kt
````kotlin
  1: package ru.tinsurance.server
  2: 
  3: import io.ktor.client.*
  4: import io.ktor.client.call.*
  5: import io.ktor.client.request.*
  6: import io.ktor.client.statement.*
  7: import io.ktor.http.*
  8: import kotlinx.serialization.json.JsonObject
  9: import kotlinx.serialization.json.jsonPrimitive
 10: import ru.tinsurance.api.*
 11: import ru.tinsurance.api.operator.*
 12: import ru.tinsurance.server.demo.DemoData
 13: import kotlin.test.*
 14: 
 15: /** Шаг 4: оператор подтверждает или исправляет решения системы (AC-04). */
 16: class OperatorDecisionsTest {
 17: 
 18:     /** Обращение прошло анализ (вмятина, 90%) и стоит в очереди STANDARD с приоритетом 1. */
 19:     private fun decisionsTest(block: suspend ClaimFlow.(claimId: Long) -> Unit) = FakeMl().use { ml ->
 20:         claimFlowTest("analysis.mlUrl" to ml.url) {
 21:             val (claim, _) = readyClaim()
 22:             submit(claim.id)
 23:             runWorker()
 24:             assertEquals("QUEUED", status(claim.id))
 25:             block(claim.id)
 26:         }
 27:     }
 28: 
 29:     /** Обращение берёт Мария: на демо-обращение Дмитрия опираются другие тесты. */
 30:     private suspend fun ClaimFlow.take(operator: AuthResponse, claimId: Long) {
 31:         val response = http.post(OperatorApi.CLAIM_TAKE.path("id" to claimId)) { bearerAuth(operator.accessToken) }
 32:         assertEquals(HttpStatusCode.OK, response.status, response.bodyAsText())
 33:     }
 34: 
 35:     private suspend fun HttpClient.card(token: String, claimId: Long) =
 36:         get(OperatorApi.CLAIM.path("id" to claimId)) { bearerAuth(token) }.body<ClaimCard>()
 37: 
 38:     private suspend fun HttpClient.confirm(token: String, claimId: Long, kind: DecisionKind) =
 39:         post(OperatorApi.CLAIM_DECISION_CONFIRM.path("id" to claimId)) {
 40:             bearerAuth(token); contentType(ContentType.Application.Json); setBody(ConfirmDecisionRequest(kind))
 41:         }
 42: 
 43:     private suspend fun HttpClient.override(token: String, claimId: Long, request: OverrideDecisionRequest) =
 44:         post(OperatorApi.CLAIM_DECISION_OVERRIDE.path("id" to claimId)) {
 45:             bearerAuth(token); contentType(ContentType.Application.Json); setBody(request)
 46:         }
 47: 
 48:     private fun ClaimCard.current(kind: DecisionKind) = decisions.single { it.kind == kind && it.isCurrent }
 49: 
 50:     @Test
 51:     fun assignedOperatorConfirmsSystemDecision() = decisionsTest { claimId ->
 52:         val operator = http.loginOperator(DemoData.OPERATOR_1)
 53:         take(operator, claimId)
 54: 
 55:         val response = http.confirm(operator.accessToken, claimId, DecisionKind.DAMAGE)
 56:         assertEquals(HttpStatusCode.OK, response.status)
 57:         val card = response.body<ClaimCard>()
 58:         val confirmed = card.current(DecisionKind.DAMAGE)
 59:         val original = card.decisions.single { it.id == confirmed.supersedesId }
 60:         assertEquals(DecisionAction.CONFIRM, confirmed.action)
 61:         assertEquals(DecisionSource.OPERATOR, confirmed.source)
 62:         assertEquals(original.value, confirmed.value)
 63:         assertEquals("Мария Иванова", confirmed.createdBy)
 64:         assertEquals(DecisionSource.SYSTEM, original.source)
 65:         assertFalse(original.isCurrent)
 66: 
 67:         assertEquals(HttpStatusCode.Conflict, http.confirm(operator.accessToken, claimId, DecisionKind.DAMAGE).status)
 68:     }
 69: 
 70:     @Test
 71:     fun overrideNeedsReasonAndKeepsOriginalDecision() = decisionsTest { claimId ->
 72:         val operator = http.loginOperator(DemoData.OPERATOR_1)
 73:         take(operator, claimId)
 74:         val token = operator.accessToken
 75: 
 76:         fun routing(direction: String?, reason: String) = OverrideDecisionRequest(DecisionKind.ROUTING, reason, direction = direction)
 77:         assertEquals(HttpStatusCode.BadRequest, http.override(token, claimId, routing("MANUAL_REVIEW", "  ")).status)
 78:         assertEquals(HttpStatusCode.BadRequest, http.override(token, claimId, routing("STANDARD", "Без изменений")).status)
 79:         assertEquals(HttpStatusCode.BadRequest, http.override(token, claimId, routing("UNKNOWN", "Опечатка")).status)
 80:         assertEquals(HttpStatusCode.BadRequest, http.override(token, claimId, routing(null, "Без направления")).status)
 81:         val badPriority = OverrideDecisionRequest(DecisionKind.PRIORITY, "Срочно", priority = 5)
 82:         assertEquals(HttpStatusCode.BadRequest, http.override(token, claimId, badPriority).status)
 83: 
 84:         val reason = "На фото повреждены две детали — нужна проверка эксперта"
 85:         val response = http.override(token, claimId, routing("MANUAL_REVIEW", reason))
 86:         assertEquals(HttpStatusCode.OK, response.status, response.bodyAsText())
 87:         val card = response.body<ClaimCard>()
 88:         assertEquals("MANUAL_REVIEW", card.directionCode)
 89:         assertTrue(card.requiresManualReview)
 90:         val overridden = card.current(DecisionKind.ROUTING)
 91:         assertEquals(DecisionAction.OVERRIDE, overridden.action)
 92:         assertEquals(reason, overridden.reason)
 93:         assertEquals("MANUAL_REVIEW", (overridden.value as JsonObject)["direction"]!!.jsonPrimitive.content)
 94:         val original = card.decisions.single { it.id == overridden.supersedesId }
 95:         assertEquals(DecisionAction.SET, original.action)
 96:         assertEquals("STANDARD", (original.value as JsonObject)["direction"]!!.jsonPrimitive.content)
 97: 
 98:         assertEquals(reason, query("select comment from audit_log where claim_id = $claimId and action = 'DECISION_OVERRIDE'"))
 99:         assertEquals("STANDARD", query(
100:             "select old_value ->> 'direction' from audit_log where claim_id = $claimId and action = 'DECISION_OVERRIDE'"
101:         ))
102:     }
103: 
104:     @Test
105:     fun onlyAssignedOperatorChangesDecisions() = decisionsTest { claimId ->
106:         val assigned = http.loginOperator(DemoData.OPERATOR_1)
107:         val other = http.loginOperator(DemoData.OPERATOR_2)
108:         val priority = OverrideDecisionRequest(DecisionKind.PRIORITY, "Клиент в больнице", priority = 3)
109: 
110:         // в очереди обращение ещё никому не назначено
111:         assertEquals(HttpStatusCode.Forbidden, http.override(assigned.accessToken, claimId, priority).status)
112: 
113:         take(assigned, claimId)
114:         assertEquals(HttpStatusCode.Forbidden, http.override(other.accessToken, claimId, priority).status)
115:         assertEquals(HttpStatusCode.Forbidden, http.confirm(other.accessToken, claimId, DecisionKind.DAMAGE).status)
116:         assertEquals(HttpStatusCode.BadRequest, http.confirm(assigned.accessToken, claimId, DecisionKind.COMPLETENESS).status)
117:         assertEquals(1, http.card(assigned.accessToken, claimId).priority)
118:     }
119: 
120:     @Test
121:     fun adminChangesPriorityOfQueuedClaim() = decisionsTest { claimId ->
122:         val admin = http.loginOperator(DemoData.ADMIN)
123:         val response = http.override(admin.accessToken, claimId, OverrideDecisionRequest(DecisionKind.PRIORITY, "Жалоба клиента", priority = 3))
124:         assertEquals(HttpStatusCode.OK, response.status, response.bodyAsText())
125: 
126:         val number = response.body<ClaimCard>().claimNumber
127:         val queue = http.get(OperatorApi.QUEUE) { bearerAuth(admin.accessToken); parameter("search", number) }.body<Page<QueueItem>>()
128:         assertEquals(3, queue.items.single().priority)
129:         assertEquals("Администратор", http.card(admin.accessToken, claimId).current(DecisionKind.PRIORITY).createdBy)
130:     }
131: 
132:     @Test
133:     fun directionsAreListedForTheOverrideForm() = apiTest { http ->
134:         val token = http.loginOperator().accessToken
135:         val directions = http.get(OperatorApi.DIRECTIONS) { bearerAuth(token) }.body<List<DirectionDto>>()
136:         assertTrue(directions.map { it.code }.containsAll(listOf("STANDARD", "MANUAL_REVIEW")))
137:     }
138: 
139:     @Test
140:     fun staleSessionsAreDeletedByMaintenance() = claimFlowTest {
141:         sql(
142:             """
143:             insert into auth_sessions (user_id, client_type, refresh_token_hash, created_at, last_used_at, expires_at)
144:             values ($userId, 'WEB', 'stale-session', now() - interval '100 days', now() - interval '100 days', now() - interval '40 days')
145:             """.trimIndent()
146:         )
147:         worker.maintenance()
148:         assertNull(query("select id from auth_sessions where refresh_token_hash = 'stale-session'"))
149:         assertNotNull(query("select id from auth_sessions where user_id = $userId and revoked_at is null and expires_at > now()"))
150:     }
151: }
````

## File: server/src/test/kotlin/ru/tinsurance/server/SchemaTest.kt
````kotlin
  1: package ru.tinsurance.server
  2: 
  3: import io.ktor.server.testing.*
  4: import java.sql.Connection
  5: import java.sql.SQLException
  6: import kotlin.test.*
  7: 
  8: /** Проверки, которые схема БД гарантирует сама, независимо от кода сервиса. */
  9: class SchemaTest {
 10: 
 11:     @BeforeTest
 12:     fun migrate() = testApplication {
 13:         environment { config = TestDatabase.config() }
 14:         application { module() }
 15:         startApplication()
 16:     }
 17: 
 18:     private fun <T> db(block: Connection.() -> T): T = TestDatabase.connection().use { conn ->
 19:         conn.autoCommit = false
 20:         try {
 21:             conn.block()
 22:         } finally {
 23:             conn.rollback() // каждый тест оставляет БД чистой
 24:         }
 25:     }
 26: 
 27:     private fun Connection.queryLong(sql: String): Long =
 28:         createStatement().use { st -> st.executeQuery(sql).use { rs -> rs.next(); rs.getLong(1) } }
 29: 
 30:     private fun Connection.newDraftClaim(): Long {
 31:         val client = queryLong(
 32:             "insert into users(role, full_name, phone, password_hash) " +
 33:                 "values ('CLIENT', 'Тест', '+7${System.nanoTime()}', 'x') returning id"
 34:         )
 35:         return queryLong("insert into claims(client_id) values ($client) returning id")
 36:     }
 37: 
 38:     private fun assertRejected(message: String, block: () -> Unit) {
 39:         val error = assertFailsWith<SQLException> { block() }
 40:         assertTrue(error.message.orEmpty().contains(message), "Unexpected error: ${error.message}")
 41:     }
 42: 
 43:     @Test
 44:     fun referenceDataLoaded() = db {
 45:         assertEquals(9, queryLong("select count(*) from claim_statuses"))
 46:         assertTrue(queryLong("select count(*) from status_transitions") > 0)
 47:         assertTrue(queryLong("select count(*) from required_documents") > 0)
 48:     }
 49: 
 50:     @Test
 51:     fun claimNumberGenerated() = db {
 52:         val id = newDraftClaim()
 53:         val number = createStatement().use { st ->
 54:             st.executeQuery("select claim_number from claims where id = $id").use { rs -> rs.next(); rs.getString(1) }
 55:         }
 56:         assertTrue(number.matches(Regex("TS-\\d{7}")), number)
 57:     }
 58: 
 59:     @Test
 60:     fun illegalTransitionRejected() = db {
 61:         val id = newDraftClaim()
 62:         assertRejected("Недопустимый переход") {
 63:             createStatement().use { it.executeUpdate("update claims set status = 'QUEUED' where id = $id") }
 64:         }
 65:     }
 66: 
 67:     @Test
 68:     fun cannotSubmitWithoutRequiredFields() = db {
 69:         val id = newDraftClaim()
 70:         assertRejected("claims_required_fields_chk") {
 71:             createStatement().use { it.executeUpdate("update claims set status = 'SUBMITTED' where id = $id") }
 72:         }
 73:     }
 74: 
 75:     @Test
 76:     fun clientCannotPerformSystemTransition() = db {
 77:         val id = newDraftClaim()
 78:         val clientId = queryLong("select client_id from claims where id = $id")
 79:         assertRejected("Актор CLIENT не может") {
 80:             createStatement().use {
 81:                 it.executeUpdate(
 82:                     "insert into claim_status_history(claim_id, from_status, to_status, actor_type, actor_id) " +
 83:                         "values ($id, 'SUBMITTED', 'IN_ANALYSIS', 'CLIENT', $clientId)"
 84:                 )
 85:             }
 86:         }
 87:     }
 88: 
 89:     @Test
 90:     fun operatorOverrideKeepsOriginalAndRequiresReason() = db {
 91:         val id = newDraftClaim()
 92:         val operator = queryLong(
 93:             "insert into users(role, full_name, email, password_hash) " +
 94:                 "values ('OPERATOR', 'Оператор', 'o-${System.nanoTime()}@test', 'x') returning id"
 95:         )
 96:         val systemDecision = queryLong(
 97:             "insert into claim_decisions(claim_id, kind, source, value, confidence) " +
 98:                 "values ($id, 'ROUTING', 'SYSTEM', '{\"direction\":\"STANDARD\"}', 0.55) returning id"
 99:         )
100: 
101:         // без причины исправление не принимается
102:         createStatement().execute("savepoint s")
103:         assertRejected("claim_decisions_action_chk") {
104:             createStatement().use {
105:                 it.executeUpdate(
106:                     "insert into claim_decisions(claim_id, kind, source, action, value, supersedes_id, created_by, is_current) " +
107:                         "values ($id, 'ROUTING', 'OPERATOR', 'OVERRIDE', '{}', $systemDecision, $operator, false)"
108:                 )
109:             }
110:         }
111:         createStatement().execute("rollback to savepoint s")
112: 
113:         createStatement().use {
114:             it.executeUpdate("update claim_decisions set is_current = false where id = $systemDecision")
115:             it.executeUpdate(
116:                 "insert into claim_decisions(claim_id, kind, source, action, value, reason, supersedes_id, created_by) " +
117:                     "values ($id, 'ROUTING', 'OPERATOR', 'OVERRIDE', '{\"direction\":\"MANUAL_REVIEW\"}', " +
118:                     "'Два участника', $systemDecision, $operator)"
119:             )
120:         }
121:         assertEquals(2, queryLong("select count(*) from claim_decisions where claim_id = $id"))
122:         assertEquals(1, queryLong("select count(*) from claim_decisions where claim_id = $id and is_current"))
123:     }
124: 
125:     @Test
126:     fun clientMustHavePhoneAndStaffMustHaveEmail() = db {
127:         createStatement().execute("savepoint s")
128:         assertRejected("users_login_by_role_chk") {
129:             createStatement().use {
130:                 it.executeUpdate("insert into users(role, full_name, email, password_hash) values ('CLIENT', 'Без телефона', 'x@test', 'x')")
131:             }
132:         }
133:         createStatement().execute("rollback to savepoint s")
134:         assertRejected("users_login_by_role_chk") {
135:             createStatement().use {
136:                 it.executeUpdate("insert into users(role, full_name, phone, password_hash) values ('OPERATOR', 'Без почты', '+70000000000', 'x')")
137:             }
138:         }
139:     }
140: 
141:     @Test
142:     fun onlyOneOpenInfoRequestPerClaim() = db {
143:         val id = newDraftClaim()
144:         createStatement().use {
145:             it.executeUpdate("insert into info_requests(claim_id, source, message) values ($id, 'SYSTEM', 'Загрузите СТС')")
146:         }
147:         assertRejected("info_requests_one_open_uq") {
148:             createStatement().use {
149:                 it.executeUpdate("insert into info_requests(claim_id, source, message) values ($id, 'SYSTEM', 'Ещё запрос')")
150:             }
151:         }
152:     }
153: 
154:     @Test
155:     fun clientListShowsRequiredAction() = db {
156:         val id = newDraftClaim()
157:         val request = queryLong(
158:             "insert into info_requests(claim_id, source, message) values ($id, 'SYSTEM', 'Загрузите СТС') returning id"
159:         )
160:         createStatement().use {
161:             it.executeUpdate(
162:                 "insert into info_request_items(request_id, document_type) values ($request, 'VEHICLE_REGISTRATION')"
163:             )
164:         }
165:         assertEquals(1, queryLong("select count(*) from client_claim_list where id = $id and action_required"))
166:         // черновик в веб-очередь оператора не попадает
167:         assertEquals(0, queryLong("select count(*) from operator_claim_list where id = $id"))
168:     }
169: }
````

## File: server/src/test/kotlin/ru/tinsurance/server/SecurityTest.kt
````kotlin
  1: package ru.tinsurance.server
  2: 
  3: import ru.tinsurance.api.*
  4: import ru.tinsurance.api.mobile.*
  5: import ru.tinsurance.api.operator.*
  6: import ru.tinsurance.server.demo.DemoData
  7: import io.ktor.client.call.*
  8: import io.ktor.client.request.*
  9: import io.ktor.client.statement.*
 10: import io.ktor.http.*
 11: import io.ktor.server.response.*
 12: import io.ktor.server.routing.*
 13: import io.ktor.server.testing.*
 14: import org.jetbrains.exposed.v1.jdbc.transactions.transaction
 15: import java.io.File
 16: import java.time.OffsetDateTime
 17: import kotlin.test.*
 18: 
 19: /** Регрессионные тесты по итогам проверки безопасности (пункты 1–5 и 7). */
 20: class SecurityTest {
 21: 
 22:     private fun startFails(config: io.ktor.server.config.MapApplicationConfig): Throwable =
 23:         assertFails {
 24:             testApplication {
 25:                 environment { this.config = config }
 26:                 application { module() }
 27:                 startApplication()
 28:             }
 29:         }
 30: 
 31:     // ---------------------------------------------------------------- 1. секреты по умолчанию
 32: 
 33:     @Test
 34:     fun prodWithoutJwtSecretDoesNotStart() {
 35:         val e = startFails(TestDatabase.config("app.mode" to "prod", "demo.seed" to "false", without = setOf("jwt.secret")))
 36:         assertTrue(generateSequence(e) { it.cause }.any { it.message.orEmpty().contains("JWT_SECRET") }, e.toString())
 37:     }
 38: 
 39:     @Test
 40:     fun prodDemoDataRequiresOwnStrongPassword() {
 41:         val noPassword = startFails(TestDatabase.config("app.mode" to "prod"))
 42:         assertTrue(generateSequence(noPassword) { it.cause }.any { it.message.orEmpty().contains("DEMO_PASSWORD") })
 43:         val devPassword = startFails(TestDatabase.config("app.mode" to "prod", "demo.password" to DemoData.DEV_DEMO_PASSWORD))
 44:         assertTrue(generateSequence(devPassword) { it.cause }.any { it.message.orEmpty().contains("DEMO_PASSWORD") })
 45:     }
 46: 
 47:     @Test
 48:     fun devWithoutSecretUsesRandomOne() = apiTest(TestDatabase.config(without = setOf("jwt.secret"))) { http ->
 49:         val token = http.loginClient().accessToken
 50:         assertEquals(HttpStatusCode.OK, http.get("/api/mobile/me") { bearerAuth(token) }.status)
 51:     }
 52: 
 53:     @Test
 54:     fun realYamlConfigIsWellFormed() {
 55:         // тесты задают конфиг в коде — этот проверяет сам application.yaml (модуль в ktor.application, пустые значения по умолчанию)
 56:         val config = io.ktor.server.config.ApplicationConfig("application.yaml")
 57:         assertEquals(listOf("ru.tinsurance.server.ApplicationKt.module"), config.property("ktor.application.modules").getList())
 58:         listOf("app.mode", "jwt.secret", "demo.seed", "demo.password").forEach { key ->
 59:             assertNotNull(config.propertyOrNull(key), "нет ключа $key")
 60:         }
 61:         if (System.getenv("JWT_SECRET") == null) assertEquals("", config.property("jwt.secret").getString())
 62:     }
 63: 
 64:     // ---------------------------------------------------------------- 2. база не открыта в сеть
 65: 
 66:     @Test
 67:     fun databasePortBoundToLocalhostOnly() {
 68:         val compose = File("../docker-compose.yml").readText()
 69:         assertTrue(compose.contains("\"127.0.0.1:\${POSTGRES_HOST_PORT:-5432}:5432\""), "Порт Postgres должен быть привязан к 127.0.0.1")
 70:         assertFalse(Regex("""-\s*"5432:5432"""").containsMatchIn(compose))
 71:     }
 72: 
 73:     // ---------------------------------------------------------------- 3. перебор паролей
 74: 
 75:     @Test
 76:     fun loginLockedAfterRepeatedFailures_evenWithCorrectPassword() = apiTest { http ->
 77:         suspend fun login(password: String) = http.post("/api/mobile/auth/login") {
 78:             contentType(ContentType.Application.Json)
 79:             setBody(MobileLoginRequest(DemoData.CLIENT_OLEG, password, DeviceInfo("brute", DevicePlatform.ANDROID)))
 80:         }
 81:         repeat(5) { assertEquals(HttpStatusCode.Unauthorized, login("wrong-$it").status) }
 82: 
 83:         val locked = login(DemoData.DEV_DEMO_PASSWORD)
 84:         assertEquals(HttpStatusCode.TooManyRequests, locked.status)
 85:         assertEquals("TOO_MANY_ATTEMPTS", locked.body<ErrorResponse>().error)
 86:         assertNotNull(locked.headers[HttpHeaders.RetryAfter])
 87:         // другой логин не заблокирован
 88:         assertEquals(HttpStatusCode.OK, http.post("/api/mobile/auth/login") {
 89:             contentType(ContentType.Application.Json)
 90:             setBody(MobileLoginRequest(DemoData.CLIENT_ANNA, DemoData.DEV_DEMO_PASSWORD, DeviceInfo("ok", DevicePlatform.ANDROID)))
 91:         }.status)
 92:     }
 93: 
 94:     @Test
 95:     fun authEndpointsRateLimitedPerAddress() = apiTest(TestDatabase.config("security.authRequestsPerMinute" to "3")) { http ->
 96:         val statuses = (1..4).map { i ->
 97:             http.post("/api/operator/auth/login") {
 98:                 contentType(ContentType.Application.Json)
 99:                 setBody(OperatorLoginRequest("nobody$i@tstrah.test", "x"))
100:             }.status
101:         }
102:         assertEquals(listOf(HttpStatusCode.Unauthorized, HttpStatusCode.Unauthorized, HttpStatusCode.Unauthorized, HttpStatusCode.TooManyRequests), statuses)
103:     }
104: 
105:     // ---------------------------------------------------------------- 4. ошибки без внутренностей
106: 
107:     @Test
108:     fun databaseErrorsDoNotLeakSchema() = apiTest(extra = {
109:         routing { get("/test/db-error") { transaction { exec("insert into claims(client_id) values (-1)") }; call.respondText("unreachable") } }
110:     }) { http ->
111:         val response = http.get("/test/db-error")
112:         assertEquals(HttpStatusCode.BadRequest, response.status)
113:         val body = response.bodyAsText()
114:         assertTrue("INVALID_REFERENCE" in body)
115:         listOf("claims", "constraint", "violates", "fkey").forEach { assertFalse(it in body, "В ответе есть «$it»: $body") }
116:     }
117: 
118:     @Test
119:     fun prodHidesJsonParsingDetails() = apiTest(TestDatabase.config("app.mode" to "prod", "demo.password" to "long-prod-demo-password")) { http ->
120:         val response = http.post("/api/mobile/auth/login") { contentType(ContentType.Application.Json); setBody("""{"phone": 1""") }
121:         assertEquals(HttpStatusCode.BadRequest, response.status)
122:         val message = response.body<ErrorResponse>().message.orEmpty()
123:         assertFalse("kotlinx" in message || "ru.tinsurance" in message || "Exception" in message, message)
124:     }
125: 
126:     // ---------------------------------------------------------------- 5. внутренняя причина не уходит клиенту
127: 
128:     @Test
129:     fun internalReasonNotShownInClientTimeline() = apiTest { http ->
130:         val auth = http.loginClient(DemoData.CLIENT_OLEG, installationId = "security-oleg")
131:         val inReview = http.get("/api/mobile/claims") { bearerAuth(auth.accessToken) }.body<List<ClaimListItem>>()
132:             .single { it.status == ClaimStatus.IN_REVIEW }
133:         TestDatabase.connection().use { c ->
134:             c.createStatement().use {
135:                 it.execute(
136:                     "insert into claim_status_history(claim_id, from_status, to_status, actor_type, actor_id, reason, client_comment, visible_to_client) " +
137:                         "select ${inReview.id}, 'IN_REVIEW', 'IN_REVIEW', 'SYSTEM', null, 'Подозрение на повторное обращение (служебное)', null, true " +
138:                         "where false"  // переходы IN_REVIEW → IN_REVIEW нет; проверяем на существующей истории ниже
139:                 )
140:                 it.execute("update claim_status_history set reason = 'Служебная пометка оператора' where claim_id = ${inReview.id} and to_status = 'IN_REVIEW'")
141:             }
142:         }
143:         val timeline = http.get("/api/mobile/claims/${inReview.id}/timeline") { bearerAuth(auth.accessToken) }.body<List<TimelineEvent>>()
144:         assertTrue(timeline.none { it.comment.orEmpty().contains("Служебная") }, timeline.toString())
145:     }
146: 
147:     // ---------------------------------------------------------------- 7. размеры запроса и полей
148: 
149:     @Test
150:     fun oversizedBodyAndFieldsRejected() = apiTest { http ->
151:         val auth = http.loginClient(DemoData.CLIENT_ANNA, installationId = "security-anna")
152:         val huge = http.post("/api/mobile/claims") {
153:             bearerAuth(auth.accessToken); contentType(ContentType.Application.Json)
154:             setBody("""{"description": "${"x".repeat(300 * 1024)}"}""")
155:         }
156:         assertEquals(HttpStatusCode.PayloadTooLarge, huge.status)
157: 
158:         val longField = http.post("/api/mobile/claims") {
159:             bearerAuth(auth.accessToken); contentType(ContentType.Application.Json)
160:             setBody(CreateClaimRequest(description = "x".repeat(4001)))
161:         }
162:         assertEquals(HttpStatusCode.BadRequest, longField.status)
163: 
164:         val tooManyParticipants = http.post("/api/mobile/claims") {
165:             bearerAuth(auth.accessToken); contentType(ContentType.Application.Json)
166:             setBody(CreateClaimRequest(eventType = "CAR_ACCIDENT", eventAt = OffsetDateTime.now().minusDays(1).toString(),
167:                 participants = List(21) { ParticipantInput("WITNESS", "Свидетель $it") }))
168:         }
169:         assertEquals(HttpStatusCode.BadRequest, tooManyParticipants.status)
170:     }
171: }
````

## File: server/src/test/kotlin/ru/tinsurance/server/SubmitTest.kt
````kotlin
  1: package ru.tinsurance.server
  2: 
  3: import ru.tinsurance.api.*
  4: import ru.tinsurance.api.mobile.*
  5: import ru.tinsurance.api.operator.*
  6: import ru.tinsurance.server.demo.DemoData
  7: import io.ktor.client.*
  8: import io.ktor.client.call.*
  9: import io.ktor.client.request.*
 10: import io.ktor.client.statement.*
 11: import io.ktor.http.*
 12: import java.time.OffsetDateTime
 13: import kotlin.test.*
 14: 
 15: /** Шаг 1 плана: отправка с проверкой комплектности (CHECK-002). Клиент — Олег, чтобы не мешать другим тестам. */
 16: class SubmitTest {
 17: 
 18:     private class Session(val client: HttpClient, val token: String, val userId: Long, val policyId: Long)
 19: 
 20:     private suspend fun HttpClient.session(): Session {
 21:         val auth = loginClient(DemoData.CLIENT_OLEG, installationId = "submit-test")
 22:         val policy = get("/api/mobile/policies") { bearerAuth(auth.accessToken) }.body<List<PolicyDto>>().first()
 23:         return Session(this, auth.accessToken, auth.user.id, policy.id)
 24:     }
 25: 
 26:     private suspend fun Session.draft(request: CreateClaimRequest): ClaimDetails =
 27:         client.post("/api/mobile/claims") {
 28:             bearerAuth(token); contentType(ContentType.Application.Json); setBody(request)
 29:         }.body()
 30: 
 31:     private suspend fun Session.fullDraft(eventType: String = "CAR_GLASS") = draft(
 32:         CreateClaimRequest(
 33:             policyId = policyId,
 34:             eventType = eventType,
 35:             eventAt = OffsetDateTime.now().minusDays(1).toString(),
 36:             eventLocation = "Новосибирск, ул. Гоголя, 1",
 37:             description = "Трещина на лобовом стекле",
 38:         )
 39:     )
 40: 
 41:     private suspend fun Session.submit(id: Long): HttpResponse = client.post("/api/mobile/claims/$id/submit") { bearerAuth(token) }
 42: 
 43:     private suspend fun Session.timeline(id: Long) =
 44:         client.get("/api/mobile/claims/$id/timeline") { bearerAuth(token) }.body<List<TimelineEvent>>().map { it.status }
 45: 
 46:     /** Принятый файл напрямую в БД — загрузку файлов делает шаг 2. */
 47:     private fun Session.acceptedFile(claimId: Long, documentType: String, count: Int = 1) = repeat(count) {
 48:         TestDatabase.connection().use { c ->
 49:             c.prepareStatement(
 50:                 "insert into claim_files(claim_id, document_type, storage_key, original_name, mime_type, size_bytes, sha256, status, uploaded_by) " +
 51:                     "values (?, ?, ?, 'f.jpg', 'image/jpeg', 1000, ?, 'ACCEPTED', ?)"
 52:             ).use { st ->
 53:                 val key = "test/${System.nanoTime()}"
 54:                 st.setLong(1, claimId); st.setString(2, documentType); st.setString(3, key); st.setString(4, key); st.setLong(5, userId)
 55:                 st.executeUpdate()
 56:             }
 57:         }
 58:     }
 59: 
 60:     private fun queryLong(sql: String): Long = TestDatabase.connection().use { c ->
 61:         c.createStatement().use { st -> st.executeQuery(sql).use { rs -> rs.next(); rs.getLong(1) } }
 62:     }
 63: 
 64:     @Test
 65:     fun draftWithoutCoreFieldsStaysDraft() = apiTest { http ->
 66:         val s = http.session()
 67:         val claim = s.draft(CreateClaimRequest(description = "Только описание"))
 68: 
 69:         val response = s.submit(claim.id)
 70:         assertEquals(HttpStatusCode.BadRequest, response.status)
 71:         val error = response.body<ErrorResponse>()
 72:         assertEquals("INCOMPLETE_DRAFT", error.error)
 73:         assertTrue(error.message!!.contains("Полис"))
 74:         assertEquals(listOf(ClaimStatus.DRAFT), s.timeline(claim.id))
 75:     }
 76: 
 77:     @Test
 78:     fun incompleteMaterialsDetectedBeforeProcessing() = apiTest { http ->
 79:         val s = http.session()
 80:         val claim = s.draft(
 81:             CreateClaimRequest(policyId = s.policyId, eventType = "CAR_GLASS", eventAt = OffsetDateTime.now().minusDays(1).toString())
 82:         )
 83:         s.acceptedFile(claim.id, "DAMAGE_PHOTO", 1)
 84: 
 85:         // чек-лист до отправки совпадает с тем, что найдёт отправка
 86:         val check = http.get("/api/mobile/claims/${claim.id}/completeness") { bearerAuth(s.token) }.body<CompletenessDto>()
 87:         assertFalse(check.complete)
 88:         assertEquals(listOf("eventLocation", "description"), check.missingFields.map { it.field })
 89:         assertEquals(listOf(MissingDocumentDto("DAMAGE_PHOTO", "Фото повреждений", 2, 1)), check.missingDocuments)
 90: 
 91:         val response = s.submit(claim.id)
 92:         assertEquals(HttpStatusCode.OK, response.status)
 93:         val result = response.body<ClaimDetails>()
 94:         assertEquals(ClaimStatus.NEEDS_INFO, result.status)
 95: 
 96:         val request = result.openInfoRequest!!
 97:         assertEquals(
 98:             listOf(Triple("DAMAGE_PHOTO", 1, MaterialIssue.MISSING)),
 99:             request.items.filter { it.documentType != null }.map { Triple(it.documentType, it.minCount, it.issue) },
100:         )
101:         assertEquals(listOf("eventLocation", "description"), request.items.mapNotNull { it.fieldName })
102: 
103:         // основная обработка не началась
104:         assertEquals(listOf(ClaimStatus.DRAFT, ClaimStatus.SUBMITTED, ClaimStatus.NEEDS_INFO), s.timeline(claim.id))
105:         assertEquals(0, queryLong("select count(*) from claim_status_history where claim_id = ${claim.id} and to_status = 'IN_ANALYSIS'"))
106: 
107:         val list = http.get("/api/mobile/claims") { bearerAuth(s.token) }.body<List<ClaimListItem>>()
108:         assertTrue(list.single { it.id == claim.id }.actionRequired)
109:     }
110: 
111:     @Test
112:     fun resubmitAfterAddingMaterialsGoesToAnalysis() = apiTest { http ->
113:         val s = http.session()
114:         val claim = s.draft(
115:             CreateClaimRequest(policyId = s.policyId, eventType = "CAR_GLASS", eventAt = OffsetDateTime.now().minusDays(1).toString())
116:         )
117:         assertEquals(ClaimStatus.NEEDS_INFO, s.submit(claim.id).body<ClaimDetails>().status)
118:         val firstSubmittedAt = queryLong("select extract(epoch from submitted_at)::bigint from claims where id = ${claim.id}")
119: 
120:         // повторная отправка, когда не хватает по-прежнему: старый запрос отменён, новый открыт
121:         s.acceptedFile(claim.id, "DAMAGE_PHOTO", 2)
122:         assertEquals(ClaimStatus.NEEDS_INFO, s.submit(claim.id).body<ClaimDetails>().status)
123:         assertEquals(1, queryLong("select count(*) from info_requests where claim_id = ${claim.id} and status = 'CANCELLED'"))
124:         assertEquals(1, queryLong("select count(*) from info_requests where claim_id = ${claim.id} and status = 'OPEN'"))
125: 
126:         // дозаполнили поля и документы
127:         val patched = http.patch("/api/mobile/claims/${claim.id}") {
128:             bearerAuth(s.token); contentType(ContentType.Application.Json)
129:             setBody(UpdateClaimRequest(eventLocation = "Трасса Р-254", description = "Скол от камня"))
130:         }
131:         assertEquals(HttpStatusCode.OK, patched.status)
132: 
133:         val done = s.submit(claim.id).body<ClaimDetails>()
134:         assertEquals(ClaimStatus.IN_ANALYSIS, done.status)
135:         assertNull(done.openInfoRequest)
136:         assertEquals(1, queryLong("select count(*) from info_requests where claim_id = ${claim.id} and status = 'FULFILLED'"))
137:         assertEquals(
138:             listOf(
139:                 ClaimStatus.DRAFT, ClaimStatus.SUBMITTED, ClaimStatus.NEEDS_INFO, ClaimStatus.SUBMITTED, ClaimStatus.NEEDS_INFO,
140:                 ClaimStatus.SUBMITTED, ClaimStatus.IN_ANALYSIS,
141:             ),
142:             s.timeline(claim.id),
143:         )
144:         // время первой отправки сохраняется — повтор не отодвигает обращение в конец очереди
145:         assertEquals(firstSubmittedAt, queryLong("select extract(epoch from submitted_at)::bigint from claims where id = ${claim.id}"))
146: 
147:         // решения о комплектности: три, действует последнее, каждое ссылается на предыдущее
148:         assertEquals(3, queryLong("select count(*) from claim_decisions where claim_id = ${claim.id} and kind = 'COMPLETENESS'"))
149:         assertEquals(1, queryLong("select count(*) from claim_decisions where claim_id = ${claim.id} and kind = 'COMPLETENESS' and is_current"))
150:         assertEquals(2, queryLong("select count(*) from claim_decisions where claim_id = ${claim.id} and kind = 'COMPLETENESS' and supersedes_id is not null"))
151:     }
152: 
153:     @Test
154:     fun completeClaimGoesStraightToAnalysis() = apiTest { http ->
155:         val s = http.session()
156:         val claim = s.fullDraft()
157:         s.acceptedFile(claim.id, "DAMAGE_PHOTO", 2)
158: 
159:         assertEquals(ClaimStatus.IN_ANALYSIS, s.submit(claim.id).body<ClaimDetails>().status)
160:         assertEquals(listOf(ClaimStatus.DRAFT, ClaimStatus.SUBMITTED, ClaimStatus.IN_ANALYSIS), s.timeline(claim.id))
161:     }
162: 
163:     @Test
164:     fun submittedClaimCannotBeSubmittedOrEditedAgain() = apiTest { http ->
165:         val s = http.session()
166:         val claim = s.fullDraft()
167:         s.acceptedFile(claim.id, "DAMAGE_PHOTO", 2)
168:         s.submit(claim.id)
169: 
170:         assertEquals(HttpStatusCode.Conflict, s.submit(claim.id).status)
171:         val edit = http.patch("/api/mobile/claims/${claim.id}") {
172:             bearerAuth(s.token); contentType(ContentType.Application.Json); setBody(UpdateClaimRequest(description = "ещё"))
173:         }
174:         assertEquals(HttpStatusCode.Conflict, edit.status)
175:     }
176: 
177:     @Test
178:     fun eventDateValidation() = apiTest { http ->
179:         val s = http.session()
180:         val future = s.draft(
181:             CreateClaimRequest(policyId = s.policyId, eventType = "CAR_GLASS", eventAt = OffsetDateTime.now().plusDays(2).toString())
182:         )
183:         assertEquals(HttpStatusCode.BadRequest, s.submit(future.id).status)
184: 
185:         val beforePolicy = s.draft(
186:             CreateClaimRequest(policyId = s.policyId, eventType = "CAR_GLASS", eventAt = "2020-01-01T12:00:00+07:00")
187:         )
188:         val response = s.submit(beforePolicy.id)
189:         assertEquals(HttpStatusCode.BadRequest, response.status)
190:         assertTrue(response.body<ErrorResponse>().message!!.contains("периода действия полиса"))
191:         assertEquals(listOf(ClaimStatus.DRAFT), s.timeline(beforePolicy.id))
192:     }
193: 
194:     @Test
195:     fun cannotSubmitSomeoneElsesClaim() = apiTest { http ->
196:         val s = http.session()
197:         val claim = s.fullDraft()
198:         val anna = http.loginClient(DemoData.CLIENT_ANNA, installationId = "anna-submit").accessToken
199:         assertEquals(HttpStatusCode.NotFound, http.post("/api/mobile/claims/${claim.id}/submit") { bearerAuth(anna) }.status)
200:         assertEquals(HttpStatusCode.NotFound, http.get("/api/mobile/claims/${claim.id}/completeness") { bearerAuth(anna) }.status)
201:     }
202: }
````

## File: server/src/test/kotlin/ru/tinsurance/server/TestDatabase.kt
````kotlin
 1: package ru.tinsurance.server
 2: 
 3: import io.ktor.server.config.*
 4: import io.zonky.test.db.postgres.embedded.EmbeddedPostgres
 5: import java.sql.Connection
 6: 
 7: /** Настоящий PostgreSQL 16, поднимается один раз на весь прогон тестов (Docker не нужен). */
 8: object TestDatabase {
 9:     private val postgres: EmbeddedPostgres by lazy { EmbeddedPostgres.start() }
10: 
11:     /** Каталог файлов обращений на время прогона тестов. */
12:     val storageDir: java.nio.file.Path by lazy { java.nio.file.Files.createTempDirectory("tstrah-files-") }
13: 
14:     private fun base() = mapOf(
15:         "db.url" to postgres.getJdbcUrl("postgres", "postgres"),
16:         "db.user" to "postgres",
17:         "db.password" to "postgres",
18:         "db.maxPoolSize" to "2",
19:         "jwt.secret" to "test-secret-test-secret-test-secret-123",
20:         "jwt.issuer" to "tstrah-test",
21:         "jwt.accessTokenTtlMinutes" to "15",
22:         "jwt.mobileRefreshTtlDays" to "60",
23:         "jwt.webRefreshTtlHours" to "12",
24:         "demo.seed" to "true",
25:         "app.mode" to "dev",
26:         "storage.localDir" to storageDir.toString(),
27:         // фоновый воркер в тестах не крутится сам — тест вызывает runReady() там, где нужно
28:         "jobs.enabled" to "false",
29:         // автоназначение включают только тесты назначения — остальные ждут обращения в очереди
30:         "assignment.autoAssign" to "false",
31:     )
32: 
33:     /** Конфиг тестов; overrides заменяют значения, without — убирает ключи. */
34:     fun config(vararg overrides: Pair<String, String>, without: Set<String> = emptySet()) =
35:         MapApplicationConfig(*(base() + overrides).filterKeys { it !in without }.toList().toTypedArray())
36: 
37:     fun connection(): Connection = postgres.postgresDatabase.connection
38: 
39:     /** Для тестов, которые собирают компоненты сервера сами (миграции к этому моменту уже применены приложением). */
40:     val database: org.jetbrains.exposed.v1.jdbc.Database by lazy { org.jetbrains.exposed.v1.jdbc.Database.connect(postgres.postgresDatabase) }
41: }
````

## File: server/build.gradle.kts
````kotlin
 1: plugins {
 2:     alias(libs.plugins.kotlinJvm)
 3:     alias(libs.plugins.kotlinSerialization)
 4:     alias(libs.plugins.ktor)
 5: }
 6: 
 7: group = "ru.tinsurance"
 8: version = "1.0.0"
 9: application {
10:     mainClass = "ru.tinsurance.server.ApplicationKt"
11: }
12: 
13: dependencies {
14:     api(project(":core"))
15:     implementation("org.webjars:swagger-ui:5.34.1")
16:     implementation(libs.aws.s3)
17:     implementation(libs.aws.urlConnection)
18:     implementation(libs.logback)
19:     implementation(libs.ktor.serverCore)
20:     implementation(libs.ktor.serverNetty)
21:     implementation(libs.ktor.serverConfigYaml)
22:     implementation(libs.ktor.serverContentNegotiation)
23:     implementation(libs.ktor.serverStatusPages)
24:     implementation(libs.ktor.serverCallLogging)
25:     implementation(libs.ktor.serializationKotlinxJson)
26:     implementation(libs.ktor.serverAuth)
27:     implementation(libs.ktor.serverAuthJwt)
28:     implementation(libs.ktor.serverCors)
29:     implementation(libs.ktor.serverRateLimit)
30:     implementation(libs.ktor.serverBodyLimit)
31:     implementation(libs.bcrypt)
32: 
33:     implementation(libs.postgresql)
34:     implementation(libs.hikari)
35:     implementation(libs.flyway.core)
36:     implementation(libs.flyway.postgresql)
37:     implementation(libs.exposed.core)
38:     implementation(libs.exposed.jdbc)
39:     implementation(libs.exposed.javaTime)
40:     implementation(libs.exposed.json)
41: 
42:     testImplementation(libs.ktor.serverTestHost)
43:     testImplementation(libs.ktor.clientContentNegotiation)
44:     testImplementation(libs.kotlin.testJunit)
45:     // Настоящий PostgreSQL в тестах без Docker
46:     testImplementation(libs.embeddedPostgres)
47:     testImplementation(platform(libs.embeddedPostgres.binariesBom))
48: }
49: 
50: // ./gradlew :server:run — локальная разработка: режим dev (случайный JWT-секрет, демо-данные).
51: // Собранный jar/образ этого флага не получает и работает как prod.
52: tasks.named<JavaExec>("run") {
53:     systemProperty("io.ktor.development", "true")
54: }
````

## File: .env.example
````
 1: # Скопируйте в .env (он не попадает в git) и задайте свои значения.
 2: # docker compose читает .env автоматически; серверу передайте те же значения переменными окружения.
 3: 
 4: # Пароль PostgreSQL (docker compose) — его же укажите серверу в DB_PASSWORD
 5: POSTGRES_PASSWORD=
 6: DB_PASSWORD=
 7: POSTGRES_HOST_PORT=5432
 8: 
 9: # Обязателен для запуска в режиме prod: случайная строка не короче 32 символов
10: # (например: openssl rand -base64 48)
11: JWT_SECRET=
12: 
13: # dev — локальная разработка, prod — показ. Без значения: из IntelliJ/gradle — dev, собранный jar — prod,
14: # сервер в docker compose — dev
15: APP_MODE=
16: 
17: # Часовой пояс для фильтров очереди «с даты по дату», если веб оператора не передал свой (по умолчанию Europe/Moscow)
18: APP_TIME_ZONE=
19: 
20: # Демо-данные в prod: DEMO_SEED=true и пароль демо-учёток не короче 10 символов
21: DEMO_SEED=
22: DEMO_PASSWORD=
23: 
24: # Адрес ML Image Service (POST {ML_URL}/analyze). Пусто — локальная проверка качества фото без определения вида повреждения
25: ML_URL=
26: 
27: # Каталог файлов обращений (по умолчанию ~/.tstrah/files; в контейнере — том files)
28: STORAGE_DIR=
29: 
30: # S3: local сохраняет файлы на диске, s3 использует существующий закрытый бакет.
31: STORAGE_PROVIDER=local
32: S3_ENDPOINT=https://s3.cloud.ru
33: S3_REGION=ru-central-1
34: S3_BUCKET=
35: # Для Cloud.ru укажите ID тенанта и ID ключа сервисного аккаунта в формате <tenant_id>:<key_id>.
36: S3_ACCESS_KEY_ID=
37: S3_SECRET_ACCESS_KEY=
38: S3_PATH_STYLE=true
39: S3_TIMEOUT_SECONDS=30
40: S3_CONNECT_TIMEOUT_SECONDS=5
````

## File: build.gradle.kts
````kotlin
1: plugins {
2:     // this is necessary to avoid the plugins to be loaded multiple times
3:     // in each subproject's classloader
4:     alias(libs.plugins.kotlinJvm) apply false
5:     alias(libs.plugins.kotlinMultiplatform) apply false
6:     alias(libs.plugins.kotlinSerialization) apply false
7:     alias(libs.plugins.ktor) apply false
8: }
````

## File: docker-compose.yml
````yaml
 1: # Локальное окружение.
 2: #   docker compose up -d                                  — только база (сервер запускаете из IntelliJ)
 3: #   ./gradlew :server:buildFatJar && docker compose --profile app up -d --build   — база + сервер в контейнере
 4: # Порты открыты только на этом компьютере (127.0.0.1), из локальной сети они недоступны.
 5: # Пароли и секреты можно задать в файле .env (см. .env.example); значения по умолчанию — только для разработки.
 6: services:
 7:   postgres:
 8:     image: postgres:16-alpine
 9:     restart: unless-stopped   # поднимается сам после перезапуска Docker Desktop
10:     environment:
11:       POSTGRES_DB: tstrah
12:       POSTGRES_USER: tstrah
13:       POSTGRES_PASSWORD: ${POSTGRES_PASSWORD:-tstrah}
14:     ports:
15:       - "127.0.0.1:${POSTGRES_HOST_PORT:-5432}:5432"
16:     volumes:
17:       - pgdata:/var/lib/postgresql/data
18:     healthcheck:
19:       test: ["CMD-SHELL", "pg_isready -U tstrah -d tstrah"]
20:       interval: 5s
21:       timeout: 3s
22:       retries: 10
23: 
24:   # Сервер в контейнере — только с профилем app, чтобы не мешать запуску из IntelliJ на том же порту 8080
25:   server:
26:     profiles: ["app"]
27:     build: .
28:     restart: unless-stopped
29:     depends_on:
30:       postgres:
31:         condition: service_healthy
32:     environment:
33:       DB_URL: jdbc:postgresql://postgres:5432/tstrah
34:       DB_PASSWORD: ${POSTGRES_PASSWORD:-tstrah}
35:       # dev по умолчанию: демо-учётки и случайный JWT-секрет (после перезапуска — войти заново).
36:       # Для показа: APP_MODE=prod и JWT_SECRET в .env
37:       APP_MODE: ${APP_MODE:-dev}
38:       JWT_SECRET: ${JWT_SECRET:-}
39:       DEMO_SEED: ${DEMO_SEED:-}
40:       DEMO_PASSWORD: ${DEMO_PASSWORD:-}
41:       APP_TIME_ZONE: ${APP_TIME_ZONE:-Europe/Moscow}
42:       # адрес ML-сервиса; пусто — локальная проверка качества фото. С сервисом ниже: ML_URL=http://ml:8000
43:       ML_URL: ${ML_URL:-}
44:       STORAGE_PROVIDER: ${STORAGE_PROVIDER:-local}
45:       S3_ENDPOINT: ${S3_ENDPOINT:-}
46:       S3_REGION: ${S3_REGION:-ru-central-1}
47:       S3_BUCKET: ${S3_BUCKET:-}
48:       S3_ACCESS_KEY_ID: ${S3_ACCESS_KEY_ID:-}
49:       S3_SECRET_ACCESS_KEY: ${S3_SECRET_ACCESS_KEY:-}
50:       S3_PATH_STYLE: ${S3_PATH_STYLE:-true}
51:       S3_TIMEOUT_SECONDS: ${S3_TIMEOUT_SECONDS:-30}
52:       S3_CONNECT_TIMEOUT_SECONDS: ${S3_CONNECT_TIMEOUT_SECONDS:-5}
53:     ports:
54:       - "127.0.0.1:8080:8080"
55:     volumes:
56:       - files:/data/files
57: 
58:   # ML Image Service (раздел 6 требований) — раскомментировать, когда будет образ от ML-инженера.
59:   # В режиме local читает фото из общего тома. Для S3 см. docs/S3_STORAGE.md.
60:   # ml:
61:   #   profiles: ["app"]
62:   #   image: tstrah-ml:latest
63:   #   volumes:
64:   #     - files:/data/files:ro
65: 
66: volumes:
67:   pgdata:
68:   files:      # файлы обращений сервера из контейнера
````

## File: Dockerfile
````dockerfile
 1: # Образ сервера для показа и для тех, кому не нужен IntelliJ (фронтенд, мобильная разработка).
 2: # Собирается из готового jar, поэтому сначала: ./gradlew :server:buildFatJar
 3: # Запуск вместе с базой: docker compose --profile app up -d --build  (подробнее — README, раздел Docker)
 4: FROM eclipse-temurin:21-jre
 5: 
 6: # Сервер работает не от root; файлы обращений — в томе /data/files
 7: RUN useradd --system --uid 10001 --no-create-home tstrah \
 8:     && mkdir -p /data/files && chown tstrah /data/files
 9: COPY server/build/libs/server-all.jar /app/server.jar
10: 
11: USER tstrah
12: ENV STORAGE_DIR=/data/files
13: EXPOSE 8080
14: ENTRYPOINT ["java", "-XX:MaxRAMPercentage=75", "-jar", "/app/server.jar"]
````

## File: settings.gradle.kts
````kotlin
 1: rootProject.name = "t-insurance-backend"
 2: 
 3: pluginManagement {
 4:     repositories {
 5:         google {
 6:             mavenContent {
 7:                 includeGroupAndSubgroups("androidx")
 8:                 includeGroupAndSubgroups("com.android")
 9:                 includeGroupAndSubgroups("com.google")
10:             }
11:         }
12:         mavenCentral()
13:         gradlePluginPortal()
14:     }
15: }
16: 
17: dependencyResolutionManagement {
18:     repositories {
19:         google {
20:             mavenContent {
21:                 includeGroupAndSubgroups("androidx")
22:                 includeGroupAndSubgroups("com.android")
23:                 includeGroupAndSubgroups("com.google")
24:             }
25:         }
26:         mavenCentral()
27:     }
28: }
29: 
30: include(":core")
31: include(":server")
````

## File: README.md
````markdown
  1: # T-Insurance — backend
  2: 
  3: Backend of «Т-Страхование: сопровождение страхового случая» (Ktor + PostgreSQL). Open this folder (`backend/`) in IntelliJ
  4: as a Gradle project; all commands below are run from it.
  5: 
  6: * [/server](./server/src/main/kotlin) — the Ktor server application.
  7: * [/core](./core/src/commonMain/kotlin) — request/response models (Kotlin Multiplatform), shared with the client apps.
  8: * [/docs](./docs) — backend structure, ML contract, answers to the clarification questions.
  9: * [/postman](./postman) — Postman collection for manual API checks.
 10: 
 11: ### Running the apps
 12: 
 13: **IntelliJ IDEA:** open the `backend/` folder (File → Open → `T-Insurance/backend`), not the repository root, and wait
 14: for the Gradle import. Start PostgreSQL (`docker compose up -d`), then pick the **Server** run configuration in the
 15: toolbar and press Run (or Debug). It runs `ru.tinsurance.server.ApplicationKt` in dev mode
 16: (`-Dio.ktor.development=true`: demo accounts, random JWT secret). The green arrow next to `main` creates a configuration
 17: without this flag, and the server then starts in prod mode and refuses to run without `JWT_SECRET` — use **Server**
 18: instead. **Server tests** runs all server tests. Only JDK 21 and Docker are needed (no Android SDK).
 19: 
 20: Use the run configurations provided by the run widget in your IDE's toolbar. You can also use these commands and
 21: options:
 22: 
 23: - Server: `docker compose up -d` (PostgreSQL), then `./gradlew :server:run`.
 24:   Database migrations (`server/src/main/resources/db/migration`) are applied by Flyway on startup.
 25:   Health check: `GET http://localhost:8080/health`. DB settings: `server/src/main/resources/application.yaml`
 26:   (override with `DB_URL`, `DB_USER`, `DB_PASSWORD`). Server tests use embedded PostgreSQL and don't need Docker.
 27: 
 28: ### Backend API
 29: 
 30: Run modes (`APP_MODE`): **dev** — local development, enabled automatically when started from IntelliJ or
 31: `./gradlew :server:run`; **prod** — everything else (a built jar/image). In prod the server refuses to start without
 32: `JWT_SECRET` (32+ chars) and creates demo data only with `DEMO_SEED=true` and its own `DEMO_PASSWORD`.
 33: In dev a random JWT secret is used if none is set (log in again after a restart), and an empty database is filled with
 34: fictional demo data (3 clients, 2 operators, admin, 6 claims); accounts are listed in
 35: [DemoData.kt](./server/src/main/kotlin/ru/tinsurance/server/demo/DemoData.kt).
 36: All variables: [.env.example](./.env.example). Postgres from `docker-compose.yml` listens on 127.0.0.1 only.
 37: 
 38: Auth: `POST .../auth/login` returns a JWT `accessToken` (send as `Authorization: Bearer <token>`, lives 15 min)
 39: and a one-time `refreshToken` (exchange at `POST .../auth/refresh`). Set `JWT_SECRET` outside local development.
 40: 
 41: Mobile app (client, login by phone) — `/api/mobile`:
 42: `POST /auth/login`, `POST /auth/refresh`, `POST /auth/logout`, `GET /me`, `GET /policies`,
 43: `GET /event-types` (form rules per event type), `GET /claims`, `POST /claims` (draft), `GET /claims/{id}`, `PATCH /claims/{id}` (edit draft),
 44: `GET /claims/{id}/completeness` (what is missing), `POST /claims/{id}/submit`, `GET /claims/{id}/timeline`.
 45: Files: `POST /claims/{id}/files` (multipart: `documentType`, `file`, optional `clientRequestId`, `replacesFileId`;
 46: 201 accepted, 200 duplicate/retry, 422 rejected with `rejectionReason` and `hint`, 413 too large),
 47: `GET /claims/{id}/files/{fileId}/content`, `DELETE /claims/{id}/files/{fileId}` (only in a draft: an extra file is marked
 48: `DELETED` and its content is removed; after submit files are replaced via `replacesFileId`). Format is checked by content (JPEG, PNG, PDF), metadata (EXIF/GPS) is
 49: removed from photos, files are stored locally by default or in [S3](docs/S3_STORAGE.md). Login endpoints are rate-limited
 50: and a login is locked for 5 minutes after 5 failed attempts.
 51: 
 52: Photo analysis (step 3) runs in the background right after upload: with `ML_URL` set the server calls the ML service
 53: (`POST {ML_URL}/analyze`, format — section 6.2 of the requirements, see [docs/ML_CONTRACT.md](./docs/ML_CONTRACT.md)),
 54: otherwise a local quality check (blur, brightness, resolution). An unusable photo is rejected with a hint while the client
 55: can still replace it. After submit the claim waits for the analysis (at most 15 min) and is routed to the queue
 56: (`STANDARD` or `MANUAL_REVIEW` by the confidence threshold 0.65); if the ML service is down it is retried 3 times
 57: (30/90/270 s) and the claim goes to manual review.
 58: 
 59: Required fields and documents per event type live in reference tables (`event_type_fields`, `required_documents`).
 60: How each answer from the clarification document is implemented — [docs/OPEN_QUESTIONS.md](./docs/OPEN_QUESTIONS.md).
 61: Request/response models, status enums and endpoint paths (`MobileApi`, `OperatorApi`) are shared with the client apps: [core/api](./core/src/commonMain/kotlin/ru/tinsurance/api).
 62: 
 63: Operator web (login by email) — `/api/operator`:
 64: `POST /auth/login`, `POST /auth/refresh`, `POST /auth/logout`, `GET /me`,
 65: `GET /queue?status=&direction=&minPriority=&eventType=&assigned=me|none&assignedTo=&createdFrom=&createdTo=&overdue=true&manualReview=true&search=&limit=&offset=`,
 66: `GET /claims/{id}` (claim card), `GET /claims/{id}/files/{fileId}/content`. CORS is open for `localhost:3000/5173/4200` (`cors.allowedHosts` in `application.yaml`).
 67: Queue date filters use the operator's time zone: pass `tz` (IANA, from `Intl.DateTimeFormat().resolvedOptions().timeZone`);
 68: without it `APP_TIME_ZONE` is used (default `Europe/Moscow`). In the card each file has `foundInOtherClaim` when the same
 69: photo (exact copy or a resized/recompressed one) was uploaded to another claim.
 70: 
 71: Operator decisions (step 4): `GET /directions` (for the routing form),
 72: `POST /claims/{id}/decisions/confirm` `{"kind":"DAMAGE|ROUTING|PRIORITY"}` — agree with the system decision,
 73: `POST /claims/{id}/decisions/override` `{"kind":…, "reason":"…", "priority"|"direction"|"damageType":…}` — correct it
 74: (reason is required, the original decision stays in the card with `isCurrent=false`). Both return the updated card.
 75: An operator can change only a claim assigned to them (`ASSIGNED` / `IN_REVIEW`), otherwise 403; an admin can also change
 76: queued claims. Expired and revoked sessions are deleted after `security.sessionRetentionDays` (30).
 77: 
 78: Assignment (step 5): `PUT /me/availability` `{"availability":"ONLINE|BREAK|OFFLINE"}` — an operator on shift (ONLINE)
 79: immediately gets queued claims of their directions; `POST /claims/{id}/take` («Взять в работу», 409 if someone was faster or
 80: the limit is reached, 403 for another direction), `POST /claims/{id}/start-review`, `POST /claims/{id}/release` `{"reason"}`
 81: (back to the queue, offered to another operator on shift). After analysis a claim goes automatically to the least loaded
 82: operator of its direction on shift; a claim returning after extra materials goes back to the previous operator.
 83: Admin only: `GET /operators` (load, directions, availability), `POST /claims/{id}/assign` `{"operatorId","reason"}` —
 84: assign from the queue or reassign a claim in work. Limit per operator — `users.max_active_claims`, otherwise
 85: `assignment.defaultMaxActiveClaims` (5); auto-assignment can be switched off with `assignment.autoAssign`.
 86: Demo operators start OFFLINE.
 87: 
 88: Access tokens stop working immediately after logout, refresh rotation or user deactivation (the session is checked on every request).
 89: 
 90: ### Docker
 91: 
 92: Only the database (run the server from IntelliJ):
 93: ```bash
 94: docker compose up -d
 95: ```
 96: Database + server in a container (for frontend/mobile developers and the demo; build the jar first):
 97: ```bash
 98: ./gradlew :server:buildFatJar
 99: docker compose --profile app up -d --build
100: ```
101: The containerised server runs in dev mode by default (demo accounts, random JWT secret — log in again after a restart).
102: For the demo set `APP_MODE=prod` and `JWT_SECRET` in `.env`. Both ports listen on 127.0.0.1 only.
103: The server and IntelliJ both use port 8080 — run one of them. More commands: [docs/BACKEND_STRUCTURE.md](./docs/BACKEND_STRUCTURE.md#docker).
104: 
105: ### Running tests
106: 
107: Use the run button in your IDE's editor gutter, or run tests using Gradle tasks:
108: 
109: - Server tests: `./gradlew :server:test`
110: 
111: ### Operator actions (step 6)
112: 
113: Assigned operators can request materials, save a review result and complete a claim in IN_REVIEW.
114: Cancellation requires an internal reason and a separate client comment. Manual requests are checked again
115: on resubmission and after photo analysis; existing photos cannot satisfy requests for additional images.
116: API, permissions and Postman instructions: [docs/OPERATOR_ACTIONS.md](docs/OPERATOR_ACTIONS.md).
117: 
118: ## Шаг 7: уведомления
119: 
120: Реализованы атомарное создание уведомлений при смене статуса, клиентский API и фоновая имитация PUSH/SMS. Подробности: [docs/NOTIFICATIONS.md](docs/NOTIFICATIONS.md).
121: 
122: ## Шаг 8: dashboard администратора
123: 
124: Реализованы API нагрузки, метрики обработки и рекомендации. [Описание](docs/ADMIN_DASHBOARD.md).
125: 
126: ## OpenAPI и Swagger UI
127: 
128: `/swagger` — интерактивная документация, `/openapi.json` — контракт. [Инструкция](docs/OPENAPI.md).
129: 
130: 
131: ## S3 для вложений
132: 
133: Сервер поддерживает закрытый S3-бакет Cloud.ru через `FileStorage`. Переменные окружения,
134: запуск Docker и подключение ML описаны в [S3_STORAGE.md](docs/S3_STORAGE.md).
````
