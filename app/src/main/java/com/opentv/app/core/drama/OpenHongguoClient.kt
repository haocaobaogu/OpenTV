package com.opentv.app.core.drama

import android.content.Context
import dev.openhongguo.core.Client
import dev.openhongguo.core.Core
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.suspendCancellableCoroutine
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withContext
import org.json.JSONArray
import org.json.JSONObject
import java.io.File
import kotlin.coroutines.resume

class DramaApiException(
    val code: String,
    override val message: String,
    val retryable: Boolean = false,
    val retryAfterMs: Long = 0L
) : Exception(message) {
    val userMessage: String
        get() = when (code) {
            "RATE_LIMITED" -> "请求太频繁了，稍等一下再试"
            "ANONYMOUS_LIMITED", "DEVICE_REJECTED" -> "内容暂时获取失败，请稍后重试"
            "AUTHENTICATION_REQUIRED", "CHALLENGE_REQUIRED" -> "该内容暂不支持匿名访问"
            "CONTENT_UNAVAILABLE", "ALBUM_UNAVAILABLE" -> "内容已下架或暂不可用"
            "TRANSPORT" -> "网络异常，请检查网络后重试"
            else -> "加载失败，请重试"
        }
}

class OpenHongguoClient(
    private val context: Context,
    private val runtimeConfig: DramaRuntimeConfig
) {
    private val clientMutex = Mutex()

    @Volatile
    private var nativeClient: Client? = null

    @Volatile
    private var signerFallbackActive: Boolean = false

    private suspend fun ensureClient(): Client {
        nativeClient?.let { return it }
        return clientMutex.withLock {
            nativeClient?.let { return@withLock it }
            val settings = runtimeConfig.ensureLoaded()
            withContext(Dispatchers.IO) {
                val profileDir = File(context.noBackupFilesDir, "openhongguo")
                if (!profileDir.exists()) {
                    profileDir.mkdirs()
                }
                val profilePath = File(profileDir, "anonymous.json").path
                val configJson = JSONObject().apply {
                    put("retryAttempts", 3)
                    put("deviceResets", 2)
                    if (!signerFallbackActive && settings.signerUrl.isNotBlank()) {
                        put("signerUrl", settings.signerUrl)
                        if (settings.signerToken.isNotBlank()) {
                            put("signerToken", settings.signerToken)
                        }
                        if (settings.signerScope.isNotBlank()) {
                            put("signerScope", settings.signerScope)
                        }
                    }
                }.toString()
                val created = Core.newClient(profilePath, configJson, null)
                nativeClient = created
                created
            }
        }
    }

    suspend fun resetClient() {
        clientMutex.withLock {
            nativeClient = null
        }
    }

    suspend fun call(method: String, args: JSONArray = JSONArray()): Any? {
        return try {
            invokeOnce(method, args)
        } catch (e: DramaApiException) {
            if (e.code == "SIGNER_UNAVAILABLE" && !signerFallbackActive) {
                signerFallbackActive = true
                resetClient()
                invokeOnce(method, args)
            } else {
                throw e
            }
        }
    }

    private suspend fun invokeOnce(method: String, args: JSONArray): Any? {
        val client = ensureClient()
        val raw = withContext(Dispatchers.IO) {
            suspendCancellableCoroutine<String> { cont ->
                client.start(method, args.toString()) { out ->
                    if (cont.isActive) {
                        cont.resume(out ?: "{}")
                    }
                }
            }
        }
        val envelope = runCatching { JSONObject(raw) }.getOrNull()
            ?: throw DramaApiException("UNKNOWN", "Invalid SDK response")
        val errorObj = envelope.optJSONObject("error")
        if (errorObj != null) {
            throw DramaApiException(
                code = errorObj.optString("code", "UNKNOWN"),
                message = errorObj.optString("message", "SDK error"),
                retryable = errorObj.optBoolean("retryable", false),
                retryAfterMs = errorObj.optLong("retryAfterMs", 0L)
            )
        }
        return if (envelope.has("result") && !envelope.isNull("result")) {
            envelope.get("result")
        } else {
            null
        }
    }
}
