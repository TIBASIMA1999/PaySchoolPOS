package com.payschool.pos.sync

import android.content.Context
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import androidx.work.WorkManager
import androidx.work.OneTimeWorkRequestBuilder
import com.payschool.pos.repo.Repository
import com.payschool.pos.network.ApiClient
import com.payschool.pos.network.PaymentDTO

class SyncWorker(appContext: Context, params: WorkerParameters) : CoroutineWorker(appContext, params) {
    override suspend fun doWork(): Result {
        Repository.init(applicationContext)
        val pending = Repository.pending()
        val api = ApiClient.api()
        pending.forEach { p ->
            try {
                val resp = api.sendPayment(PaymentDTO(
                    studentId = p.studentId,
                    amount = p.amount,
                    method = p.method,
                    createdAt = p.createdAt
                ))
                Repository.markSynced(p.id, resp.serverId)
            } catch (e: Exception) {
                Repository.markFailed(p.id)
            }
        }
        return Result.success()
    }
}

object SyncScheduler {
    fun enqueueNow() {
        val req = OneTimeWorkRequestBuilder<SyncWorker>().build()
        WorkManager.getInstance().enqueue(req)
    }
}