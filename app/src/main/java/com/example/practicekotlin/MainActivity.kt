package com.example.practicekotlin

import android.annotation.SuppressLint
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout

class MainActivity : AppCompatActivity() {
    @SuppressLint("ResourceAsColor")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        supportActionBar?.hide()

        val buttonHotKey = findViewById<Button>(R.id.buttonHotKey)
        val buttonCoolKey = findViewById<Button>(R.id.buttonCoolKey)

        val linearLayoutMain = findViewById<LinearLayout>(R.id.linearLayoutMain)

        buttonHotKey.setOnClickListener{
            linearLayoutMain.setBackgroundColor(R.color.black)
        }

        buttonCoolKey.setOnClickListener{
            linearLayoutMain.setBackgroundColor(R.color.purple_700)
        }
    }
}