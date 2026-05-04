package com.example.travelplanner

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.travelplanner.adapter.TripAdapter
import com.example.travelplanner.databinding.ActivityMainBinding
import com.example.travelplanner.db.TripDao
import com.example.travelplanner.model.Trip

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var dao: TripDao
    private lateinit var adapter: TripAdapter
    private val tripList = mutableListOf<Trip>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        dao = TripDao(this)

        adapter = TripAdapter(
            tripList,
            onChecked = { trip, isDone ->
                dao.updateTripStatus(trip.id, isDone)
                loadTrips()
            },
            onDelete = { trip ->
                AlertDialog.Builder(this)
                    .setTitle("Hapus Rencana")
                    .setMessage("Hapus perjalanan ke ${trip.destination}?")
                    .setPositiveButton("Hapus") { _, _ ->
                        dao.deleteTrip(trip.id)
                        loadTrips()
                    }
                    .setNegativeButton("Batal", null)
                    .show()
            }
        )

        binding.rvTrips.layoutManager = LinearLayoutManager(this)
        binding.rvTrips.adapter = adapter

        binding.fabAdd.setOnClickListener {
            startActivity(Intent(this, AddTripActivity::class.java))
        }
    }

    override fun onResume() {
        super.onResume()
        loadTrips()
    }

    private fun loadTrips() {
        val trips = dao.getAllTrips()
        adapter.updateList(trips)

        val done = trips.count { it.isDone }
        binding.tvStats.text = "✈️ ${trips.size} rencana  •  ✅ $done selesai"
        binding.tvEmpty.visibility = if (trips.isEmpty()) View.VISIBLE else View.GONE
    }
}
