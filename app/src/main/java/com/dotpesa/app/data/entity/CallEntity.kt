package com.dotpesa.app.data.entity
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "calls")
data class CallEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val callerId: String,
    val callType: String,
    val startTime: Long,
    val endTime: Long? = null,
    var status: String = "PENDING"
)
