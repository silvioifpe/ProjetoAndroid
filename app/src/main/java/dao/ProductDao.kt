package com.example.appsilvio.dao

import androidx.lifecycle.LiveData

interface ProductDao {
        @Query("SELECT * FROM products ORDER BY id DESC")
        fun getAll(): LiveData<List<Product>>

        @Insert(onConflict = OnConflictStrategy.REPLACE)
        suspend fun insert(product: Product): Long

        @Delete
        suspend fun delete(product: Product)

        @Query("DELETE FROM products")
        suspend fun clearAll()
    }
}