package com.example.grama_vasathi.ui.host.profile

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.grama_vasathi.data.repository.AppRepository
import com.example.grama_vasathi.domain.model.FarmStay
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.NonCancellable
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.util.UUID
import javax.inject.Inject

@HiltViewModel
class HostProfileViewModel @Inject constructor(
    private val repository: AppRepository
) : ViewModel() {

    private val _farmName = MutableStateFlow("")
    val farmName: StateFlow<String> = _farmName.asStateFlow()

    private val _hostName = MutableStateFlow("")
    val hostName: StateFlow<String> = _hostName.asStateFlow()

    private val _district = MutableStateFlow("")
    val district: StateFlow<String> = _district.asStateFlow()

    private val _village = MutableStateFlow("")
    val village: StateFlow<String> = _village.asStateFlow()

    private val _about = MutableStateFlow("")
    val about: StateFlow<String> = _about.asStateFlow()

    private val _nightlyRate = MutableStateFlow("")
    val nightlyRate: StateFlow<String> = _nightlyRate.asStateFlow()

    private val _selectedActivities = MutableStateFlow<Set<String>>(emptySet())
    val selectedActivities: StateFlow<Set<String>> = _selectedActivities.asStateFlow()

    private val _selectedAmenities = MutableStateFlow<Set<String>>(emptySet())
    val selectedAmenities: StateFlow<Set<String>> = _selectedAmenities.asStateFlow()

    private val _isSaving = MutableStateFlow(false)
    val isSaving: StateFlow<Boolean> = _isSaving.asStateFlow()

    val completedCount = repository.getCompletedCount()
        .stateIn(viewModelScope, SharingStarted.Eagerly, 0)

    val totalCount = repository.getTotalCount()
        .stateIn(viewModelScope, SharingStarted.Eagerly, 0)

    val readinessScore: StateFlow<Int> = combine(completedCount, totalCount) { completed, total ->
        if (total > 0) (completed * 100) / total else 0
    }.stateIn(viewModelScope, SharingStarted.Eagerly, 0)

    fun updateFarmName(value: String) { _farmName.value = value }
    fun updateHostName(value: String) { _hostName.value = value }
    fun updateDistrict(value: String) { _district.value = value }
    fun updateVillage(value: String) { _village.value = value }
    fun updateAbout(value: String) { _about.value = value }
    fun updateNightlyRate(value: String) {
        // Only allow digits
        if (value.all { it.isDigit() } || value.isEmpty()) {
            _nightlyRate.value = value
        }
    }

    fun toggleActivity(activity: String) {
        _selectedActivities.value = if (activity in _selectedActivities.value) {
            _selectedActivities.value - activity
        } else {
            _selectedActivities.value + activity
        }
    }

    fun toggleAmenity(amenity: String) {
        _selectedAmenities.value = if (amenity in _selectedAmenities.value) {
            _selectedAmenities.value - amenity
        } else {
            _selectedAmenities.value + amenity
        }
    }

    fun isFormValid(): Boolean {
        return _farmName.value.isNotBlank() &&
                _hostName.value.isNotBlank() &&
                _district.value.isNotBlank() &&
                _village.value.isNotBlank() &&
                _about.value.isNotBlank() &&
                _nightlyRate.value.isNotBlank() &&
                (_nightlyRate.value.toIntOrNull() ?: 0) > 0 &&
                _selectedActivities.value.isNotEmpty()
    }

    fun getReadinessScore(): Int = readinessScore.value

    fun publishFarmStay(onSuccess: () -> Unit) {
        if (!isFormValid()) return
        _isSaving.value = true

        viewModelScope.launch {
            val farmStay = FarmStay(
                id = "host_${UUID.randomUUID().toString().take(8)}",
                name = _farmName.value.trim(),
                district = _district.value.trim(),
                village = _village.value.trim(),
                hostName = _hostName.value.trim(),
                readinessScore = getReadinessScore(),
                nightlyRate = _nightlyRate.value.toIntOrNull() ?: 0,
                activities = _selectedActivities.value.toList(),
                imageUrls = listOf(
                    "https://images.unsplash.com/photo-1500382017468-9049fed747ef?w=800",
                    "https://images.unsplash.com/photo-1516253593875-bd7ba052b560?w=800",
                    "https://images.unsplash.com/photo-1464226184884-fa280b87c399?w=800"
                ),
                about = _about.value.trim(),
                amenities = _selectedAmenities.value.toList(),
                reviews = emptyList()
            )
            // Use NonCancellable so navigation can't cancel the DB write
            withContext(NonCancellable) {
                repository.insertFarmStay(farmStay)
            }
            _isSaving.value = false
            onSuccess()
        }
    }

    companion object {
        val allActivities = listOf(
            "Cow Milking", "Field Plowing", "Local Cooking", "Birdwatching",
            "Bullock Cart Ride", "Harvest Participation", "Village Market Visit", "Yoga at Sunrise"
        )
        val allAmenities = listOf(
            "Meals", "Hot Water", "WiFi", "Parking", "First Aid",
            "Library", "Garden", "Swimming Pool", "Yoga Studio", "Organic Garden"
        )
        val allDistricts = listOf("Mysuru", "Chikkamagaluru", "Kodagu", "Hassan",
            "Mandya", "Tumkuru", "Shimoga", "Udupi")
    }
}
