package com.ostomy.inventory.data

import android.content.Context

class Repository private constructor(private val db: AppDatabase) {

    private val productDao = db.productDao()
    private val inventoryDao = db.inventoryDao()
    private val transactionDao = db.transactionDao()

    suspend fun getProducts() = productDao.getAll()
    suspend fun insertProduct(p: Product) = productDao.insert(p)

    suspend fun getInventoryByProduct(productId: String) = inventoryDao.getByProduct(productId)
    suspend fun insertInventory(item: InventoryItem) = inventoryDao.insert(item)

    suspend fun insertTransaction(tx: Transaction) = transactionDao.insert(tx)

    companion object {
        @Volatile
        private var INSTANCE: Repository? = null

        fun getInstance(context: Context): Repository {
            return INSTANCE ?: synchronized(this) {
                val db = AppDatabase.getInstance(context)
                val repo = Repository(db)
                INSTANCE = repo
                repo
            }
        }
    }
}
