package com.practicaltask.meerarajpopatapp.adapter

import android.util.Log
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.practicaltask.meerarajpopatapp.databinding.ItemScreen1RowBinding
import com.practicaltask.meerarajpopatapp.models.CountItem

class Screen1CountAdapter: RecyclerView.Adapter<Screen1CountAdapter.Screen1CountViewHolder>() {

    private var items = listOf<CountItem>()

    inner class Screen1CountViewHolder(private val binding: ItemScreen1RowBinding) :
        RecyclerView.ViewHolder(binding.root) {

            fun bind(item: CountItem) {
                val color = binding.root.context.getColor(item.color)
                binding.viewItem.setBackgroundColor(color)
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): Screen1CountViewHolder {
        val binding = ItemScreen1RowBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return Screen1CountViewHolder(binding)
    }

    override fun onBindViewHolder(holder: Screen1CountViewHolder, position: Int) {
        holder.bind(items[position])
    }

    override fun getItemCount(): Int {
        val size = items.size
        Log.d("Adapter", "getItemCount = $size")
        return size
    }

    fun updateList(newItems: List<CountItem>) {
        items = newItems
        notifyDataSetChanged()
    }
}
