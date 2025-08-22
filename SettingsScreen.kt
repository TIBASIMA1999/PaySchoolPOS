package com.payschool.pos.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.payschool.pos.sync.SyncScheduler

@Composable
fun SettingsScreen(onBack: () -> Unit) {
    var baseUrl by remember { mutableStateOf("http://10.0.2.2:8000") }
    Column(Modifier.fillMaxSize().padding(24.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("Paramètres")
        OutlinedTextField(value = baseUrl, onValueChange = { baseUrl = it }, label = { Text("API Base URL") })
        Button(onClick = { SyncScheduler.enqueueNow() }, modifier = Modifier.fillMaxWidth()) {
            Text("Synchroniser maintenant")
        }
        TextButton(onClick = onBack) { Text("Retour") }
    }
}