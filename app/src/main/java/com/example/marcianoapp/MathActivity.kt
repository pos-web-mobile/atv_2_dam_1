package com.example.marcianoapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MathActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_math)

        val operation = intent.getStringExtra("EXTRA_OPERATION") ?: ""
        findViewById<TextView>(R.id.textViewMathTitle).text = "Operação: $operation"

        val editTextNum1 = findViewById<EditText>(R.id.editTextNum1)
        val editTextNum2 = findViewById<EditText>(R.id.editTextNum2)
        val buttonCalculate = findViewById<Button>(R.id.buttonCalculate)

        buttonCalculate.setOnClickListener {
            val num1 = editTextNum1.text.toString().toDoubleOrNull() ?: 0.0
            val num2 = editTextNum2.text.toString().toDoubleOrNull() ?: 0.0

            val intent = Intent(this, ResponseActivity::class.java).apply {
                putExtra("EXTRA_MESSAGE", operation)
                putExtra("EXTRA_NUM1", num1)
                putExtra("EXTRA_NUM2", num2)
                putExtra("IS_MATH", true)
            }
            startActivity(intent)
            finish() // Return to main after seeing response
        }
    }
}
