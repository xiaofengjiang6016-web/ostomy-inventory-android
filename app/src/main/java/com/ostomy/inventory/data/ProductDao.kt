package com.ostomy.inventory.data

import androidx.room.*

@Dao
interface ProductDao {
    @Query("SELECT * FROM products ORDER BY name")
    suspend fun getAll(): List<Product>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(product: Product)

    @Delete
    suspend fun delete(product: Product)
}
