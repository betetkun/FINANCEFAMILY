package com.indra.financeapp.viewmodel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import com.indra.financeapp.data.dao.TransactionDao
import com.indra.financeapp.data.entities.Transaction

    class FinanceViewModel(private val transactionDao: TransactionDao) : ViewModel() {
        val transactions = transactionDao.getAllForUser(1)  // Ganti dengan userId dinamis

        fun addTransaction(txn: Transaction) {
            viewModelScope.launch {
                transactionDao.insert(txn)
            }
        }
        // Tambah method untuk total, etc.
    }
