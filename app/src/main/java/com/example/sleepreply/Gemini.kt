package com.example.sleepreply

import org.json.JSONArray
import org.json.JSONObject
import java.net.HttpURLConnection
import java.net.URL
import java.net.URLEncoder

object Gemini {

    class Turn(val role: String, val text: String)

    class HttpException(val code: Int, message: String) : Exception(message)

    fun reply(apiKey: String, model: String, instructions: String, turns: List<Turn>): String {
        // Gemini roles are "user" and "model"; merge consecutive turns from the same side
        val merged = ArrayList<Turn>()
        for (t in turns) {
            val role = if (t.role == "assistant" || t.role == "model") "model" else "user"
            if (merged.isNotEmpty() && merged.last().role == role) {
                val prev = merged.removeAt(merged.size - 1)
                merged.add(Turn(role, prev.text + "\n" + t.text))
            } else {
                merged.add(Turn(role, t.text))
            }
        }

        val contents = JSONArray()
        for (t in merged) {
            contents.put(
                JSONObject()
                    .put("role", t.role)
                    .put("parts", JSONArray().put(JSONObject().put("text", t.text)))
            )
        }

        val body = JSONObject()
            .put(
                "system_instruction",
                JSONObject().put(
                    "parts",
                    JSONArray().put(JSONObject().put("text", instructions))
                )
            )
            .put("contents", contents)
            .put(
                "generationConfig",
                JSONObject()
                    .put("maxOutputTokens", 512)
                    .put("temperature", 0.8)
            )

        val modelId = URLEncoder.encode(model.trim(), "UTF-8")
        val url = URL("https://generativelanguage.googleapis.com/v1beta/models/$modelId:generateContent")
        val conn = url.openConnection() as HttpURLConnection
        try {
            conn.requestMethod = "POST"
            conn.connectTimeout = 15000
            conn.readTimeout = 45000
            conn.doOutput = true
            conn.setRequestProperty("Content-Type", "application/json")
            conn.setRequestProperty("x-goog-api-key", apiKey.trim())
            conn.outputStream.use { it.write(body.toString().toByteArray(Charsets.UTF_8)) }

            val code = conn.responseCode
            val stream = if (code in 200..299) conn.inputStream else conn.errorStream
            val response = stream?.bufferedReader()?.use { it.readText() } ?: ""
            if (code !in 200..299) throw HttpException(code, "HTTP " + code + ": " + response)

            val json = JSONObject(response)
            val err = json.optJSONObject("error")
            if (err != null) throw Exception(err.optString("message", "Gemini error"))

            val candidates = json.optJSONArray("candidates")
            if (candidates == null || candidates.length() == 0) throw Exception("No reply from Gemini")
            val parts = candidates.getJSONObject(0)
                .optJSONObject("content")
                ?.optJSONArray("parts")
            val out = StringBuilder()
            if (parts != null) {
                for (i in 0 until parts.length()) {
                    out.append(parts.getJSONObject(i).optString("text"))
                }
            }
            val text = out.toString().trim()
            if (text.isEmpty()) throw Exception("Empty reply from Gemini")
            return text
        } finally {
            conn.disconnect()
        }
    }
}
