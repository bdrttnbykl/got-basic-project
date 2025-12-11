package com.example.myapplication3

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "character_table")
data class CharacterEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val name: String,
    val description: String,
    val detail: String,

    val house: String,
    val titles: String,
    val born: String,
    val death: String,
    val quotes: String,

    val image: String
)

