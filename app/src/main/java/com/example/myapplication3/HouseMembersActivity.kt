package com.example.myapplication3

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.myapplication3.data.QuizData
import kotlinx.coroutines.launch

class HouseMembersActivity : AppCompatActivity() {

    private lateinit var adapter: CharacterAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_house_members)

        val btnQuiz = findViewById<Button>(R.id.btnQuiz)

        // 🔹 INTENT’TEN GELEN HOUSE (HAM)
        val rawHouseName = intent.getStringExtra("house_name") ?: ""
        Log.d("HOUSE_FINAL", "RAW HOUSE = '$rawHouseName'")

        // 🔒 HOUSE HARİTALAMA (TEK STANDARD)
        val houseName = when (rawHouseName.trim().lowercase()) {
            "stark", "house stark" -> "STARK"
            "targaryen", "house targaryen" -> "TARGARYEN"
            "lannister", "house lannister" -> "LANNISTER"
            "martell", "house martell" -> "MARTELL"
            "tyrell", "house tyrell" -> "TYRELL"
            "greyjoy", "house greyjoy" -> "GREYJOY"
            "baratheon", "house baratheon" -> "BARATHEON"
            "mormont", "house mormont" -> "MORMONT"
            "arryn", "house arryn" -> "ARRYN"
            else -> ""
        }

        Log.d("HOUSE_FINAL", "MAPPED HOUSE = '$houseName'")

        // 🔹 SADECE QUIZ VARSA BUTONU GÖSTER
        if (houseName.isNotEmpty() && QuizData.hasQuizForHouse(houseName)) {
            btnQuiz.visibility = View.VISIBLE
            btnQuiz.setOnClickListener {
                startActivity(
                    Intent(this, QuizActivity::class.java)
                        .putExtra("HOUSE", houseName)
                )
            }
        } else {
            btnQuiz.visibility = View.GONE
        }

        // 🔹 RECYCLER
        val recyclerView = findViewById<RecyclerView>(R.id.recyclerView)
        recyclerView.layoutManager = LinearLayoutManager(this)

        adapter = CharacterAdapter(emptyList()) { character ->
            val intent = Intent(this, CharacterDetailActivity::class.java)
            intent.putExtra("name", character.name)
            intent.putExtra("detail", character.detail)
            intent.putExtra("image", character.image)
            startActivity(intent)
        }
        recyclerView.adapter = adapter

        val db = CharacterDatabase.getDatabase(this)

        lifecycleScope.launch {
            val list = db.characterDao().getCharactersByHouse(rawHouseName.trim())
            Log.d("HOUSE_FINAL", "FILTRE SONUCU = ${list.size}")
            adapter.updateList(list)
        }
    }
}
