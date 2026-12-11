package com.example.aiteacher.database

import androidx.room3.Dao
import androidx.room3.Delete
import androidx.room3.Insert
import androidx.room3.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface ChatDao {
    @Insert
    suspend fun insert(chatEntity: ChatEntity) : Long

    @Delete
    suspend fun delete(chatEntity: ChatEntity)

    @Query("SELECT * FROM chats WHERE id=:id")
    fun getById(id: Int) : ChatEntity

    @Query("SELECT * FROM chats WHERE bookId=:bookId")
    fun getChatsByBook(bookId : Int): Flow<List<ChatEntity>>
}