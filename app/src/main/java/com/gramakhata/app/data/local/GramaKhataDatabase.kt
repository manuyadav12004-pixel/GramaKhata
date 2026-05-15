package com.gramakhata.app.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.gramakhata.app.data.local.dao.CustomerDao
import com.gramakhata.app.data.local.dao.TransactionDao
import com.gramakhata.app.data.local.entity.Customer
import com.gramakhata.app.data.local.entity.Transaction

@Database(
    entities = [Customer::class, Transaction::class],
    version = 1,
    exportSchema = false
)
abstract class GramaKhataDatabase : RoomDatabase() {
    abstract fun customerDao(): CustomerDao
    abstract fun transactionDao(): TransactionDao
}
