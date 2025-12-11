package com.example.myapplication3

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface CharacterDao {

    @Insert
    suspend fun insertCharacter(character: CharacterEntity)

    @Insert
    suspend fun insertAll(characters: List<CharacterEntity>)

    @Query("SELECT * FROM character_table")
    suspend fun getAllCharacters(): List<CharacterEntity>

    @Query("SELECT COUNT(*) FROM character_table")
    suspend fun getCount(): Int


    @Query("SELECT * FROM character_table WHERE house = :houseName")
    suspend fun getCharactersByHouse(houseName: String): List<CharacterEntity>

    @Query("SELECT * FROM character_table WHERE house LIKE '%' || :houseName || '%'")
    suspend fun getCharactersByHouseLike(houseName: String): List<CharacterEntity>

}
