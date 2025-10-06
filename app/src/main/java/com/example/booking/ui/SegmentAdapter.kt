package com.example.booking.ui

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.booking.R
import com.example.booking.model.Segment

class SegmentAdapter : ListAdapter<Segment, SegmentAdapter.SegmentViewHolder>(DiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SegmentViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(android.R.layout.simple_list_item_2, parent, false)
        return SegmentViewHolder(view)
    }

    override fun onBindViewHolder(holder: SegmentViewHolder, position: Int) {
        val segment = getItem(position)
        holder.bind(segment)
    }

    class SegmentViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        fun bind(segment: Segment) {
            val tv1 = itemView.findViewById<TextView>(android.R.id.text1)
            val tv2 = itemView.findViewById<TextView>(android.R.id.text2)
            tv1.text = "${segment.originAndDestinationPair.origin.displayName} -> ${segment.originAndDestinationPair.destination.displayName}"
            tv2.text = "ID: ${segment.id}"
        }
    }

    class DiffCallback : DiffUtil.ItemCallback<Segment>() {
        override fun areItemsTheSame(oldItem: Segment, newItem: Segment) = oldItem.id == newItem.id
        override fun areContentsTheSame(oldItem: Segment, newItem: Segment) = oldItem == newItem
    }
}

