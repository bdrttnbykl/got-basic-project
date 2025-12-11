package com.example.myapplication3

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.example.myapplication3.data.QuizData
import com.example.myapplication3.data.QuizQuestion

class QuizActivity : AppCompatActivity() {

    private lateinit var questions: List<QuizQuestion>
    private var index = 0
    private var score = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_quiz)

        val tvQuestion = findViewById<TextView>(R.id.tvQuestion)
        val rgOptions = findViewById<RadioGroup>(R.id.rgOptions)
        val btnNext = findViewById<Button>(R.id.btnNext)

        // 🔒 HOUSE NORMALIZE
        val houseRaw = intent.getStringExtra("HOUSE") ?: ""
        val house = houseRaw.trim().uppercase()

        // 🔒 HOUSE'A GÖRE SORULAR
        questions = QuizData.getQuestionsByHouse(house).shuffled()

        // ❗ BU HOUSE İÇİN QUIZ YOKSA ÇIK
        if (questions.isEmpty()) {
            Toast.makeText(
                this,
                "Bu house için quiz yok",
                Toast.LENGTH_LONG
            ).show()
            finish()
            return
        }

        fun loadQuestion() {
            rgOptions.removeAllViews()
            val q = questions[index]
            tvQuestion.text = q.question

            q.options.forEachIndexed { i, option ->
                val rb = RadioButton(this)
                rb.text = option
                rb.id = i
                rgOptions.addView(rb)
            }
        }

        loadQuestion()

        btnNext.setOnClickListener {
            val selectedId = rgOptions.checkedRadioButtonId
            if (selectedId == questions[index].correctIndex) {
                score++
            }

            index++
            if (index < questions.size) {
                loadQuestion()
            } else {
                Toast.makeText(
                    this,
                    "Skor: $score / ${questions.size}",
                    Toast.LENGTH_LONG
                ).show()
                finish()
            }
        }
    }
}

