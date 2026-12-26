package com.example310419.quiz_app

import android.os.Bundle
import android.util.Log
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import java.io.BufferedReader
import java.io.InputStreamReader

class QuizActivity : AppCompatActivity() {

    private val questionList = mutableListOf<Question>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_quiz)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.quiz_root)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        loadQuestionsFromAssets()
    }

    private fun loadQuestionsFromAssets() {
        try {
            val reader = BufferedReader(InputStreamReader(assets.open("questions.txt")))
            var line: String? = reader.readLine()

            while (line != null) {
                val parts = line.split("|")
                if (parts.size == 6) {
                    val questionText = parts[0].trim()
                    val options = listOf(
                        parts[1].trim(),
                        parts[2].trim(),
                        parts[3].trim(),
                        parts[4].trim()
                    )
                    val correctIndex = parts[5].trim().toInt()
                    questionList.add(Question(questionText, options, correctIndex))
                }
                line = reader.readLine()
            }

            reader.close()
            Log.d("QuizActivity", "Загружено вопросов: ${questionList.size}")
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
}
