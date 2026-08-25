package com.ostomy.inventory.data

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.*

@Entity(tableName = "transactions")
data class Transaction(
    @PrimaryKey val id: String = UUID.randomUUID().toString(),
    val type: String, // IN / OUT / TRANSFER / ADJUST
    val inventoryItemId: String?,
    val productId: String,
    val quantity: Int,
    val operator: String? = null,
    val timestamp: Long = System.currentTimeMillis(),
    val notes: String? = null
)
