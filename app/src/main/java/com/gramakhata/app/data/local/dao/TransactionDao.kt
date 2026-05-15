package com.gramakhata.app.data.local.dao

import androidx.room.*
import com.gramakhata.app.data.local.entity.Transaction
import com.gramakhata.app.data.local.entity.TransactionType
import kotlinx.coroutines.flow.Flow

@Dao
interface TransactionDao {
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTransaction(transaction: Transaction): Long
    
    @Delete
    suspend fun deleteTransaction(transaction: Transaction)
    
    @Query("SELECT * FROM transactions WHERE customerId = :customerId ORDER BY timestamp DESC")
    fun getTransactionsByCustomer(customerId: Long): Flow<List<Transaction>>
    
    @Query("SELECT * FROM transactions ORDER BY timestamp DESC")
    fun getAllTransactions(): Flow<List<Transaction>>
    
    @Query("SELECT SUM(amount) FROM transactions WHERE customerId = :customerId AND type = :type")
    suspend fun getSumByCustomerAndType(customerId: Long, type: TransactionType): Double?
    
    @Query("SELECT * FROM transactions WHERE DATE(timestamp/1000, 'unixepoch') = DATE('now') ORDER BY timestamp DESC")
    fun getTodayTransactions(): Flow<List<Transaction>>
}
