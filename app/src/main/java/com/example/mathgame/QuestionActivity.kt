package com.example.mathgame

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class QuestionActivity : AppCompatActivity() {

    var totalQuestions = 0
    var currentQuestion = 0
    var correct = 0
    var wrong = 0
    var num1 = 0
    var num2 = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_question)

        totalQuestions = intent.getIntExtra("totalQuestions", 0)

        generateQuestion()

        val nextBtn = findViewById<Button>(R.id.nextButton)
        val cancelBtn = findViewById<Button>(R.id.cancelButton)

        nextBtn.setOnClickListener { checkAnswer() }
        cancelBtn.setOnClickListener { finish() }
    }

    fun generateQuestion() {
        num1 = (1..20).random()
        num2 = (1..20).random()

        findViewById<TextView>(R.id.questionText).text = "$num1 + $num2 = ?"
        findViewById<TextView>(R.id.scoreText).text = "Correct: $correct   Wrong: $wrong"
        findViewById<TextView>(R.id.questionCounter).text = "Question ${currentQuestion + 1} of $totalQuestions"
    }

    fun checkAnswer() {
        val answerInput = findViewById<EditText>(R.id.answerInput)

        if (answerInput.text.toString().isEmpty()) {
            Toast.makeText(this, "Please enter an answer!", Toast.LENGTH_SHORT).show()
            return
        }

        val userAnswer = answerInput.text.toString().toIntOrNull() ?: -1

        if (userAnswer == num1 + num2) correct++
        else wrong++

        currentQuestion++

        if (currentQuestion == totalQuestions) {
            val intent = Intent(this, ResultActivity::class.java)
            intent.putExtra("correct", correct)
            intent.putExtra("wrong", wrong)
            startActivity(intent)
            finish()
        } else {
            answerInput.text.clear()
            generateQuestion()
        }
    }
}