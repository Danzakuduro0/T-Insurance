package com.tinsurance.app.operator

import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.geometry.Size
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonPrimitive
import kotlinx.serialization.json.floatOrNull

internal class DamageArea private constructor(
    private val x: Float,
    private val y: Float,
    private val width: Float,
    private val height: Float,
) {
    fun inPreview(image: Size, preview: Size): Rect {
        val scale = minOf(preview.width / image.width, preview.height / image.height)
        val scaledWidth = image.width * scale
        val scaledHeight = image.height * scale
        val left = (preview.width - scaledWidth) / 2 + x * scaledWidth
        val top = (preview.height - scaledHeight) / 2 + y * scaledHeight
        return Rect(left, top, left + width * scaledWidth, top + height * scaledHeight)
    }

    companion object {
        fun from(value: JsonElement?): DamageArea? {
            val json = value as? JsonObject ?: return null
            val x = json.fraction("x") ?: return null
            val y = json.fraction("y") ?: return null
            val width = json.fraction("w") ?: return null
            val height = json.fraction("h") ?: return null
            if (width <= 0f || height <= 0f || x + width > 1f || y + height > 1f) return null
            return DamageArea(x, y, width, height)
        }

        private fun JsonObject.fraction(key: String): Float? =
            (get(key) as? JsonPrimitive)?.floatOrNull?.takeIf { it in 0f..1f }
    }
}
