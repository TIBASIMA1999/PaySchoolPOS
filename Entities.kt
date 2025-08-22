package com.payschool.pos.data

import androidx.room.*
import kotlinx.coroutines.flow.Flow
import java.util.*

enum class SyncState { PENDING, SYNCED, FAILED }

@Entity(tableName = "users")
data class UserEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val username: String,
    val pinHash: String
)

@Entity(tableName = "students")
data class StudentEntity(
    @PrimaryKey val id: String,
    val firstName: String,
    val lastName: String,
    val balance: Double,
    val updatedAt: Long
)

@Entity(tableName = "payments")
data class PaymentEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val serverId: Long? = null,
    val studentId: String,
    val amount: Double,
    val method: String = "Cash",
    val createdAt: Long = System.currentTimeMillis(),
    val status: String = "created",
    val syncState: SyncState = SyncState.PENDING
)

@Dao
interface UserDao {
    @Query("SELECT * FROM users LIMIT 1")
    suspend fun first(): UserEntity?

    @Insert
    suspend fun insert(u: UserEntity)
}

@Dao
interface StudentDao {
    @Query("SELECT * FROM students WHERE id = :id")
    suspend fun getById(id: String): StudentEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertAll(list: List<StudentEntity>)
}

@Dao
interface PaymentDao {
    @Query("SELECT * FROM payments ORDER BY createdAt DESC")
    fun history(): Flow<List<PaymentEntity>>

    @Insert
    suspend fun insert(p: PaymentEntity)

    @Query("SELECT * FROM payments WHERE syncState != 'SYNCED'")
    suspend fun pending(): List<PaymentEntity>

    @Query("UPDATE payments SET syncState = :state, serverId = :serverId WHERE id = :id")
    suspend fun updateSyncState(id: Long, state: SyncState, serverId: Long?)
}

@Database(entities = [UserEntity::class, StudentEntity::class, PaymentEntity::class], version = 1)
abstract class AppDatabase : RoomDatabase() {
    abstract fun userDao(): UserDao
    abstract fun studentDao(): StudentDao
    abstract fun paymentDao(): PaymentDao
}