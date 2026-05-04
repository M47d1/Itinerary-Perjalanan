package com.example.travelplanner.adapter

import android.graphics.Paint
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.CheckBox
import android.widget.ImageButton
import android.widget.TextView
import androidx.cardview.widget.CardView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.example.travelplanner.R
import com.example.travelplanner.model.Trip

class TripAdapter(
    private val trips: MutableList<Trip>,
    private val onChecked: (Trip, Boolean) -> Unit,
    private val onDelete: (Trip) -> Unit
) : RecyclerView.Adapter<TripAdapter.TripViewHolder>() {

    inner class TripViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val card: CardView = itemView.findViewById(R.id.cardTrip)
        val tvDestination: TextView = itemView.findViewById(R.id.tvDestination)
        val tvDate: TextView = itemView.findViewById(R.id.tvDate)
        val tvDescription: TextView = itemView.findViewById(R.id.tvDescription)
        val tvBudget: TextView = itemView.findViewById(R.id.tvBudget)
        val cbDone: CheckBox = itemView.findViewById(R.id.cbDone)
        val btnDelete: ImageButton = itemView.findViewById(R.id.btnDelete)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TripViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_trip, parent, false)
        return TripViewHolder(view)
    }

    override fun onBindViewHolder(holder: TripViewHolder, position: Int) {
        val trip = trips[position]
        holder.tvDestination.text = trip.destination
        holder.tvDate.text = "📅 ${trip.date}"
        holder.tvDescription.text = trip.description
        holder.tvBudget.text = "💰 Rp ${trip.budget}"

        // Strikethrough & dim if done
        if (trip.isDone) {
            holder.tvDestination.paintFlags = holder.tvDestination.paintFlags or Paint.STRIKE_THRU_TEXT_FLAG
            holder.card.alpha = 0.6f
            holder.card.setCardBackgroundColor(
                ContextCompat.getColor(holder.itemView.context, R.color.done_bg)
            )
        } else {
            holder.tvDestination.paintFlags = holder.tvDestination.paintFlags and Paint.STRIKE_THRU_TEXT_FLAG.inv()
            holder.card.alpha = 1.0f
            holder.card.setCardBackgroundColor(
                ContextCompat.getColor(holder.itemView.context, R.color.card_bg)
            )
        }

        // Prevent listener trigger during bind
        holder.cbDone.setOnCheckedChangeListener(null)
        holder.cbDone.isChecked = trip.isDone
        holder.cbDone.setOnCheckedChangeListener { _, isChecked ->
            onChecked(trip, isChecked)
        }

        holder.btnDelete.setOnClickListener { onDelete(trip) }
    }

    override fun getItemCount() = trips.size

    fun updateList(newTrips: List<Trip>) {
        trips.clear()
        trips.addAll(newTrips)
        notifyDataSetChanged()
    }
}
