package com.example.grama_vasathi.ui.guest.booking

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.grama_vasathi.data.repository.AppRepository
import com.example.grama_vasathi.domain.model.Booking
import com.example.grama_vasathi.domain.model.FarmStay
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.time.temporal.ChronoUnit
import java.util.UUID
import javax.inject.Inject

@HiltViewModel
class BookingViewModel @Inject constructor(
    private val repository: AppRepository
) : ViewModel() {

    private val _farmStay = MutableStateFlow<FarmStay?>(null)
    val farmStay: StateFlow<FarmStay?> = _farmStay.asStateFlow()

    private val _checkInDate = MutableStateFlow<LocalDate?>(null)
    val checkInDate: StateFlow<LocalDate?> = _checkInDate.asStateFlow()

    private val _checkOutDate = MutableStateFlow<LocalDate?>(null)
    val checkOutDate: StateFlow<LocalDate?> = _checkOutDate.asStateFlow()

    private val _adults = MutableStateFlow(1)
    val adults: StateFlow<Int> = _adults.asStateFlow()

    private val _children = MutableStateFlow(0)
    val children: StateFlow<Int> = _children.asStateFlow()

    private val _isBooking = MutableStateFlow(false)
    val isBooking: StateFlow<Boolean> = _isBooking.asStateFlow()

    private val formatter = DateTimeFormatter.ofPattern("dd MMM yyyy")

    fun loadFarmStay(id: String) {
        viewModelScope.launch {
            _farmStay.value = repository.getFarmStayById(id)
        }
    }

    fun setCheckInDate(date: LocalDate) {
        _checkInDate.value = date
        // Auto-adjust checkout if needed
        val checkout = _checkOutDate.value
        if (checkout != null && checkout <= date) {
            _checkOutDate.value = date.plusDays(1)
        }
    }

    fun setCheckOutDate(date: LocalDate) {
        _checkOutDate.value = date
    }

    fun incrementAdults() { if (_adults.value < 10) _adults.value++ }
    fun decrementAdults() { if (_adults.value > 1) _adults.value-- }
    fun incrementChildren() { if (_children.value < 10) _children.value++ }
    fun decrementChildren() { if (_children.value > 0) _children.value-- }

    fun getNights(): Long {
        val checkIn = _checkInDate.value ?: return 0
        val checkOut = _checkOutDate.value ?: return 0
        return ChronoUnit.DAYS.between(checkIn, checkOut).coerceAtLeast(0)
    }

    fun getNightlyRate(): Int = _farmStay.value?.nightlyRate ?: 0

    fun getSubtotal(): Int = (getNights() * getNightlyRate()).toInt()

    fun getServiceFee(): Int = (getSubtotal() * 0.10).toInt()

    fun getTotal(): Int = getSubtotal() + getServiceFee()

    fun canBook(): Boolean = _checkInDate.value != null && _checkOutDate.value != null && getNights() > 0

    fun formatDate(date: LocalDate?): String = date?.format(formatter) ?: "Select date"

    fun confirmBooking(onSuccess: (String) -> Unit) {
        if (!canBook()) return
        _isBooking.value = true

        val bookingId = "GV-${UUID.randomUUID().toString().take(6).uppercase()}"

        viewModelScope.launch {
            val booking = Booking(
                bookingId = bookingId,
                farmStayId = _farmStay.value?.id ?: "",
                farmStayName = _farmStay.value?.name ?: "",
                checkIn = formatDate(_checkInDate.value),
                checkOut = formatDate(_checkOutDate.value),
                adults = _adults.value,
                children = _children.value,
                totalAmount = getTotal()
            )
            repository.insertBooking(booking)
            _isBooking.value = false
            onSuccess(bookingId)
        }
    }
}
