package com.dotpesa.app.data.dao
import androidx.room.*
import com.dotpesa.app.data.entity.SmsEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface SmsDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(sms: SmsEntity): Long

    @Query("SELECT * FROM sms ORDER BY receivedDate DESC")
    fun getAllSms(): Flow<List<SmsEntity>>

    @Query("SELECT * FROM sms WHERE status = :status ORDER BY receivedDate DESC")
    fun getSmsByStatus(status: String): Flow<List<SmsEntity>>

    @Query("SELECT * FROM sms WHERE status IN (:statuses) ORDER BY receivedDate DESC")
    suspend fun getByStatusesSync(statuses: List<String>): List<SmsEntity>

    @Update
    suspend fun update(sms: SmsEntity)
}
