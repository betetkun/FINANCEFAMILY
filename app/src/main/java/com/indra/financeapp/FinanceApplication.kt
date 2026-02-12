package com.indra.financeapp

import android.app.Application
import com.indra.financeapp.data.database.AppDatabase
import com.indra.financeapp.data.entities.Category
import com.indra.financeapp.data.entities.User
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class FinanceApplication : Application() {

    lateinit var database: AppDatabase
        private set

    override fun onCreate() {
        super.onCreate()
        database = AppDatabase.getDatabase(this)

        // Jalankan sekali saja saat database baru dibuat
        CoroutineScope(Dispatchers.IO).launch {
            val userDao = database.userDao()
            val categoryDao = database.categoryDao()

            // Cek jika user kosong → tambah default user
            if (userDao.getUserById(1) == null) {
                userDao.insert(User(id = 1, username = "indra", password = "123"))
                userDao.insert(User(id = 2, username = "pasangan", password = "123"))
            }

            // Tambah kategori default jika kosong
            if (categoryDao.getAll().isEmpty()) {
                categoryDao.insert(Category(name = "Gaji", type = "income"))
                categoryDao.insert(Category(name = "Hadiah", type = "income"))
                categoryDao.insert(Category(name = "Makanan", type = "expense"))
                categoryDao.insert(Category(name = "Transportasi", type = "expense"))
                categoryDao.insert(Category(name = "Belanja", type = "expense"))
            }
        }
    }
}