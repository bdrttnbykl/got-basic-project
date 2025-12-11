package com.example.myapplication3

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView

class MainActivity2 : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main2)

        val image = findViewById<ImageView>(R.id.detailImage)
        val name = findViewById<TextView>(R.id.detailName)
        val house = findViewById<TextView>(R.id.detailHouse)
        val desc = findViewById<TextView>(R.id.detailDesc)
        val detail = findViewById<TextView>(R.id.detailText)
        val born = findViewById<TextView>(R.id.detailBorn)
        val death = findViewById<TextView>(R.id.detailDeath)
        val quotes = findViewById<TextView>(R.id.detailQuotes)


        val charName = intent.getStringExtra("name") ?: "Bilinmiyor"
        val charDesc = intent.getStringExtra("description") ?: ""
        val charDetail = intent.getStringExtra("detail") ?: ""
        val charHouse = intent.getStringExtra("house") ?: ""
        val charTitles = intent.getStringExtra("titles") ?: ""
        val charBorn = intent.getStringExtra("born") ?: ""
        val charDeath = intent.getStringExtra("death") ?: ""
        val charQuotes = intent.getStringExtra("quotes") ?: ""
        val charImage = intent.getIntExtra("image", 0)


        if (charImage != 0) image.setImageResource(charImage)
        name.text = charName


        if (charHouse.isNotEmpty() || charTitles.isNotEmpty()) {
            house.text = "$charHouse — $charTitles"
        } else house.text = ""

        desc.text = charDesc
        detail.text = charDetail

        born.text = if (charBorn.isNotEmpty()) "Doğum: $charBorn" else ""
        death.text = if (charDeath.isNotEmpty()) "Ölüm: $charDeath" else ""
        quotes.text = charQuotes
    }
}
