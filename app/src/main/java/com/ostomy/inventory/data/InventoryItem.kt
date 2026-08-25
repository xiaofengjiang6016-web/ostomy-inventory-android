package com.ostomy.inventory.data

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.*

@Entity(tableName = "inventory_items")
data class InventoryItem(
    @PrimaryKey val id: String = UUID.randomUUID().toString(),
    val productId: String,
    val lotNumber: String? = null,
    val quantity: Int = 0,
    val unit: String? = null,
    val expiryDate: Long? = null,
    val location: String? = null,
    val notes: String? = null,
    val photoPath: String? = null,
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis()
)
