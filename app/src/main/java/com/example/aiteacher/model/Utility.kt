package com.example.aiteacher.model

import android.content.ContentResolver
import android.net.Uri
import android.util.Base64
import com.example.aiteacher.database.BookEntity
import com.example.aiteacher.database.ChatEntity
import com.example.aiteacher.database.MessageEntity
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

object Utility {
    fun byteToMByte(byte : Long) : Long {
        return (byte / 1048576)
    }

    fun uriToBase64(uri: Uri, contentResolver: ContentResolver) : String {
        val bytes = contentResolver.openInputStream(uri)?.use {
            it.readBytes()
        }
        val base64 = Base64.encodeToString(bytes, Base64.NO_WRAP)
        return base64
    }

    fun mapBookToBookEntity(book: Book) : BookEntity {
        return BookEntity(
            id = book.id,
            grade = book.grade,
            name = book.name,
            paragraphCount = book.paragraphCount,
            subject = book.subject,
            chatCount = book.chatCount,
            pageCount = book.pageCount,
            fileName = book.fileName
        )
    }

    fun mapEntityBookToBook(bookEntity: BookEntity) : Book {
        return Book(
            id = bookEntity.id,
            grade = bookEntity.grade,
            name = bookEntity.name,
            paragraphCount = bookEntity.paragraphCount,
            chatCount = bookEntity.chatCount,
            pageCount = bookEntity.pageCount,
            subject = bookEntity.subject,
            fileName = bookEntity.fileName
        )
    }

    fun mapChatEntityToChat(chatEntity: ChatEntity) : Chat {
        return Chat(
            id = chatEntity.id,
            bookId = chatEntity.bookId,
            name = chatEntity.name,
            date = chatEntity.date,
        )
    }

    fun timeFormat(timestamp: Long): String {
        return SimpleDateFormat("d MMM", Locale.getDefault())
            .format(Date(timestamp))
    }

    fun mapMessageEntityToMessage(messageEntity: MessageEntity) : Message {
        return Message(
            role = messageEntity.role,
            content = messageEntity.content
        )
    }
}