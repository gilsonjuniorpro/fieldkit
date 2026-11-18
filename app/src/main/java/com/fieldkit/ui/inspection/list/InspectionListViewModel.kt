package com.fieldkit.ui.inspection.list

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.fieldkit.domain.model.Inspection
import com.fieldkit.domain.model.InspectionStatus
import com.fieldkit.domain.repository.InspectionRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class InspectionListViewModel @Inject constructor(
    private val repository: InspectionRepository
) : ViewModel() {

    private val _searchQuery = MutableStateFlow("")
    private val _selectedStatusFilter = MutableStateFlow<InspectionStatus?>(null)

    val uiState: StateFlow<InspectionListUiState> = combine(
        repository.getInspections(),
        _searchQuery,
        _selectedStatusFilter
    ) { inspections, query, statusFilter ->
        val filteredInspections = inspections.filter { inspection ->
            val matchesQuery = query.isBlank() ||
                    inspection.title.contains(query, ignoreCase = true) ||
                    inspection.address.contains(query, ignoreCase = true) ||
                    inspection.clientName.contains(query, ignoreCase = true)

            val matchesStatus = statusFilter == null || inspection.status == statusFilter

            matchesQuery && matchesStatus
        }

        InspectionListUiState(
            isLoading = false,
            inspections = filteredInspections,
            searchQuery = query,
            selectedStatusFilter = statusFilter
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = InspectionListUiState(isLoading = true)
    )

    init {
        viewModelScope.launch {
            repository.seedInitialData()
        }
    }

    fun onSearchQueryChanged(query: String) {
        _searchQuery.value = query
    }

    fun onStatusFilterSelected(status: InspectionStatus?) {
        _selectedStatusFilter.value = status
    }
}
