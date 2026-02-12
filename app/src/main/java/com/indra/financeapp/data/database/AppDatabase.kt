package com.indra.financeapp.data.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.indra.financeapp.data.dao.CategoryDao
import com.indra.financeapp.data.dao.TransactionDao
import com.indra.financeapp.data.dao.UserDao
import com.indra.financeapp.data.entities.Category
import com.indra.financeapp.data.entities.Transaction
import com.indra.financeapp.data.entities.User
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Database(entities = [User::class, Category::class, Transaction::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {

    abstract fun userDao(): UserDao
    abstract fun categoryDao(): CategoryDao
    abstract fun transactionDao(): TransactionDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "finance_local.db"
                )
                    // .fallbackToDestructiveMigration() // hanya untuk dev, hapus di produksi
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}