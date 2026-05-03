package com.example.tugas4

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface ItemDao {
    @Insert
    suspend fun insert(item: Item)

    @Query("SELECT * FROM items ORDER BY id DESC")
    suspend fun getAll(): List<Item>
}
