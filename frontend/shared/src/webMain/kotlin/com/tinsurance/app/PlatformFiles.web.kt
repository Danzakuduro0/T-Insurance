package com.tinsurance.app

import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import io.github.vinceglb.filekit.PlatformFile
import io.github.vinceglb.filekit.dialogs.FileKitType
import io.github.vinceglb.filekit.dialogs.compose.rememberFilePickerLauncher
import com.tinsurance.app.data.ApiException
import js.array.toJsArray
import js.buffer.toArrayBuffer
import kotlin.js.ExperimentalWasmJsInterop
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.launch
import web.blob.Blob
import web.blob.BlobPropertyBag
import web.dom.document
import web.html.HTMLAnchorElement
import web.timers.Interval
import web.timers.clearInterval
import web.timers.setInterval
import web.timers.setTimeout
import web.url.URL
import web.window.Window
import web.window.window

@Composable
actual fun rememberPhotoCapture(
    onResult: (PlatformFile?) -> Unit,
    onError: (String) -> Unit,
): () -> Unit {
    // Browsers use the image picker; native applications open the camera.
    val picker =
        rememberFilePickerLauncher(
            type = FileKitType.Image,
            onError = { onError("Не удалось открыть выбор фото") },
            onResult = onResult,
        )
    return { picker.launch() }
}

@Composable
internal actual fun rememberPlatformFileDownload(onError: (String) -> Unit): (String, String, ByteArray) -> Unit =
    { name, mimeType, bytes ->
        try {
            val url = bytes.blobUrl(mimeType)
            try {
                val link = document.createElement("a") as HTMLAnchorElement
                link.href = url
                link.download = name
                document.body.appendChild(link)
                try {
                    link.click()
                } finally {
                    link.remove()
                }
            } finally {
                setTimeout({ URL.revokeObjectURL(url) }, 1_000)
            }
        } catch (_: Exception) {
            onError("Не удалось скачать файл")
        }
    }

@Composable
@OptIn(ExperimentalWasmJsInterop::class)
internal actual fun rememberPdfPreview(onError: (String) -> Unit): ((suspend () -> ByteArray) -> Unit)? {
    val scope = rememberCoroutineScope()
    return preview@{ load ->
        val tab = window.open("about:blank")
        if (tab == null) {
            onError("Браузер заблокировал новую вкладку. Документ можно скачать.")
            return@preview
        }
        tab.opener = null
        scope.launch {
            try {
                val bytes = load()
                if (!tab.closed) tab.showPdf(bytes)
            } catch (cancelled: CancellationException) {
                tab.close()
                throw cancelled
            } catch (error: Exception) {
                tab.close()
                onError((error as? ApiException)?.message ?: "Не удалось открыть PDF")
            }
        }
    }
}

@OptIn(ExperimentalWasmJsInterop::class)
private fun ByteArray.blobUrl(mimeType: String): String {
    val blob = Blob(listOf(toArrayBuffer()).toJsArray(), blobOptions(mimeType))
    return URL.createObjectURL(blob)
}

@OptIn(ExperimentalWasmJsInterop::class)
private fun blobOptions(mimeType: String): BlobPropertyBag = js("({ type: mimeType })")

private fun Window.showPdf(bytes: ByteArray) {
    val url = bytes.blobUrl("application/pdf")
    try {
        location.replace(url)
    } catch (error: Exception) {
        URL.revokeObjectURL(url)
        throw error
    }
    var cleanup: Interval? = null
    cleanup = setInterval({
        if (closed) {
            URL.revokeObjectURL(url)
            clearInterval(cleanup)
        }
    }, 1_000)
}

@Composable actual fun PlatformBackHandler(enabled: Boolean, onBack: () -> Unit) = Unit
