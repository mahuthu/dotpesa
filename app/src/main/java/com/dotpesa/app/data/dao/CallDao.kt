package com.dotpesa.app.data.dao
import androidx.room.*
import com.dotpesa.app.data.entity.CallEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface CallDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(call: CallEntity): Long

    @Query("SELECT * FROM calls ORDER BY startTime DESC")
    fun getAllCalls(): Flow<List<CallEntity>>

    @Query("SELECT * FROM calls WHERE status = :status ORDER BY startTime DESC")
    fun getCallsByStatus(status: String): Flow<List<CallEntity>>

    @Query("SELECT * FROM calls WHERE status IN (:statuses) ORDER BY startTime DESC")
    suspend fun getByStatusesSync(statuses: List<String>): List<CallEntity>

    @Update
    suspend fun update(call: CallEntity)
}
