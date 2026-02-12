package com.indra.financeapp.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.indra.financeapp.data.entities.Category

@Dao
interface CategoryDao {
    @Insert
    suspend fun insert(category: Category)

    @Query("SELECT * FROM categories")
    suspend fun getAll(): List<Category>
}