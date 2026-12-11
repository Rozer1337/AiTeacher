package com.example.aiteacher.database

import androidx.room3.Entity
import androidx.room3.PrimaryKey

@Entity(tableName = "chats")
data class ChatEntity(
    @PrimaryKey(autoGenerate = true) val id : Int = 0,
    val bookId : Int,
    val name : String,
    val date : Long
)
