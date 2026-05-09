package com.example.grama_vasathi.ui.host.training

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.grama_vasathi.data.repository.AppRepository
import com.example.grama_vasathi.domain.model.ChecklistItem
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class TrainingViewModel @Inject constructor(
    private val repository: AppRepository
) : ViewModel() {

    private val _currentStep = MutableStateFlow(1)
    val currentStep: StateFlow<Int> = _currentStep.asStateFlow()

    val allItems = repository.getAllChecklistItems()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val completedCount = repository.getCompletedCount()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0)

    val totalCount = repository.getTotalCount()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0)

    val step4CompletedCount = repository.getStep4CompletedCount()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0)

    init {
        viewModelScope.launch {
            repository.seedChecklistIfEmpty()
        }
    }

    fun getItemsForStep(step: Int, allItems: List<ChecklistItem>): List<ChecklistItem> {
        return allItems.filter { it.step == step }
    }

    fun toggleItem(item: ChecklistItem) {
        viewModelScope.launch {
            repository.updateChecklistItem(item.copy(isCompleted = !item.isCompleted))
        }
    }

    fun nextStep() {
        if (_currentStep.value < 5) {
            _currentStep.value++
        }
    }

    fun previousStep() {
        if (_currentStep.value > 1) {
            _currentStep.value--
        }
    }

    fun goToStep(step: Int) {
        if (step in 1..5) {
            _currentStep.value = step
        }
    }

    fun canProceedFromStep4(): Boolean {
        return step4CompletedCount.value >= 3
    }

    fun getScore(): Int {
        val total = totalCount.value
        val completed = completedCount.value
        return if (total > 0) (completed * 100) / total else 0
    }
}
