package ru.tinsurance.server.files.storage

import ru.tinsurance.server.files.FileStorage
import ru.tinsurance.server.files.requireValidStorageKey
import software.amazon.awssdk.core.exception.SdkException
import software.amazon.awssdk.core.sync.RequestBody
import software.amazon.awssdk.services.s3.model.NoSuchKeyException
import software.amazon.awssdk.services.s3.model.S3Exception
import java.io.IOException
import java.io.InputStream
import java.net.URI
import java.nio.file.NoSuchFileException
import java.time.Duration

class S3FileStorage(config: S3Config) : FileStorage {
    private val bucket = config.bucket
    private val client = S3ClientFactory.create(config)
    private val presigner = S3ClientFactory.presigner(config)

    override fun put(key: String, content: ByteArray) = execute("PUT", key) {
        val body = RequestBody.fromContentProvider({ content.inputStream() }, content.size.toLong(), "application/octet-stream")
        client.putObject({ it.bucket(bucket).key(key) }, body)
        Unit
    }

    override fun open(key: String): InputStream = execute("GET", key) {
        try {
            client.getObject { it.bucket(bucket).key(key) }
        } catch (_: NoSuchKeyException) {
            throw NoSuchFileException(key)
        }
    }

    override fun delete(key: String) = execute("DELETE", key) {
        client.deleteObject { it.bucket(bucket).key(key) }
        Unit
    }

    override fun presignRead(key: String): URI = execute("PRESIGN", key) {
        presigner.presignGetObject { request ->
            request.signatureDuration(Duration.ofMinutes(2))
                .getObjectRequest { it.bucket(bucket).key(key) }
        }.url().toURI()
    }

    override fun close() {
        try {
            presigner.close()
        } finally {
            client.close()
        }
    }

    private fun <T> execute(operation: String, key: String, action: () -> T): T {
        requireValidStorageKey(key)
        return try {
            action()
        } catch (e: S3Exception) {
            throw IOException("S3 $operation: HTTP ${e.statusCode()}")
        } catch (_: SdkException) {
            throw IOException("S3 $operation: не удалось выполнить запрос")
        }
    }
}
