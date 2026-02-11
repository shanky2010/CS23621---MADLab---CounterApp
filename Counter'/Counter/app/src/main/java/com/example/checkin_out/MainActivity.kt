package com.example.checkin_out

import android.graphics.Color
import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.Button


class MainActivity : AppCompatActivity() {
    private var count = 0
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        val textCount = findViewById<TextView>(R.id.tvMessage)
        val btnCheckIn = findViewById<Button>(R.id.btCheckIn)
        val btnCheckOut = findViewById<Button>(R.id.btCheckOut)
        btnCheckIn.setOnClickListener {
            count++
            textCount.text = count.toString()
        }
        btnCheckOut.setOnClickListener {
            count--
            textCount.text = count.toString()
        }
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}