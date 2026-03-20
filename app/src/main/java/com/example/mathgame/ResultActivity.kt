package com.example.mathgame

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ResultActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_result)

        val correct = intent.getIntExtra("correct", 0)
        val wrong = intent.getIntExtra("wrong", 0)

        val correctTextView = findViewById<TextView>(R.id.correctText)
        val wrongTextView = findViewById<TextView>(R.id.wrongText)
        val restartButton = findViewById<Button>(R.id.restartButton)

        correctTextView.text = "Correct: $correct"
        wrongTextView.text = "Wrong: $wrong"

        restartButton.setOnClickListener {
            val intent = Intent(this, StartActivity::class.java)
            startActivity(intent)
            finish()
        }
    }
}