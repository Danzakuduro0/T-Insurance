package com.tinsurance.app

import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.geometry.Size
import com.tinsurance.app.downloadFileName
import com.tinsurance.app.operator.DamageArea
import kotlinx.serialization.json.Json
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull
import kotlin.test.assertNull

class OperatorAttachmentsTest {
    @Test
    fun downloadExtensionMatchesContentType() {
        assertEquals("damage.jpg", downloadFileName("damage.pdf", "image/jpeg"))
        assertEquals("damage.JPEG", downloadFileName("damage.JPEG", "image/jpeg"))
        assertEquals("damage.png", downloadFileName("damage", "image/png"))
        assertEquals("notice.pdf", downloadFileName("notice.pdf", "application/pdf"))
    }

    @Test
    fun damageOutlineUsesActualPhotoBoundsInsidePreview() {
        val shape = Json.parseToJsonElement("""{"x":0.125,"y":0.25,"w":0.5,"h":0.25}""")
        val area = assertNotNull(DamageArea.from(shape))
        assertEquals(Rect(50f, 125f, 250f, 150f), area.inPreview(Size(400f, 100f), Size(400f, 300f)))
        assertEquals(Rect(162.5f, 75f, 212.5f, 150f), area.inPreview(Size(100f, 300f), Size(400f, 300f)))
    }

    @Test
    fun absentAndInvalidAreasDoNotProduceAnOutline() {
        assertNull(DamageArea.from(null))
        assertNull(DamageArea.from(Json.parseToJsonElement("""{"x":0.2,"y":0.2,"w":0,"h":0.3}""")))
        assertNull(DamageArea.from(Json.parseToJsonElement("""{"x":-0.2,"y":0.2,"w":0.2,"h":0.3}""")))
        assertNull(DamageArea.from(Json.parseToJsonElement("""{"x":0.9,"y":0.2,"w":0.3,"h":0.3}""")))
    }
}
