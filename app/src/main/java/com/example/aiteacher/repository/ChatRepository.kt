package com.example.aiteacher.repository

import android.content.Context
import android.net.Uri
import com.example.aiteacher.database.BookDao
import com.example.aiteacher.database.BookEntity
import com.example.aiteacher.database.ChatDao
import com.example.aiteacher.database.ChatEntity
import com.example.aiteacher.database.MessageDao
import com.example.aiteacher.database.MessageEntity
import com.example.aiteacher.model.Role
import java.io.File

class ChatRepository(
    val messageDao : MessageDao,
    val chatDao: ChatDao,
    val bookDao : BookDao
) {
    fun getPdfUri(context: Context, fileName : String): Uri {
        val dir = File(context.filesDir, "books")
        val file = File(dir, "$fileName.pdf")
        return Uri.fromFile(file)
    }

    fun getBookById(bookId: Int) : BookEntity {
         return bookDao.getById(bookId)
    }

    suspend fun createChat(bookId: Int, name : String) : Int {
        return chatDao.insert(
            ChatEntity(
                bookId = bookId,
                name = name,
                date = System.currentTimeMillis()
            )
        ).toInt()
    }

    suspend fun saveMessage(chatId : Int, role : Role, content: String) {
        messageDao.insert(
            MessageEntity(
                chatId = chatId,
                role = role,
                content = content
            )
        )
    }

    suspend fun getMessagesByChatId(chatId: Int) : List<MessageEntity> {
        return messageDao.getByChatId(chatId)
    }
}