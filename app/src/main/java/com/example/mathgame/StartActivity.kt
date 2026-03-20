package com.example.mathgame

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity

class StartActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_start)

        val input = findViewById<EditText>(R.id.inputNumber)
        val startBtn = findViewById<Button>(R.id.startButton)

        startBtn.setOnClickListener {
            val num = input.text.toString().toIntOrNull() ?: 0
            if (num > 0) {
                val intent = Intent(this, QuestionActivity::class.java)
                intent.putExtra("totalQuestions", num)
                startActivity(intent)
            }
        }
    }
}