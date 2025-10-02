package com.practicaltask.meerarajpopatapp.activity

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.practicaltask.meerarajpopatapp.R
import com.practicaltask.meerarajpopatapp.adapter.Screen2RowAdapter
import com.practicaltask.meerarajpopatapp.databinding.ActivityScreen2Binding
import com.practicaltask.meerarajpopatapp.utils.SpaceDecoration
import com.practicaltask.meerarajpopatapp.viewmodel.Screen2ViewModel

class Screen2Activity : AppCompatActivity() {

    private lateinit var binding: ActivityScreen2Binding
    private val viewModel: Screen2ViewModel by viewModels()
    private lateinit var adapter: Screen2RowAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding= ActivityScreen2Binding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        setupRecycler()
        observeData()
        addListeners()

    }

    private fun setupRecycler() {
        adapter = Screen2RowAdapter()
        binding.rvCountRows.layoutManager = LinearLayoutManager(this)
        binding.rvCountRows.adapter = adapter
        binding.rvCountRows.addItemDecoration(SpaceDecoration(2))
    }

    private fun observeData() {
        viewModel.rows.observe(this) {
            adapter.updateList(it)
        }
    }

    private fun addListeners() {
        binding.btnSubmit.setOnClickListener {
            val count = binding.edtCount.text.toString().toIntOrNull()
            if (count != null && count > 0) {
                viewModel.prepareRows(count)
            } else {
                Toast.makeText(this, "Enter valid number", Toast.LENGTH_SHORT).show()
            }
        }
    }

}