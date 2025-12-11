package com.example.myapplication3

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class CharacterDetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        supportActionBar?.hide()

        setContentView(R.layout.activity_character_detail)

        // 🔹 VIEW'LERİ BAĞLA (EKSİK OLAN BUYDU)
        val imageView = findViewById<ImageView>(R.id.detailImage)
        val nameText = findViewById<TextView>(R.id.detailName)
        val detailText = findViewById<TextView>(R.id.detailText)

        // 🔹 INTENT DATA
        val name = intent.getStringExtra("name")
        val detail = intent.getStringExtra("detail")
        val imageName = intent.getStringExtra("image")

        nameText.text = name
        detailText.text = detail

        val resId = resources.getIdentifier(
            imageName,
            "drawable",
            packageName
        )

        if (resId != 0) {
            imageView.setImageResource(resId)
        }
    }
}
