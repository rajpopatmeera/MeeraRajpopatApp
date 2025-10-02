package com.practicaltask.meerarajpopatapp.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.practicaltask.meerarajpopatapp.models.RowItem

class Screen2ViewModel: ViewModel() {

    private val row = MutableLiveData<List<RowItem>>()
    val rows: LiveData<List<RowItem>> = row

    fun prepareRows(count: Int) {
        val list = (1..count).map { RowItem(it) }
        row.value = list
    }

}