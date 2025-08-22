package com.payschool.pos.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.payschool.pos.util.PinManager

@Composable
fun PinScreen(onSuccess: () -> Unit) {
    var pin by remember { mutableStateOf("") }
    var error by remember { mutableStateOf<String?>(null) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("PaySchool POS", fontSize = 34.sp, fontWeight = FontWeight.Bold, textAlign = TextAlign.Center)
        Spacer(Modifier.height(24.dp))
        Text("Enter PIN")
        Spacer(Modifier.height(8.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            repeat(4) {
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .background(
                            if (pin.length > it) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surfaceVariant,
                            RoundedCornerShape(50)
                        )
                )
            }
        }
        Spacer(Modifier.height(16.dp))
        Button(
            onClick = {
                if (PinManager.verify(pin)) onSuccess() else error = "PIN incorrect"
            },
            enabled = pin.length == 4,
            modifier = Modifier.fillMaxWidth()
        ) { Text("LOGIN") }

        TextButton(onClick = { /* TODO: reset flow */ }) { Text("Forgot PIN?") }

        Spacer(Modifier.height(12.dp))
        if (error != null) Text(error!!, color = MaterialTheme.colorScheme.error)

        // Dummy keypad for demo (0-9) - enter digits by tapping
        Spacer(Modifier.height(16.dp))
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            val rows = listOf(listOf("1","2","3"), listOf("4","5","6"), listOf("7","8","9"), listOf("0"))
            rows.forEach { r ->
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    r.forEach { d ->
                        OutlinedButton(onClick = { if (pin.length < 4) pin += d }) { Text(d) }
                    }
                }
                Spacer(Modifier.height(8.dp))
            }
            OutlinedButton(onClick = { if (pin.isNotEmpty()) pin = pin.dropLast(1) }) { Text("Backspace") }
        }
    }
}