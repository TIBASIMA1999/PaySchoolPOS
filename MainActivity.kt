package com.payschool.pos

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.payschool.pos.ui.screens.*
import com.payschool.pos.ui.theme.PaySchoolTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            PaySchoolTheme {
                Surface(color = MaterialTheme.colorScheme.background) {
                    AppNav()
                }
            }
        }
    }
}

@Composable
fun AppNav() {
    val nav = rememberNavController()
    NavHost(navController = nav, startDestination = "pin") {
        composable("pin") { PinScreen(onSuccess = { nav.navigate("home") { popUpTo("pin") { inclusive = true } } }) }
        composable("home") { HomeScreen(
            onCash = { nav.navigate("payment") },
            onHistory = { nav.navigate("history") },
            onSettings = { nav.navigate("settings") }
        ) }
        composable("payment") { PaymentScreen(onBack = { nav.popBackStack() }) }
        composable("history") { HistoryScreen(onBack = { nav.popBackStack() }) }
        composable("settings") { SettingsScreen(onBack = { nav.popBackStack() }) }
    }
}