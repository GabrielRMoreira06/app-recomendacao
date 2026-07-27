package com.example.myapplication.database

import androidx.room.Dao
import androidx.room.Database
import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.Query
import androidx.room.Insert
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.example.myapplication.api.AnimeData
import com.example.myapplication.components.IntListConverter

@Entity(tableName = "Users")
data class User(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val name: String,
    val password: String,
    val selectedIdList: List<Int> = emptyList()
)

@Dao
interface DataDao {
    @Insert
    suspend fun insertUser(user: User)

    @Query("UPDATE Users SET selectedIdList = :selectedIdList WHERE id = :userId")
    suspend fun updateSelectedIdList(userId: Int, selectedIdList: List<Int>)

    @Query("SELECT * FROM Users WHERE name = :userName LIMIT 1") //ver se o nome ja ta cadastrado
    suspend fun getUserByName(userName: String): User?


    @Query("SELECT * FROM Users WHERE name = :userName AND password = :userPassword LIMIT 1") // verificar login
    suspend fun checkUser(userName: String, userPassword: String): User?
}


@Database(entities = [User::class], version = 1, exportSchema = false)
@TypeConverters(IntListConverter::class)
abstract class AppDatabase : RoomDatabase() {
    abstract fun dataDao(): DataDao
}
