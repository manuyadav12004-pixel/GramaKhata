package com.gramakhata.app.ui.viewmodel

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.gramakhata.app.data.local.entity.Customer
import com.gramakhata.app.data.repository.CustomerRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AddCustomerViewModel @Inject constructor(
    private val repository: CustomerRepository,
    savedStateHandle: SavedStateHandle
) : ViewModel() {
    
    private val customerId: Long? = savedStateHandle.get<Long>("customerId")
    
    private val _name = MutableStateFlow("")
    val name: StateFlow<String> = _name
    
    private val _phoneNumber = MutableStateFlow("")
    val phoneNumber: StateFlow<String> = _phoneNumber
    
    private val _photoUri = MutableStateFlow<String?>(null)
    val photoUri: StateFlow<String?> = _photoUri
    
    private val _uiState = MutableStateFlow<AddCustomerUiState>(AddCustomerUiState.Idle)
    val uiState: StateFlow<AddCustomerUiState> = _uiState
    
    fun updateName(newName: String) {
        _name.value = newName
    }
    
    fun updatePhoneNumber(newPhone: String) {
        _phoneNumber.value = newPhone
    }
    
    fun updatePhotoUri(uri: String?) {
        _photoUri.value = uri
    }
    
    fun saveCustomer() {
        viewModelScope.launch {
            try {
                if (_name.value.isBlank()) {
                    _uiState.value = AddCustomerUiState.Error("Name cannot be empty")
                    return@launch
                }
                
                _uiState.value = AddCustomerUiState.Loading
                
                val customer = Customer(
                    customerId = customerId ?: 0L,
                    name = _name.value.trim(),
                    phoneNumber = _phoneNumber.value.trim().ifBlank { null },
                    photoUri = _photoUri.value
                )
                
                if (customerId == null) {
                    repository.insertCustomer(customer)
                    _uiState.value = AddCustomerUiState.Success("Customer added successfully")
                } else {
                    repository.updateCustomer(customer)
                    _uiState.value = AddCustomerUiState.Success("Customer updated successfully")
                }
            } catch (e: Exception) {
                _uiState.value = AddCustomerUiState.Error(e.message ?: "Failed to save customer")
            }
        }
    }
    
    fun resetUiState() {
        _uiState.value = AddCustomerUiState.Idle
    }
}

sealed class AddCustomerUiState {
    object Idle : AddCustomerUiState()
    object Loading : AddCustomerUiState()
    data class Success(val message: String) : AddCustomerUiState()
    data class Error(val message: String) : AddCustomerUiState()
}
