package com.payschool.pos.ui.screens

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.payschool.pos.viewmodel.HistoryViewModel

@Composable
fun HistoryScreen(onBack: () -> Unit, vm: HistoryViewModel = viewModel()) {
    val items = vm.history.collectAsState(initial = emptyList())
    LazyColumn(Modifier = Modifier) {
        items(items.value) { p ->
            Text("Eleve ${p.studentId} - ${p.amount} - ${p.status}")
        }
        item { TextButton(onClick = onBack) { Text("Retour") } }
    }
}