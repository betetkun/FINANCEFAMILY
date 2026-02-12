package com.indra.financeapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.indra.financeapp.ui.screens.HomeScreen
import com.indra.financeapp.ui.screens.LoginScreen
import com.indra.financeapp.ui.theme.FinanceAppTheme
// Import lainnya

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            FinanceAppTheme {  // Theme custom
                val navController = rememberNavController()
                NavHost(navController = navController, startDestination = "login") {
                    composable("login") { LoginScreen(navController) }
                    composable("home") { HomeScreen(navController) }
                    // Tambah route lain: add_transaction, budget, report
                }
            }
        }
    }
}