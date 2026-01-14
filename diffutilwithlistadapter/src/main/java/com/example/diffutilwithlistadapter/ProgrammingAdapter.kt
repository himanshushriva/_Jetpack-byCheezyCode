package com.example.diffutilwithlistadapter

import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView

class ProgrammingAdapter : ListAdapter<ProgrammingItem, ProgrammingAdapter.ProgrammingViewHolder>(
    DiffUtil()) {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ProgrammingViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_view, parent, false)
        return ProgrammingViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: ProgrammingViewHolder,
        position: Int
    ) {
        val item = getItem(position)
        holder.bind(item)
    }

    class ProgrammingViewHolder(val view: View) : RecyclerView.ViewHolder(view) {
        val textView = view.findViewById<TextView>(R.id.textView)
        val textView2 = view.findViewById<TextView>(R.id.textView2)

        fun bind(item: ProgrammingItem) {
            textView.text = item.initial
            textView2.text = item.name
        }
    }

    class DiffUtil : androidx.recyclerview.widget.DiffUtil.ItemCallback<ProgrammingItem>() {
        override fun areItemsTheSame(
            oldItem: ProgrammingItem,
            newItem: ProgrammingItem
        ): Boolean {
            //Log.d("TAG", "areItemsTheSame: ${oldItem.id} and ${newItem.id} and result = ${oldItem.id == newItem.id}")
            return oldItem.id == newItem.id
        }

        //This method is only called when `areItemsTheSame` returns true.
        override fun areContentsTheSame(
            oldItem: ProgrammingItem,
            newItem: ProgrammingItem
        ): Boolean {
            //Log.d("TAG", "areContentsTheSame: ${oldItem == newItem}")
            return oldItem == newItem   //oldItem.equals(newItem)
        }

    }
}