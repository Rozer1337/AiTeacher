package com.example.aiteacher.domain

import com.example.aiteacher.model.Book
import com.example.aiteacher.model.Chat
import com.example.aiteacher.model.Utility.mapChatEntityToChat
import com.example.aiteacher.model.Utility.mapEntityBookToBook
import com.example.aiteacher.repository.BookRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class BookInteractor(
    private val bookRepository : BookRepository
) {
    fun getBookById(bookId : Int) : Book {
        return mapEntityBookToBook(bookRepository.getBookById(bookId))
    }

    fun getChatsByBook(bookId: Int) : Flow<List<Chat>> {
        return bookRepository.getChatsByBook(bookId).map { it.map { mapChatEntityToChat(it) } }
    }
}