package com.example.booking.data.service

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.example.booking.model.Booking
import com.google.gson.Gson
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch


class BookingDataManager(private val service: BookingService) {

    private var cachedBooking: Booking? = null
    private var lastUpdateTime: Long = 0
    private val cacheValidityMillis = 5 * 60 * 1000L // 5分钟缓存

    private val _bookingLiveData = MutableLiveData<Result<Booking>>()
    val bookingLiveData: LiveData<Result<Booking>> get() = _bookingLiveData

    fun getBooking(forceRefresh: Boolean = false, scope: CoroutineScope) {
        scope.launch {
            try {
                val now = System.currentTimeMillis()
                val useCache = cachedBooking != null &&
                        (now - lastUpdateTime < cacheValidityMillis) &&
                        !forceRefresh

                if (useCache) {
                    println("使用缓存数据: $cachedBooking")
                    _bookingLiveData.value = Result.success(cachedBooking!!)
                } else {
                    val jsonString = service.fetchBooking()
                    val booking = Gson().fromJson(jsonString, Booking::class.java)

                    cachedBooking = booking
                    lastUpdateTime = System.currentTimeMillis()
                    _bookingLiveData.value = Result.success(booking)
                }
            } catch (e: Exception) {
                println("数据加载失败: ${e.message}")
                if (cachedBooking != null) {
                    _bookingLiveData.value = Result.success(cachedBooking!!)
                } else {
                    _bookingLiveData.value = Result.failure(e)
                }
            }
        }
    }
}
