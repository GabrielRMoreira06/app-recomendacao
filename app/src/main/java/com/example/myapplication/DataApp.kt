package com.example.myapplication

import android.app.Application
import androidx.room.Room
import kotlin.getValue
import kotlin.jvm.java
import com.example.myapplication.database.AppDatabase

class DataApp: Application(){

    val db by lazy{
        Room.databaseBuilder(
            this,
            AppDatabase::class.java,
            "loginData"
        ).build()
    }
}