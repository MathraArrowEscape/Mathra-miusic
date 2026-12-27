/**
 * Mathra Music (C) 2026 Denuwan Akash
 * Licensed under GPL-3.0 | See NOTICE for contributors
 */

package com.blazify.music.api

import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.FormBody
import okhttp3.OkHttpClient
import okhttp3.Request
import org.json.JSONArray

/**
 * Keyless lyrics translation through Google Translate's public web endpoint. It is not an
 * official API, so it can rate-limit or change; the AI providers remain available in settings.
 */
object GoogleTranslateService {
    private val client = OkHttpClient()

    /** One translated line per input line. */
    suspend fun translate(text: String, targetLanguage: String): Result<List<String>> =
        withContext(Dispatchers.IO) {
            try {
                val source = text.split("\n")
                var lines = request(text, targetLanguage).trimEnd('\n').split("\n")
                // If lines were merged or split, go one at a time so they stay in step.
                if (lines.size != source.size) lines = source.map { request(it, targetLanguage).trim() }
                Result.success(lines)
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Result.failure(e)
            }
        }

    private fun request(text: String, targetLanguage: String): String {
        val request = Request.Builder()
            .url("https://translate.googleapis.com/translate_a/single?client=gtx&sl=auto&tl=$targetLanguage&dt=t")
            .post(FormBody.Builder().add("q", text).build())
            .build()
        return client.newCall(request).execute().use { response ->
            check(response.isSuccessful) { "Google Translate: ${response.code}" }
            val parts = JSONArray(response.body!!.string()).getJSONArray(0)
            (0 until parts.length()).joinToString("") { parts.getJSONArray(it).getString(0) }
        }
    }
}
