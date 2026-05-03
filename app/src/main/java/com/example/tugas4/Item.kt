package com.example.tugas4

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "items")
data class Item(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val namaBarang: String,
    val jumlah: Int,
    val kondisi: String
)
