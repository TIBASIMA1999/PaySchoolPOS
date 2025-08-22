package com.payschool.pos.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.payschool.pos.viewmodel.PaymentViewModel

@Composable
fun PaymentScreen(onBack: () -> Unit, vm: PaymentViewModel = viewModel()) {
    var studentId by remember { mutableStateOf("") }
    var amount by remember { mutableStateOf("") }
    var message by remember { mutableStateOf<String?>(null) }

    Column(Modifier.fillMaxSize().padding(24.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("Paiement cash")
        OutlinedTextField(value = studentId, onValueChange = { studentId = it }, label = { Text("ID élève") })
        OutlinedTextField(value = amount, onValueChange = { amount = it }, label = { Text("Montant") })
        Button(onClick = {
            val ok = vm.addCashPayment(studentId.trim(), amount.trim().toDoubleOrNull() ?: 0.0)
            message = if (ok) "Paiement enregistré (en attente de synchro)" else "Erreur de saisie"
        }, enabled = studentId.isNotBlank() && amount.isNotBlank(), modifier = Modifier.fillMaxWidth()) {
            Text("CONFIRMER")
        }
        message?.let { Text(it) }
        TextButton(onClick = onBack) { Text("Retour") }
    }
}