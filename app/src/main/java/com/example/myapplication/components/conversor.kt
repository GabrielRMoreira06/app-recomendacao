package com.example.myapplication.components

import androidx.room.TypeConverter
import com.example.myapplication.api.AnimeData
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class IntListConverter {
    @TypeConverter
    fun fromIntList(value: List<Int>): String {
        val type = object : TypeToken<List<Int>>() {}.type
        return Gson().toJson(value, type)
    }

    @TypeConverter
    fun toIntList(value: String): List<Int> {
        val type = object : TypeToken<List<Int>>() {}.type
        return Gson().fromJson(value, type)
    }
}