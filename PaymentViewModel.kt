package com.payschool.pos.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.payschool.pos.repo.Repository
import kotlinx.coroutines.launch

class PaymentViewModel(app: Application) : AndroidViewModel(app) {
    init {
        Repository.init(app)
        viewModelScope.launch { Repository.ensureDefaultUser() }
    }

    fun addCashPayment(studentId: String, amount: Double): Boolean {
        var ok = true
        viewModelScope.launch {
            ok = Repository.addCashPayment(studentId, amount)
        }
        return ok
    }
}