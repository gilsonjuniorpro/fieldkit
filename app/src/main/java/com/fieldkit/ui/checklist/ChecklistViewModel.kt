package com.fieldkit.ui.checklist

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.fieldkit.domain.model.ChecklistItem
import com.fieldkit.domain.repository.ChecklistRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ChecklistViewModel @Inject constructor(
    private val repository: ChecklistRepository,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val inspectionId: String = checkNotNull(savedStateHandle["inspectionId"])

    private val _uiState = MutableStateFlow(ChecklistUiState(isLoading = true, inspectionId = inspectionId))
    val uiState: StateFlow<ChecklistUiState> = _uiState.asStateFlow()

    init {
        loadChecklist()
    }

    private fun loadChecklist() {
        viewModelScope.launch {
            repository.seedChecklistForInspection(inspectionId)

            repository.getSectionsForInspection(inspectionId).collect { sections ->
                if (sections.isNotEmpty()) {
                    val firstSectionId = sections[0].id
                    repository.getItemsForSection(firstSectionId).collect { items ->
                        val itemsMap = mapOf(firstSectionId to items)
                        val errors = validateChecklist(items)
                        _uiState.value = ChecklistUiState(
                            isLoading = false,
                            inspectionId = inspectionId,
                            sections = sections,
                            itemsBySection = itemsMap,
                            validationErrors = errors,
                            isDraftSaved = true
                        )
                    }
                } else {
                    _uiState.value = ChecklistUiState(isLoading = false, inspectionId = inspectionId)
                }
            }
        }
    }

    fun onItemValueChanged(item: ChecklistItem, newValue: String) {
        val updated = item.copy(value = newValue)
        saveItem(updated)
    }

    fun onItemIssueToggled(item: ChecklistItem, hasIssue: Boolean) {
        val updated = item.copy(
            hasIssue = hasIssue,
            issueDescription = if (!hasIssue) "" else item.issueDescription
        )
        saveItem(updated)
    }

    fun onItemIssueDescriptionChanged(item: ChecklistItem, description: String) {
        val updated = item.copy(issueDescription = description)
        saveItem(updated)
    }

    private fun saveItem(item: ChecklistItem) {
        viewModelScope.launch {
            repository.updateChecklistItem(item)
        }
    }

    private fun validateChecklist(items: List<ChecklistItem>): Map<String, String> {
        val errors = mutableMapOf<String, String>()
        items.forEach { item ->
            if (item.hasIssue && item.issueDescription.isBlank()) {
                errors[item.id] = "Descrição do dano/ocorrência é obrigatória."
            }
        }
        return errors
    }
}
