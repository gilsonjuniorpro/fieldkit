package com.fieldkit.ui.inspection.list

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.fieldkit.domain.model.InspectionFilterCriteria
import com.fieldkit.domain.model.InspectionStatus
import com.fieldkit.domain.model.InspectionType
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

    private val _filterCriteria = MutableStateFlow(InspectionFilterCriteria())

    val uiState: StateFlow<InspectionListUiState> = combine(
        repository.getInspections(),
        _filterCriteria
    ) { inspections, criteria ->
        val filteredInspections = inspections.filter { inspection ->
            val matchesQuery = criteria.query.isBlank() ||
                    inspection.title.contains(criteria.query, ignoreCase = true) ||
                    inspection.address.contains(criteria.query, ignoreCase = true) ||
                    inspection.clientName.contains(criteria.query, ignoreCase = true)

            val matchesStatus = criteria.status == null || inspection.status == criteria.status
            val matchesType = criteria.type == null || inspection.type == criteria.type

            matchesQuery && matchesStatus && matchesType
        }

        InspectionListUiState(
            isLoading = false,
            inspections = filteredInspections,
            searchQuery = criteria.query,
            selectedStatusFilter = criteria.status,
            filterCriteria = criteria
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
        _filterCriteria.value = _filterCriteria.value.copy(query = query)
    }

    fun onStatusFilterSelected(status: InspectionStatus?) {
        _filterCriteria.value = _filterCriteria.value.copy(status = status)
    }

    fun onTypeFilterSelected(type: InspectionType?) {
        _filterCriteria.value = _filterCriteria.value.copy(type = type)
    }
}
