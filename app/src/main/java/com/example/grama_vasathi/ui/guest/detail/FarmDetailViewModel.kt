package com.example.grama_vasathi.ui.guest.detail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.grama_vasathi.data.repository.AppRepository
import com.example.grama_vasathi.domain.model.FarmStay
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class FarmDetailViewModel @Inject constructor(
    private val repository: AppRepository
) : ViewModel() {

    private val _farmStay = MutableStateFlow<FarmStay?>(null)
    val farmStay: StateFlow<FarmStay?> = _farmStay.asStateFlow()

    private val _isLoading = MutableStateFlow(true)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    fun loadFarmStay(id: String) {
        viewModelScope.launch {
            _isLoading.value = true
            _farmStay.value = repository.getFarmStayById(id)
            _isLoading.value = false
        }
    }
}
