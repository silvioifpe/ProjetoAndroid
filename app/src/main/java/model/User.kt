package com.example.appsilvio.model

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "user")
data class User(
    @PrimaryKey(autoGenerate = true)
    val number: Int = 0,

    @ColumnInfo(name = "first_name")
    val name: String,

    @ColumnInfo(name = "last_name")
    val adrees: String
)