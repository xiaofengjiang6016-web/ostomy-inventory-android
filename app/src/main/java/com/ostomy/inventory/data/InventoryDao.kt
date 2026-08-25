package com.ostomy.inventory.data

import androidx.room.*

@Dao
interface InventoryDao {
    @Query("SELECT * FROM inventory_items WHERE productId = :productId ORDER BY expiryDate ASC")
    suspend fun getByProduct(productId: String): List<InventoryItem>

    @Query("SELECT * FROM inventory_items ORDER BY expiryDate ASC")
    suspend fun getAll(): List<InventoryItem>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(item: InventoryItem)

    @Delete
    suspend fun delete(item: InventoryItem)
}
