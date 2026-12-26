package com.example310419.quiz_app

data class Question(
    val questionText: String,
    val options: List<String>,
    val correctIndex: Int
)
