package com.dotpesa.app.data.entity
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "sms")
data class SmsEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val sender: String,
    val message: String,
    val receivedDate: Long,
    var uploadedDate: Long? = null,
    var status: String = "PENDING"
)
