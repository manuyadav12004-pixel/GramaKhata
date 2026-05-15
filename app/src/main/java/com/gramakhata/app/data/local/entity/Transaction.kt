package com.gramakhata.app.data.local.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "transactions",
    foreignKeys = [
        ForeignKey(
            entity = Customer::class,
            parentColumns = ["customerId"],
            childColumns = ["customerId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index("customerId")]
)
data class Transaction(
    @PrimaryKey(autoGenerate = true)
    val txnId: Long = 0,
    val customerId: Long,
    val type: TransactionType,
    val amount: Double,
    val note: String? = null,
    val timestamp: Long = System.currentTimeMillis()
)

enum class TransactionType {
    CREDIT,  // Give / Koduvudu
    PAYMENT  // Take / Tegedukolluvudu
}
