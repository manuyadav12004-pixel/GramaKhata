package com.gramakhata.app.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.gramakhata.app.data.model.CustomerWithBalance
import com.gramakhata.app.data.repository.CustomerRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val repository: CustomerRepository
) : ViewModel() {
    
    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery
    
    private val _filterOverdueDays = MutableStateFlow<Int?>(null)
    
    val customersWithBalance: StateFlow<List<CustomerWithBalance>> = combine(
        repository.getAllCustomersWithBalance(),
        _searchQuery,
        _filterOverdueDays
    ) { customers, query, overdueDays ->
        var filtered = customers
        
        // Search filter
        if (query.isNotBlank()) {
            filtered = filtered.filter { 
                it.customer.name.contains(query, ignoreCase = true) ||
                it.customer.phoneNumber?.contains(query) == true
            }
        }
        
        // Overdue filter
        if (overdueDays != null) {
            val cutoffTime = System.currentTimeMillis() - (overdueDays * 24 * 60 * 60 * 1000L)
            filtered = filtered.filter { 
                it.netBalance > 0 && 
                (it.lastTransactionDate ?: 0) < cutoffTime
            }
        }
        
        // Sort by highest due amount
        filtered.sortedByDescending { it.netBalance }
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )
    
    fun updateSearchQuery(query: String) {
        _searchQuery.value = query
    }
    
    fun setOverdueFilter(days: Int?) {
        _filterOverdueDays.value = days
    }
}
