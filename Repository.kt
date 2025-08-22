package com.payschool.pos.repo

import android.content.Context
import androidx.room.Room
import com.payschool.pos.data.*
import com.payschool.pos.util.PinManager
import kotlinx.coroutines.flow.Flow

object Repository {
    private lateinit var db: AppDatabase

    fun init(ctx: Context) {
        if (!this::db.isInitialized) {
            db = Room.databaseBuilder(ctx, AppDatabase::class.java, "payschool.db")
                .fallbackToDestructiveMigration()
                .build()
        }
    }

    suspend fun ensureDefaultUser() {
        val u = db.userDao().first()
        if (u == null) {
            db.userDao().insert(UserEntity(username = "cashier", pinHash = PinManager.hash("1234")))
        }
    }

    fun history(): Flow<List<PaymentEntity>> = db.paymentDao().history()

    suspend fun addCashPayment(studentId: String, amount: Double): Boolean {
        if (studentId.isBlank() || amount <= 0.0) return false
        db.paymentDao().insert(PaymentEntity(studentId = studentId, amount = amount))
        return true
    }

    suspend fun pending(): List<PaymentEntity> = db.paymentDao().pending()
    suspend fun markSynced(id: Long, serverId: Long?) = db.paymentDao().updateSyncState(id, SyncState.SYNCED, serverId)
    suspend fun markFailed(id: Long) = db.paymentDao().updateSyncState(id, SyncState.FAILED, null)
}