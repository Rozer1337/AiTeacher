package com.example.aiteacher.database

import androidx.room3.Entity
import androidx.room3.PrimaryKey
import com.example.aiteacher.model.Role

@Entity(tableName = "messages")
data class MessageEntity(
    @PrimaryKey(autoGenerate = true) val id : Int = 0,
    val chatId : Int,
    val role : Role,
    val content : String
)
