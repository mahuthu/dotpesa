package com.dotpesa.app

import android.app.Application
import androidx.room.Room
import com.dotpesa.app.data.AppDatabase

class DotPesaApp : Application() {
    companion object {
        lateinit var instance: DotPesaApp
            private set
        lateinit var database: AppDatabase
            private set
    }
    override fun onCreate() {
        super.onCreate()
        instance = this
        database = Room.databaseBuilder(applicationContext, AppDatabase::class.java, "dotpesa_db").fallbackToDestructiveMigration().build()
    }
}
