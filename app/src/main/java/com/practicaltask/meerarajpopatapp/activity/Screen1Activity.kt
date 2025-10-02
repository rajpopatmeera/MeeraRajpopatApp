package com.practicaltask.meerarajpopatapp.activity

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.GridLayoutManager
import com.practicaltask.meerarajpopatapp.R
import com.practicaltask.meerarajpopatapp.adapter.Screen1CountAdapter
import com.practicaltask.meerarajpopatapp.databinding.ActivityScreen1Binding
import com.practicaltask.meerarajpopatapp.viewmodel.Screen1ViewModel

class Screen1Activity : AppCompatActivity() {

    private lateinit var binding: ActivityScreen1Binding

    private val viewModel: Screen1ViewModel by viewModels()
    private val adapter= Screen1CountAdapter()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding= ActivityScreen1Binding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        setupAdapter()
        observeData()
        addListner()

    }

    private fun observeData() {
        viewModel.countItems.observe(this) { list ->
            adapter.updateList(list)
        }
    }

    private fun setupAdapter() {
        binding.rvCountItems.layoutManager = GridLayoutManager(this, 2)
        binding.rvCountItems.adapter = adapter
    }

    private fun addListner() {
        binding.btnPrepare.setOnClickListener {
            val count = binding.edtCount.text.toString().toIntOrNull()
            if (count == null || count <= 0) {
                Toast.makeText(this, "Enter valid number", Toast.LENGTH_SHORT).show()
            } else {
                viewModel.prepareTotalItems(count)
            }
        }
    }
}