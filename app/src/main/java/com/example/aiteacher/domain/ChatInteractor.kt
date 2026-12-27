package com.example.aiteacher.domain

import android.content.Context
import android.net.Uri
import com.example.aiteacher.model.Book
import com.example.aiteacher.model.Message
import com.example.aiteacher.model.MessageDto
import com.example.aiteacher.model.Role
import com.example.aiteacher.model.Utility.mapEntityBookToBook
import com.example.aiteacher.model.Utility.mapMessageEntityToMessage
import com.example.aiteacher.repository.ChatRepository
import com.example.aiteacher.repository.RequestRepository

class ChatInteractor(
    val chatRepository : ChatRepository,
    val requestRepository: RequestRepository
) {
    suspend fun sendFirstRequest(userRequest : String, base64: String, onNewText : (String) -> Unit) : Result<String> {
        return requestRepository.apiRequest(userRequest, base64, onNewText = onNewText)
    }

    suspend fun sendRequest(userRequest : String, base64: String, chatId : Int, onNewText : (String) -> Unit) : Result<String> {
        val messages = chatRepository.getMessagesByChatId(chatId)
        val messagesDto = messages.map {
            MessageDto(
                content = it.content,
                role = when(it.role) {
                    Role.USER -> "user"
                    Role.ASSISTANT -> "assistant"
                }
            )
        }
        return requestRepository.apiRequest(userRequest, base64, messagesDto, onNewText = onNewText)
    }

    fun getUriByFileName(context: Context, fileName : String) : Uri{
        return chatRepository.getPdfUri(context, fileName)
    }

    suspend fun getBookById(bookId: Int) : Book {
        val bookEntity = chatRepository.getBookById(bookId)
        return mapEntityBookToBook(bookEntity)
    }

    suspend fun createChat(userRequest: String, aiResponse: String, name : String, bookId: Int) : Int {
        val chatId = chatRepository.createChat(bookId, name)
        chatRepository.saveMessage(chatId, Role.USER, userRequest)
        chatRepository.saveMessage(chatId, Role.ASSISTANT, aiResponse)
        return chatId
    }

    suspend fun saveMessage(userRequest: String, aiResponse: String, chatId : Int) {
        chatRepository.saveMessage(chatId, Role.USER, userRequest)
        chatRepository.saveMessage(chatId, Role.ASSISTANT, aiResponse)
    }

    suspend fun getAllMessages(chatId: Int) : List<Message> {
        return chatRepository.getMessagesByChatId(chatId).map { mapMessageEntityToMessage(it) }
    }
}