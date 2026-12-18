package com.example.aiteacher.repository

import com.example.aiteacher.database.BookDao
import com.example.aiteacher.database.BookEntity
import com.example.aiteacher.database.ChatDao
import com.example.aiteacher.database.ChatEntity
import kotlinx.coroutines.flow.Flow

class BookRepository(
    private val bookDao: BookDao,
    private val chatDao: ChatDao
) {
    fun getBookById(bookId : Int) : BookEntity {
        return bookDao.getById(bookId)
    }

    fun getChatsByBook(bookId: Int) : Flow<List<ChatEntity>> {
        return chatDao.getChatsByBook(bookId)
    }
}