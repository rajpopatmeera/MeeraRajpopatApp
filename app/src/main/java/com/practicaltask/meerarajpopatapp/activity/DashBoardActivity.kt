package com.practicaltask.meerarajpopatapp.activity

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.practicaltask.meerarajpopatapp.R
import com.practicaltask.meerarajpopatapp.databinding.ActivityDashboardBinding

class DashBoardActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDashboardBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding= ActivityDashboardBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        addListner()
    }

    private fun addListner() {
        binding.btnScreen1.setOnClickListener {
            startActivity(Intent(this@DashBoardActivity, Screen1Activity::class.java))
        }

        binding.btnScreen2.setOnClickListener {
            startActivity(Intent(this@DashBoardActivity, Screen2Activity::class.java))
        }

        binding.btnScreen3.setOnClickListener {
            startActivity(Intent(this@DashBoardActivity, Screen3Activity::class.java))
        }

    }
}