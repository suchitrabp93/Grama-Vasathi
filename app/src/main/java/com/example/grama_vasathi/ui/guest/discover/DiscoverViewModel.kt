package com.example.grama_vasathi.ui.guest.discover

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
import kotlinx.coroutines.launch
import javax.inject.Inject

data class FilterState(
    val selectedActivities: Set<String> = emptySet(),
    val selectedDistrict: String = "",
    val minScore: Int = 0,
    val minPrice: Int = 0,
    val maxPrice: Int = 10000
)

@HiltViewModel
class DiscoverViewModel @Inject constructor(
    private val repository: AppRepository
) : ViewModel() {

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private val _filterState = MutableStateFlow(FilterState())
    val filterState: StateFlow<FilterState> = _filterState.asStateFlow()

    private val _showFilters = MutableStateFlow(false)
    val showFilters: StateFlow<Boolean> = _showFilters.asStateFlow()

    val allFarmStays = repository.getAllFarmStays()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val filteredFarmStays: StateFlow<List<FarmStay>> = combine(
        allFarmStays,
        _searchQuery,
        _filterState
    ) { farmStays, query, filters ->
        farmStays.filter { farmStay ->
            val matchesQuery = query.isEmpty() ||
                    farmStay.name.contains(query, ignoreCase = true) ||
                    farmStay.district.contains(query, ignoreCase = true)

            val matchesActivities = filters.selectedActivities.isEmpty() ||
                    filters.selectedActivities.any { it in farmStay.activities }

            val matchesDistrict = filters.selectedDistrict.isEmpty() ||
                    farmStay.district == filters.selectedDistrict

            val matchesScore = farmStay.readinessScore >= filters.minScore

            val matchesPrice = farmStay.nightlyRate in filters.minPrice..filters.maxPrice

            matchesQuery && matchesActivities && matchesDistrict && matchesScore && matchesPrice
        }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    init {
        viewModelScope.launch {
            repository.seedFarmStaysIfEmpty()
        }
    }

    fun updateSearchQuery(query: String) {
        _searchQuery.value = query
    }

    fun toggleActivityFilter(activity: String) {
        _filterState.value = _filterState.value.let { state ->
            val newActivities = if (activity in state.selectedActivities) {
                state.selectedActivities - activity
            } else {
                state.selectedActivities + activity
            }
            state.copy(selectedActivities = newActivities)
        }
    }

    fun setDistrictFilter(district: String) {
        _filterState.value = _filterState.value.copy(selectedDistrict = district)
    }

    fun setScoreFilter(score: Int) {
        _filterState.value = _filterState.value.copy(minScore = score)
    }

    fun setPriceRange(min: Int, max: Int) {
        _filterState.value = _filterState.value.copy(minPrice = min, maxPrice = max)
    }

    fun clearFilters() {
        _filterState.value = FilterState()
        _searchQuery.value = ""
    }

    fun toggleFilterSheet() {
        _showFilters.value = !_showFilters.value
    }

    fun dismissFilterSheet() {
        _showFilters.value = false
    }

    fun hasActiveFilters(): Boolean {
        val f = _filterState.value
        return f.selectedActivities.isNotEmpty() ||
                f.selectedDistrict.isNotEmpty() ||
                f.minScore > 0 ||
                f.minPrice > 0 ||
                f.maxPrice < 10000
    }

    companion object {
        val allActivities = listOf(
            "Cow Milking", "Field Plowing", "Local Cooking", "Birdwatching",
            "Bullock Cart Ride", "Harvest Participation", "Village Market Visit", "Yoga at Sunrise"
        )
        val allDistricts = listOf("Mysuru", "Chikkamagaluru", "Kodagu", "Hassan")
    }
}
