package com.example.practicekotlin.travel_photo_app

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import com.example.practicekotlin.R

class MainActivity_Travel_Photo : AppCompatActivity() {

    private var currentImage = 1

    lateinit var image : ImageView

    var places = arrayOf("Dagadusheth Temple", "Shaniwar Wada", "Aagakhan Palace", "Sinhgad Fort", "Sarasbaug Temple")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main_travel_photo)

        supportActionBar?.hide()

        val buttonNext = findViewById<ImageButton>(R.id.buttonNext)
        val buttonPrevious = findViewById<ImageButton>(R.id.buttonPrevious)
        val placeName = findViewById<TextView>(R.id.textViewPlaceName)

        buttonNext.setOnClickListener{
            var idCurrentImageString = "place$currentImage"

            var idCurrentImageInt = this.resources.getIdentifier(idCurrentImageString,"id",packageName)
            image = findViewById(idCurrentImageInt)
            image.alpha = 0f

            currentImage = (5 + currentImage + 1) % 5
            var idImageToShowString = "place$currentImage"
            var idImageToShowInt = this.resources.getIdentifier(idImageToShowString,"id",packageName)
            image = findViewById(idImageToShowInt)
            image.alpha = 1f

            placeName.text = places[currentImage]
        }

        buttonPrevious.setOnClickListener {
            var idCurrentImageString = "place$currentImage"

            var idCurrentImageInt = this.resources.getIdentifier(idCurrentImageString,"id",packageName)
            image = findViewById(idCurrentImageInt)
            image.alpha = 0f

            currentImage = (5 + currentImage - 1) % 5
            var idImageToShowString = "place$currentImage"
            var idImageToShowInt = this.resources.getIdentifier(idImageToShowString,"id",packageName)
            image = findViewById(idImageToShowInt)
            image.alpha = 1f
        }
    }
}