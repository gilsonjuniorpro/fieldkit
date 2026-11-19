package com.fieldkit.ui.annotation

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.fieldkit.domain.model.PhotoAnnotation
import com.fieldkit.domain.repository.PhotoAnnotationRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.util.UUID
import javax.inject.Inject

@HiltViewModel
class PhotoAnnotationViewModel @Inject constructor(
    private val repository: PhotoAnnotationRepository,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val evidenceId: String = checkNotNull(savedStateHandle["evidenceId"])

    private val _uiState = MutableStateFlow(PhotoAnnotationUiState(isLoading = true, evidenceId = evidenceId))
    val uiState: StateFlow<PhotoAnnotationUiState> = _uiState.asStateFlow()

    init {
        loadAnnotations()
    }

    private fun loadAnnotations() {
        viewModelScope.launch {
            repository.getAnnotationsForEvidence(evidenceId).collect { list ->
                _uiState.value = PhotoAnnotationUiState(isLoading = false, evidenceId = evidenceId, annotations = list)
            }
        }
    }

    fun addAnnotationNote(notes: String) {
        viewModelScope.launch {
            val annotation = PhotoAnnotation(
                id = UUID.randomUUID().toString(),
                evidenceId = evidenceId,
                annotatedFilePath = "/data/storage/annotated_${System.currentTimeMillis()}.jpg",
                notes = notes
            )
            repository.saveAnnotation(annotation)
        }
    }
}
