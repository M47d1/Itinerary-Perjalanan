package com.example.travelplanner.db

import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class TripDbHelper(context: Context) : SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {

    companion object {
        const val DATABASE_NAME = "travel_planner.db"
        const val DATABASE_VERSION = 1

        const val TABLE_TRIPS = "trips"
        const val COL_ID = "id"
        const val COL_DESTINATION = "destination"
        const val COL_DESCRIPTION = "description"
        const val COL_DATE = "date"
        const val COL_BUDGET = "budget"
        const val COL_IS_DONE = "is_done"
    }

    override fun onCreate(db: SQLiteDatabase) {
        val createTable = """
            CREATE TABLE $TABLE_TRIPS (
                $COL_ID INTEGER PRIMARY KEY AUTOINCREMENT,
                $COL_DESTINATION TEXT NOT NULL,
                $COL_DESCRIPTION TEXT,
                $COL_DATE TEXT NOT NULL,
                $COL_BUDGET TEXT,
                $COL_IS_DONE INTEGER DEFAULT 0
            )
        """.trimIndent()
        db.execSQL(createTable)
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS $TABLE_TRIPS")
        onCreate(db)
    }
}
