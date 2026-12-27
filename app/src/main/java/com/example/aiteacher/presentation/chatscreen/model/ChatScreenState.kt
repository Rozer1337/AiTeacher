package com.example.aiteacher.presentation.chatscreen.model

import com.example.aiteacher.model.Message

data class ChatScreenState(
    val promptText : String = "",
    val messages : List<Message> = listOf()
)
