package com.tinsurance.app

import com.tinsurance.app.operator.materialChoices
import ru.tinsurance.api.ClaimFileDto
import ru.tinsurance.api.FileStatus
import ru.tinsurance.api.operator.MaterialRequestChoice
import ru.tinsurance.api.operator.MaterialRequestOptions
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull

class OperatorMaterialChoicesTest {
    @Test
    fun liveChoicesUseDocumentAndFieldCodesFromTheCard() {
        val card = operatorClaimCard(42).copy(materialRequestOptions = MaterialRequestOptions(
            documentTypes = listOf(MaterialRequestChoice("POLICE_REPORT", "Справка из полиции")),
            fields = listOf(MaterialRequestChoice("circumstances", "Обстоятельства происшествия")),
        ))
        val (document, field) = card.materialChoices().also { assertEquals(2, it.size) }
        assertEquals("Справка из полиции", document.title)
        assertEquals("POLICE_REPORT", document.item.documentType)
        assertNull(document.item.fieldName)
        assertEquals("Обстоятельства происшествия", field.title)
        assertEquals("circumstances", field.item.fieldName)
        assertNull(field.item.documentType)
    }

    @Test
    fun replacementOffersOnlyTheSelectedFile() {
        val file = ClaimFileDto(93, "DAMAGE_PHOTO", "Фото повреждений", "glass.jpg", "image/jpeg", 2048,
            FileStatus.REJECTED, null, "2026-11-07T10:00:00Z")
        val choice = operatorClaimCard(42).materialChoices(file).single()
        assertEquals("DAMAGE_PHOTO", choice.item.documentType)
        assertEquals(93L, choice.item.fileId)
        assertEquals(1, choice.item.minCount)
    }

    @Test
    fun legacyCardRetainsPhotoAndAccidentNoticeChoices() {
        val card = operatorClaimCard(42).copy(eventType = "CAR_ACCIDENT")
        assertEquals(listOf("DAMAGE_PHOTO", "ACCIDENT_NOTICE"), card.materialChoices().map { it.item.documentType })
    }
}
