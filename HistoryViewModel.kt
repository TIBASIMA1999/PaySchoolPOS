package com.payschool.pos.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import com.payschool.pos.repo.Repository

class HistoryViewModel(app: Application) : AndroidViewModel(app) {
    init { Repository.init(app) }
    val history = Repository.history()
}