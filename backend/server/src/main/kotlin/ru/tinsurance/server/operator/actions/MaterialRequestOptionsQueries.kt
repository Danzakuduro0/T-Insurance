package ru.tinsurance.server.operator.actions

import org.jetbrains.exposed.v1.jdbc.select
import ru.tinsurance.api.ClaimField
import ru.tinsurance.api.FieldKind
import ru.tinsurance.api.FieldValueType
import ru.tinsurance.api.operator.MaterialRequestChoice
import ru.tinsurance.api.operator.MaterialRequestOptions
import ru.tinsurance.server.claims.ClaimRules
import ru.tinsurance.server.db.DocumentTypes

internal object MaterialRequestOptionsQueries {
    private val editableTextFields = setOf(
        ClaimField.EVENT_LOCATION.apiName,
        ClaimField.DESCRIPTION.apiName,
        ClaimField.CONTACT_PHONE.apiName,
    )

    fun forEvent(eventType: String?): MaterialRequestOptions = MaterialRequestOptions(
        documentTypes = DocumentTypes.select(DocumentTypes.code, DocumentTypes.name)
            .orderBy(DocumentTypes.name)
            .map { MaterialRequestChoice(it[DocumentTypes.code], it[DocumentTypes.name]) },
        fields = eventType?.let(ClaimRules::fields).orEmpty()
            .filter { it.valueType == FieldValueType.STRING && (it.kind == FieldKind.DETAIL || it.code in editableTextFields) }
            .map { MaterialRequestChoice(it.code, it.title) },
    )
}
