package com.indra.financeapp.data.dao

    import androidx.room.Dao
    import androidx.room.Insert
    import androidx.room.Query
    import com.indra.financeapp.data.entities.Transaction
    import kotlinx.coroutines.flow.Flow

@Dao
    interface TransactionDao {
        @Insert
        suspend fun insert(transaction: Transaction)

        @Query("SELECT * FROM transactions WHERE userId = :userId ORDER BY date DESC")
        fun getAllForUser(userId: Int): Flow<List<Transaction>>

        @Query("SELECT SUM(amount) FROM transactions WHERE userId = :userId AND type = 'income'")
        suspend fun getTotalIncome(userId: Int): Double

        // Serupa untuk expense, dll.
    }
