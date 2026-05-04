package com.example.travelplanner.db

import android.content.ContentValues
import android.content.Context
import com.example.travelplanner.model.Trip

class TripDao(context: Context) {

    private val dbHelper = TripDbHelper(context)

    fun insertTrip(trip: Trip): Long {
        val db = dbHelper.writableDatabase
        val values = ContentValues().apply {
            put(TripDbHelper.COL_DESTINATION, trip.destination)
            put(TripDbHelper.COL_DESCRIPTION, trip.description)
            put(TripDbHelper.COL_DATE, trip.date)
            put(TripDbHelper.COL_BUDGET, trip.budget)
            put(TripDbHelper.COL_IS_DONE, if (trip.isDone) 1 else 0)
        }
        val id = db.insert(TripDbHelper.TABLE_TRIPS, null, values)
        db.close()
        return id
    }

    fun getAllTrips(): List<Trip> {
        val trips = mutableListOf<Trip>()
        val db = dbHelper.readableDatabase
        val cursor = db.query(
            TripDbHelper.TABLE_TRIPS, null, null, null, null, null,
            "${TripDbHelper.COL_IS_DONE} ASC, ${TripDbHelper.COL_DATE} ASC"
        )
        with(cursor) {
            while (moveToNext()) {
                trips.add(
                    Trip(
                        id = getInt(getColumnIndexOrThrow(TripDbHelper.COL_ID)),
                        destination = getString(getColumnIndexOrThrow(TripDbHelper.COL_DESTINATION)),
                        description = getString(getColumnIndexOrThrow(TripDbHelper.COL_DESCRIPTION)),
                        date = getString(getColumnIndexOrThrow(TripDbHelper.COL_DATE)),
                        budget = getString(getColumnIndexOrThrow(TripDbHelper.COL_BUDGET)),
                        isDone = getInt(getColumnIndexOrThrow(TripDbHelper.COL_IS_DONE)) == 1
                    )
                )
            }
            close()
        }
        db.close()
        return trips
    }

    fun updateTripStatus(id: Int, isDone: Boolean) {
        val db = dbHelper.writableDatabase
        val values = ContentValues().apply {
            put(TripDbHelper.COL_IS_DONE, if (isDone) 1 else 0)
        }
        db.update(TripDbHelper.TABLE_TRIPS, values, "${TripDbHelper.COL_ID}=?", arrayOf(id.toString()))
        db.close()
    }

    fun deleteTrip(id: Int) {
        val db = dbHelper.writableDatabase
        db.delete(TripDbHelper.TABLE_TRIPS, "${TripDbHelper.COL_ID}=?", arrayOf(id.toString()))
        db.close()
    }
}
