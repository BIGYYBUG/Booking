package com.example.booking.ui

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import com.example.booking.data.service.BookingDataManager
import com.example.booking.model.Booking
import kotlinx.coroutines.CoroutineScope

class BookingViewModel(
    private val dataManager: BookingDataManager,
    private val scope: CoroutineScope
) : ViewModel() {

    val bookingLiveData: LiveData<Result<Booking>> = dataManager.bookingLiveData

    fun loadBooking() {
        dataManager.getBooking(forceRefresh = false, scope)
    }

    fun refreshBooking() {
        dataManager.getBooking(forceRefresh = true, scope)
    }
}
