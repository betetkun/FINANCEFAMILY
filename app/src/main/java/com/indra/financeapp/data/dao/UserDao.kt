package com.indra.financeapp.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.indra.financeapp.data.entities.User

@Dao
interface UserDao {
    @Insert
    suspend fun insert(user: User)

    @Query("SELECT * FROM users WHERE id = :id")
    suspend fun getUserById(id: Int): User?

    @Query("SELECT * FROM users WHERE username = :username AND password = :password")
    suspend fun login(username: String, password: String): User?
}