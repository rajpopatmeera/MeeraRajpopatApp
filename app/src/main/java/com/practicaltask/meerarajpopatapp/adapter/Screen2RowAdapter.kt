package com.practicaltask.meerarajpopatapp.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.practicaltask.meerarajpopatapp.databinding.ItemScreen2RowBinding
import com.practicaltask.meerarajpopatapp.models.RowItem

class Screen2RowAdapter : RecyclerView.Adapter<Screen2RowAdapter.RowViewHolder>() {

    private var items = emptyList<RowItem>()

    inner class RowViewHolder(private val binding: ItemScreen2RowBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind(item: RowItem) {
            binding.tvNumber.text = item.number.toString()
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RowViewHolder {
        val binding = ItemScreen2RowBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return RowViewHolder(binding)
    }

    override fun onBindViewHolder(holder: RowViewHolder, position: Int) {
        holder.bind(items[position])
    }

    override fun getItemCount(): Int = items.size

    fun updateList(newItems: List<RowItem>) {
        items = newItems
        notifyDataSetChanged()
    }
}
