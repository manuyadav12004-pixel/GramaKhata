package com.gramakhata.app.ui.viewmodel

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.gramakhata.app.data.local.entity.Customer
import com.gramakhata.app.data.local.entity.Transaction
import com.gramakhata.app.data.local.entity.TransactionType
import com.gramakhata.app.data.model.CustomerWithBalance
import com.gramakhata.app.data.repository.CustomerRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CustomerViewModel @Inject constructor(
    private val repository: CustomerRepository,
    savedStateHandle: SavedStateHandle
) : ViewModel() {
    
    private val customerId: Long = savedStateHandle.get<Long>("customerId") ?: 0L
    
    val customerWithBalance: StateFlow<CustomerWithBalance?> = repository
        .getCustomerWithBalance(customerId)
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = null
        )
    
    val transactions: StateFlow<List<Transaction>> = repository
        .getTransactionsByCustomer(customerId)
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )
    
    private val _uiState = MutableStateFlow<CustomerUiState>(CustomerUiState.Idle)
    val uiState: StateFlow<CustomerUiState> = _uiState
    
    fun addCredit(amount: Double, note: String?) {
        viewModelScope.launch {
            try {
                _uiState.value = CustomerUiState.Loading
                val transaction = Transaction(
                    customerId = customerId,
                    type = TransactionType.CREDIT,
                    amount = amount,
                    note = note
                )
                repository.insertTransaction(transaction)
                _uiState.value = CustomerUiState.Success("Credit added successfully")
            } catch (e: Exception) {
                _uiState.value = CustomerUiState.Error(e.message ?: "Failed to add credit")
            }
        }
    }
    
    fun addPayment(amount: Double, note: String?) {
        viewModelScope.launch {
            try {
                _uiState.value = CustomerUiState.Loading
                val transaction = Transaction(
                    customerId = customerId,
                    type = TransactionType.PAYMENT,
                    amount = amount,
                    note = note
                )
                repository.insertTransaction(transaction)
                _uiState.value = CustomerUiState.Success("Payment recorded successfully")
            } catch (e: Exception) {
                _uiState.value = CustomerUiState.Error(e.message ?: "Failed to record payment")
            }
        }
    }
    
    fun deleteTransaction(transaction: Transaction) {
        viewModelScope.launch {
            try {
                repository.deleteTransaction(transaction)
                _uiState.value = CustomerUiState.Success("Transaction deleted")
            } catch (e: Exception) {
                _uiState.value = CustomerUiState.Error(e.message ?: "Failed to delete")
            }
        }
    }
    
    fun resetUiState() {
        _uiState.value = CustomerUiState.Idle
    }
}

sealed class CustomerUiState {
    object Idle : CustomerUiState()
    object Loading : CustomerUiState()
    data class Success(val message: String) : CustomerUiState()
    data class Error(val message: String) : CustomerUiState()
}
