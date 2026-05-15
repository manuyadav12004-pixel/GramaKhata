package com.gramakhata.app.data.repository

import com.gramakhata.app.data.local.dao.CustomerDao
import com.gramakhata.app.data.local.dao.TransactionDao
import com.gramakhata.app.data.local.entity.Customer
import com.gramakhata.app.data.local.entity.Transaction
import com.gramakhata.app.data.local.entity.TransactionType
import com.gramakhata.app.data.model.CustomerWithBalance
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class CustomerRepository @Inject constructor(
    private val customerDao: CustomerDao,
    private val transactionDao: TransactionDao
) {
    
    fun getAllCustomersWithBalance(): Flow<List<CustomerWithBalance>> {
        return combine(
            customerDao.getAllCustomers(),
            transactionDao.getAllTransactions()
        ) { customers, transactions ->
            customers.map { customer ->
                val customerTransactions = transactions.filter { it.customerId == customer.customerId }
                val totalCredit = customerTransactions
                    .filter { it.type == TransactionType.CREDIT }
                    .sumOf { it.amount }
                val totalPayment = customerTransactions
                    .filter { it.type == TransactionType.PAYMENT }
                    .sumOf { it.amount }
                val lastTransaction = customerTransactions.maxByOrNull { it.timestamp }
                
                CustomerWithBalance(
                    customer = customer,
                    netBalance = totalCredit - totalPayment,
                    totalCredit = totalCredit,
                    totalPayment = totalPayment,
                    lastTransactionDate = lastTransaction?.timestamp
                )
            }
        }
    }
    
    fun getCustomerWithBalance(customerId: Long): Flow<CustomerWithBalance?> {
        return combine(
            customerDao.getCustomerById(customerId),
            transactionDao.getTransactionsByCustomer(customerId)
        ) { customer, transactions ->
            customer?.let {
                val totalCredit = transactions
                    .filter { it.type == TransactionType.CREDIT }
                    .sumOf { it.amount }
                val totalPayment = transactions
                    .filter { it.type == TransactionType.PAYMENT }
                    .sumOf { it.amount }
                val lastTransaction = transactions.maxByOrNull { it.timestamp }
                
                CustomerWithBalance(
                    customer = it,
                    netBalance = totalCredit - totalPayment,
                    totalCredit = totalCredit,
                    totalPayment = totalPayment,
                    lastTransactionDate = lastTransaction?.timestamp
                )
            }
        }
    }
    
    suspend fun insertCustomer(customer: Customer): Long {
        return customerDao.insertCustomer(customer)
    }
    
    suspend fun updateCustomer(customer: Customer) {
        customerDao.updateCustomer(customer)
    }
    
    suspend fun deleteCustomer(customer: Customer) {
        customerDao.deleteCustomer(customer)
    }
    
    fun searchCustomers(query: String): Flow<List<Customer>> {
        return customerDao.searchCustomers(query)
    }
    
    fun getTransactionsByCustomer(customerId: Long): Flow<List<Transaction>> {
        return transactionDao.getTransactionsByCustomer(customerId)
    }
    
    suspend fun insertTransaction(transaction: Transaction): Long {
        return transactionDao.insertTransaction(transaction)
    }
    
    suspend fun deleteTransaction(transaction: Transaction) {
        transactionDao.deleteTransaction(transaction)
    }
    
    fun getTodayTransactions(): Flow<List<Transaction>> {
        return transactionDao.getTodayTransactions()
    }
}
