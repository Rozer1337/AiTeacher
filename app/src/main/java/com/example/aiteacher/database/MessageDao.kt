package com.example.aiteacher.database

import androidx.room3.Dao
import androidx.room3.Delete
import androidx.room3.Insert
import androidx.room3.Query

@Dao
interface MessageDao {
    @Insert
    suspend fun insert(messageEntity: MessageEntity)

    @Delete
    suspend fun delete(messageEntity: MessageEntity)

    @Query("SELECT * FROM messages WHERE chatId=:chatId")
    fun getByChatId(chatId: Int) : List<MessageEntity>
}