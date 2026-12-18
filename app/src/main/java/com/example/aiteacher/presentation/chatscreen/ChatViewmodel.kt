package com.example.aiteacher.presentation.chatscreen

import android.content.Context
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import com.example.aiteacher.app.ChatScreenRoute
import com.example.aiteacher.domain.ChatInteractor
import com.example.aiteacher.model.Utility.uriToBase64
import com.example.aiteacher.presentation.chatscreen.model.ChatScreenState
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class ChatViewmodel(
    val chatInteractor : ChatInteractor,
    val savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val _chatScreenState = MutableStateFlow(ChatScreenState())
    val chatScreenState = _chatScreenState.asStateFlow()

    private val bookId = savedStateHandle.toRoute<ChatScreenRoute>().bookId
    private var chatId = savedStateHandle.toRoute<ChatScreenRoute>().chatId
    fun sendRequest(userRequest: String, context: Context) {
        if (chatId==null) {
            sendFirstRequest(userRequest, context, bookId)
        } else {
            sendRequest(chatId!!, userRequest, bookId, context)
        }
    }

    private fun sendFirstRequest(userRequest : String, context : Context, bookId : Int) {
        viewModelScope.launch {
            withContext(Dispatchers.IO) {
                val book = chatInteractor.getBookById(bookId)
                val uri = chatInteractor.getUriByFileName(context, book.fileName)
                val base64 = uriToBase64(uri, context.contentResolver)
                val response = chatInteractor.sendFirstRequest(userRequest, base64)
                response.fold(
                    onSuccess = {
                        println("first request $it")
                        chatId = chatInteractor.createChat(userRequest, it, "chat name", bookId)
                    },
                    onFailure = {
                        println("request error: ${it.message}")
                    }
                )

            }
        }
    }

    private fun sendRequest(chatId: Int, userRequest: String, bookId: Int, context: Context) {
        viewModelScope.launch {
            withContext(Dispatchers.IO) {
                val book = chatInteractor.getBookById(bookId)
                val uri = chatInteractor.getUriByFileName(context, book.fileName)
                val base64 = uriToBase64(uri, context.contentResolver)
                val response = chatInteractor.sendRequest(userRequest,base64,chatId)
                response.fold(
                    onSuccess = {
                        chatInteractor.saveMessage(userRequest, it, chatId)
                    },
                    onFailure = {
                        println("request error: ${it.message}")
                    }
                )
            }
        }
    }

    fun onPromptTextFieldUpdated(text : String) {
        _chatScreenState.update {
            it.copy(
                promptText = text
            )
        }
    }
}