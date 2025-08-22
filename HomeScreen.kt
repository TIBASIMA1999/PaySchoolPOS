package com.payschool.pos.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun HomeScreen(onCash: () -> Unit, onHistory: () -> Unit, onSettings: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterVertically),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("PaySchool POS", fontSize = 32.sp, fontWeight = FontWeight.Bold)
        Button(onClick = onCash, modifier = Modifier.fillMaxWidth()) { Text("PAIEMENT CASH") }
        Button(onClick = onHistory, modifier = Modifier.fillMaxWidth()) { Text("HISTORIQUE") }
        Button(onClick = onSettings, modifier = Modifier.fillMaxWidth()) { Text("PARAMÈTRES") }
    }
}