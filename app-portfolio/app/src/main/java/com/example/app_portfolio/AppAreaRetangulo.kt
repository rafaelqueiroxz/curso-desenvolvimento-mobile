package com.example.app_portfolio

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import java.util.Locale

class AppAreaRetangulo : AppCompatActivity() {

    private lateinit var enterBase: EditText
    private lateinit var enterHeight: EditText
    private lateinit var answer: TextView
    private lateinit var calculateButton: Button
    private lateinit var cleanButton: Button
    private lateinit var exitButton: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_calcular_area_retangulo)

        enterBase = findViewById(R.id.enterBase)
        enterHeight = findViewById(R.id.enterHeight)
        answer = findViewById(R.id.answer)
        calculateButton = findViewById(R.id.calculateButton)
        cleanButton = findViewById(R.id.cleanButton)
        exitButton = findViewById(R.id.exitButton)

        calculateButton.setOnClickListener {
            val baseStr = enterBase.text.toString().trim()
            val heightStr = enterHeight.text.toString().trim()

            if (baseStr.isNotEmpty() && heightStr.isNotEmpty()) {
                val base = baseStr.toDoubleOrNull()
                val height = heightStr.toDoubleOrNull()

                if (base != null && height != null) {
                    val area = base * height
                    answer.text = String.format(Locale.getDefault(), "%.2f", area)
                } else {
                    Toast.makeText(this, "Insira números válidos", Toast.LENGTH_SHORT).show()
                }
            } else {
                Toast.makeText(this, "Preencha a base e a altura", Toast.LENGTH_SHORT).show()
            }
        }

        cleanButton.setOnClickListener {
            enterBase.setText("")
            enterHeight.setText("")
            answer.text = ""
        }

        exitButton.setOnClickListener {
            finish()
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}
