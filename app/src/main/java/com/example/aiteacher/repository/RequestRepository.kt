package com.example.aiteacher.repository

import com.example.aiteacher.model.MessageDto
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import org.json.JSONArray
import org.json.JSONObject

class RequestRepository() {
    private val client = OkHttpClient.Builder().build()
    private val apiKey = ""

    suspend fun apiRequest(userRequest : String, base64 : String, chatHistory : List<MessageDto> = emptyList()) : Result<String> = runCatching {
            withContext(Dispatchers.IO) {
                val model = "openai/gpt-6-luna"
                val engine = "cloudflare-ai"
                val messages = JSONArray()
                chatHistory.forEach { messages.put(
                    JSONObject()
                        .put("role", it.role)
                        .put("content", it.content)
                ) }
                println(messages.toString())

                val content = JSONArray()
                    .put(
                        JSONObject()
                            .put("type", "text")
                            .put("text", userRequest)
                    )
                    .put(
                        JSONObject()
                            .put("type", "file")
                            .put("file", JSONObject()
                                .put("filename", "document.pdf")
                                .put("file_data", "data:application/pdf;base64,$base64"))
                    )
                val message = JSONObject()
                    .put("role", "user")
                    .put("content", content)
                messages.put(message)

                val plugins = JSONArray()
                    .put(
                        JSONObject()
                            .put("id", "file-parser")
                            .put("pdf", JSONObject()
                                .put("engine", engine)
                            )
                    )

                val json = JSONObject()
                    .put("model", model)
                    .put("messages", messages)
                    .put("plugins", plugins)

                val request = Request.Builder()
                    .url("https://openrouter.ai/api/v1/chat/completions")
                    .header("Authorization", "Bearer $apiKey")
                    .post(json.toString().toRequestBody("application/json".toMediaType()))
                    .build()

                val response = client.newCall(request).execute()
                if (response.code==200) {
                    val body = response.body.string()
                    val message = JSONObject(body)
                        .getJSONArray("choices")
                        .getJSONObject(0).getJSONObject("message")
                        .getString("content")
                    println(message.toString())
                    message.toString()
                } else {
                    println(response.code.toString())
                    error(response.code.toString())
                }
            }
    }
}

//поправить разметку (добавить обновление чата (не обяз))
//в случаи успешного ответа, сохранение ответа и запроса (messages) (порядок!!)
//создание чата