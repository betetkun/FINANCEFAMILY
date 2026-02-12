package com.indra.financeapp.data.entities
import androidx.room.Entity
import androidx.room.PrimaryKey


    @Entity(tableName = "users")
    data class User(
        @PrimaryKey (autoGenerate = true)
        val id: Int = 0,            // 1 atau 2
        val username: String,
        val password: String                // plain text → nanti di-hash
    )