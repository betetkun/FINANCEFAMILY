package com.indra.financeapp.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.indra.financeapp.viewmodel.FinanceViewModel
import java.text.NumberFormat
import java.util.*

@Composable
fun HomeScreen(
    navController: NavController,
    viewModel: FinanceViewModel
) {
    val transactions by viewModel.transactions.collectAsState()
    val income by viewModel.totalIncome.collectAsState()
    val expense by viewModel.totalExpense.collectAsState()
    val balance = income - expense

    val formatter = NumberFormat.getCurrencyInstance(Locale("id", "ID"))

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {

        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("Saldo Saat Ini", style = MaterialTheme.typography.titleMedium)
                Text(
                    formatter.format(balance),
                    style = MaterialTheme.typography.headlineLarge
                )
                Row {
                    Text("Pemasukan: ${formatter.format(income)}")
                    Spacer(Modifier.width(16.dp))
                    Text("Pengeluaran: ${formatter.format(expense)}")
                }
            }
        }

        Spacer(Modifier.height(24.dp))

        Text("Transaksi Terbaru", style = MaterialTheme.typography.titleMedium)

        LazyColumn {
            items(transactions) { txn ->
                ListItem(
                    headlineContent = { Text(txn.description) },
                    supportingContent = { Text(formatter.format(txn.amount)) },
                    trailingContent = { Text(if (txn.type == "income") "+" else "-") }
                )
            }
        }

        Spacer(Modifier.weight(1f))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            Button(onClick = { navController.navigate("add_transaction") }) {
                Text("Tambah")
            }
            Button(onClick = { /* TODO: export */ }) {
                Text("Export")
            }
            Button(onClick = { /* TODO: import */ }) {
                Text("Import")
            }
        }
    }
}