package com.example.booking

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.booking.data.service.BookingDataManager
import com.example.booking.data.service.BookingService
import com.example.booking.databinding.ActivityMainBinding
import com.example.booking.ui.BookingViewModel
import com.example.booking.ui.SegmentAdapter

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var viewModel: BookingViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val service = BookingService(this)
        val manager = BookingDataManager(service)
        viewModel = BookingViewModel(manager, this.lifecycleScope)

        val adapter = SegmentAdapter()
        binding.rvSegments.adapter = adapter
        binding.rvSegments.layoutManager = LinearLayoutManager(this)

        binding.swipeRefreshLayout.setOnRefreshListener {
            viewModel.refreshBooking()
        }

        viewModel.bookingLiveData.observe(this) { result ->
            binding.swipeRefreshLayout.isRefreshing = false
            result.onSuccess { booking ->
                // 控制台打印 Header 信息
                println("Booking Data:")
                println("  ShipReference: ${booking.shipReference}")
                println("  ShipToken: ${booking.shipToken}")
                println("  CanIssueTicketChecking: ${booking.canIssueTicketChecking}")
                println("  ExpiryTime: ${booking.expiryTime}")
                println("  Duration: ${booking.duration}")

                // 控制台打印 segments
                println("Segments:")
                booking.segments.forEach { segment ->
                    val pair = segment.originAndDestinationPair
                    println("  Segment ${segment.id}: ${pair.originCity}(${pair.origin.code}) -> ${pair.destinationCity}(${pair.destination.code})")
                }

                // 更新 UI
                binding.tvShipRef.text = "Ship Reference: ${booking.shipReference}"
                binding.tvShipToken.text = "Ship Token: ${booking.shipToken}"
                binding.tvCanIssue.text = "Can Issue Ticket: ${booking.canIssueTicketChecking}"
                binding.tvExpiryTime.text = "Expiry Time: ${booking.expiryTime}"
                binding.tvDuration.text = "Duration: ${booking.duration}"
                adapter.submitList(booking.segments)
            }
            result.onFailure {
                Toast.makeText(this, "加载失败: ${it.message}", Toast.LENGTH_SHORT).show()
                println("Error fetching booking: ${it.message}")
            }
        }

        // 页面出现就加载
        viewModel.loadBooking()
    }
}
