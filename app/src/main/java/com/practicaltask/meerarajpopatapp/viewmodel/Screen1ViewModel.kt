package com.practicaltask.meerarajpopatapp.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.practicaltask.meerarajpopatapp.R
import com.practicaltask.meerarajpopatapp.models.CountItem

class Screen1ViewModel : ViewModel() {

    private val counts = MutableLiveData<List<CountItem>>()
    val countItems: LiveData<List<CountItem>> = counts

    fun prepareTotalItems(count: Int) {
        val list = ArrayList<CountItem>()
        for (i in 0 until count) {
            val row = i / 2
            val col = i % 2
            val color = if ((row + col) % 2 == 0) R.color.red else R.color.green
            list.add(CountItem(color))
        }
        counts.value = list
    }
}

