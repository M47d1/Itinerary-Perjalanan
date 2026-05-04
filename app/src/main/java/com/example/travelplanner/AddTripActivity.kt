package com.example.travelplanner

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.travelplanner.databinding.ActivityAddTripBinding
import com.example.travelplanner.db.TripDao
import com.example.travelplanner.model.Trip

class AddTripActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAddTripBinding
    private lateinit var dao: TripDao

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAddTripBinding.inflate(layoutInflater)
        setContentView(binding.root)

        dao = TripDao(this)

        supportActionBar?.apply {
            title = "Tambah Rencana Wisata"
            setDisplayHomeAsUpEnabled(true)
        }

        binding.btnSave.setOnClickListener { saveTrip() }
    }

    private fun saveTrip() {
        val destination = binding.etDestination.text.toString().trim()
        val description = binding.etDescription.text.toString().trim()
        val date = binding.etDate.text.toString().trim()
        val budget = binding.etBudget.text.toString().trim()

        if (destination.isEmpty()) {
            binding.etDestination.error = "Destinasi tidak boleh kosong"
            return
        }
        if (date.isEmpty()) {
            binding.etDate.error = "Tanggal tidak boleh kosong"
            return
        }

        val trip = Trip(
            destination = destination,
            description = description,
            date = date,
            budget = budget.ifEmpty { "0" }
        )

        val result = dao.insertTrip(trip)
        if (result != -1L) {
            Toast.makeText(this, "Rencana berhasil disimpan!", Toast.LENGTH_SHORT).show()
            finish()
        } else {
            Toast.makeText(this, "Gagal menyimpan data", Toast.LENGTH_SHORT).show()
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressedDispatcher.onBackPressed()
        return true
    }
}
