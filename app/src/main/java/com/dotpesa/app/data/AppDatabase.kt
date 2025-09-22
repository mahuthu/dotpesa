package com.dotpesa.app.data
import androidx.room.Database
import androidx.room.RoomDatabase
import com.dotpesa.app.data.dao.CallDao
import com.dotpesa.app.data.dao.SmsDao
import com.dotpesa.app.data.entity.CallEntity
import com.dotpesa.app.data.entity.SmsEntity

@Database(entities = [CallEntity::class, SmsEntity::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun callDao(): CallDao
    abstract fun smsDao(): SmsDao
}
