package com.practicaltask.meerarajpopatapp.activity

import android.content.ComponentName
import android.content.DialogInterface
import android.content.pm.PackageManager
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.edit
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.practicaltask.meerarajpopatapp.R
import com.practicaltask.meerarajpopatapp.databinding.ActivityScreen3Binding

class Screen3Activity : AppCompatActivity() {

    private lateinit var binding: ActivityScreen3Binding

    private val sharedPref by lazy {
        applicationContext.getSharedPreferences("setting",MODE_PRIVATE)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityScreen3Binding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        addListner()
    }

    private fun addListner() {
        binding.btnChangeBonusIcon.setOnClickListener {
            val alertDialog = AlertDialog.Builder(this)
            alertDialog.apply {
                setTitle("Change Icon")
                setMessage("Are you sure you want to change app icon?")
                setPositiveButton("Yes") { _: DialogInterface?, _: Int ->
                    changeIcon(".BonusIcon")
                    Toast.makeText(this@Screen3Activity, "Icon will change now", Toast.LENGTH_SHORT).show()
                }
                setNegativeButton("No", null)
            }.create().show()
        }

        binding.btnChangeDefaultIcon.setOnClickListener {
            changeIcon(".DefaultIcon")
            Toast.makeText(this@Screen3Activity, "Icon will change to Default", Toast.LENGTH_SHORT).show()
        }
    }

    private fun changeIcon(iconName: String) {

        val currentIcon = sharedPref.getString("current",".DefaultIcon")
        if(currentIcon == iconName) return

        packageManager.setComponentEnabledSetting(
            ComponentName(this,"$packageName$iconName"),
            PackageManager.COMPONENT_ENABLED_STATE_ENABLED,
            PackageManager.DONT_KILL_APP
        )

        packageManager.setComponentEnabledSetting(
            ComponentName(this,"$packageName$currentIcon"),
            PackageManager.COMPONENT_ENABLED_STATE_DISABLED,
            PackageManager.DONT_KILL_APP
        )

        sharedPref.edit {
            putString("current",iconName)
            apply()
        }
    }

}