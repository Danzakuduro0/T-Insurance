package com.tinsurance.app

import androidx.compose.runtime.Composable
import io.github.vinceglb.filekit.PlatformFile

@Composable
expect fun rememberPhotoCapture(
    onResult: (PlatformFile?) -> Unit,
    onError: (String) -> Unit,
): () -> Unit

@Composable
fun rememberPdfDownload(onError: (String) -> Unit): (String, ByteArray) -> Unit {
    val download = rememberFileDownload(onError)
    return { name, bytes -> download(name, "application/pdf", bytes) }
}

@Composable
internal fun rememberFileDownload(onError: (String) -> Unit): (String, String, ByteArray) -> Unit {
    val download = rememberPlatformFileDownload(onError)
    return { name, mimeType, bytes -> download(downloadFileName(name, mimeType), mimeType, bytes) }
}

@Composable
internal expect fun rememberPlatformFileDownload(onError: (String) -> Unit): (String, String, ByteArray) -> Unit

@Composable
internal expect fun rememberPdfPreview(onError: (String) -> Unit): ((suspend () -> ByteArray) -> Unit)?

internal fun downloadFileName(suggestedName: String, mimeType: String): String {
    val name = suggestedName.trim().trimEnd('.').ifBlank { "file" }
    val extension = when (mimeType) {
        "image/jpeg" -> "jpg"
        "image/png" -> "png"
        "application/pdf" -> "pdf"
        else -> return name
    }
    val suffix = name.substringAfterLast('.', "").lowercase()
    if (suffix == extension || (extension == "jpg" && suffix == "jpeg")) return name
    return "${name.substringBeforeLast('.').ifBlank { "file" }}.$extension"
}

@Composable expect fun PlatformBackHandler(enabled: Boolean, onBack: () -> Unit)
