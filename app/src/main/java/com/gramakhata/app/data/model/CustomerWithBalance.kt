package com.gramakhata.app.data.model

import com.gramakhata.app.data.local.entity.Customer

data class CustomerWithBalance(
    val customer: Customer,
    val netBalance: Double,
    val totalCredit: Double,
    val totalPayment: Double,
    val lastTransactionDate: Long?
)
