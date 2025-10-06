package com.example.booking.data.service


/**
 * 模拟网络层：从 assets/booking.json 读取数据
 */
import android.content.Context
import com.example.booking.model.Booking
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.net.HttpURLConnection
import java.net.URL


import com.google.gson.Gson

class BookingService(private val context: Context) {

    // mock 本地 JSON 文件
    private val localFileName = "booking.json"

    /**
     * 获取 Booking 数据
     * 如果网络可用，尝试从接口获取；失败则回退到本地 JSON
     */
    suspend fun fetchBooking(): String = withContext(Dispatchers.IO) {
        try {
            // 假设你的接口地址
            val apiUrl = "https://your.api.com/booking"
            val url = URL(apiUrl)
            val connection = url.openConnection() as HttpURLConnection
            connection.requestMethod = "GET"
            connection.connectTimeout = 5000
            connection.readTimeout = 5000

            if (connection.responseCode == HttpURLConnection.HTTP_OK) {
                val result = connection.inputStream.bufferedReader().use { it.readText() }
                return@withContext result
            } else {
                // 网络失败，回退到本地
                readLocalJson()
            }
        } catch (e: Exception) {
            // 网络异常，回退到本地
            readLocalJson()
        }
    }

    private fun readLocalJson(): String {
        return context.assets.open(localFileName).bufferedReader().use { it.readText() }
    }
}