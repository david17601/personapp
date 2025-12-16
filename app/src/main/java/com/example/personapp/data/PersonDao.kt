package com.example.personapp.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query

@Dao
interface PersonDao {

    @Insert
    suspend fun insert(person: Person)

    @Query("SELECT * FROM persons")
    suspend fun getAll(): List<Person>

    @Delete
    suspend fun delete(person: Person)
}
