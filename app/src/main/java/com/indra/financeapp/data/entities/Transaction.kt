package com.indra.financeapp.data.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

    @Entity(tableName = "transactions")
    data class Transaction(
        @PrimaryKey(autoGenerate = true)
        val id: Int = 0,
        val userId: Int,
        val categoryId: Int,
        val amount: Double,
        val type: String,  // "income" or "expense"
        val description: String,
        val date: Long  // System.currentTimeMillis()
    )
