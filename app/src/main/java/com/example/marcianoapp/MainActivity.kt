package com.example.marcianoapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val editTextMessage = findViewById<EditText>(R.id.editTextMessage)
        val buttonSend = findViewById<Button>(R.id.buttonSend)
        val buttonHistory = findViewById<Button>(R.id.buttonHistory)

        buttonSend.setOnClickListener {
            val message = editTextMessage.text.toString().trim()

            HistoryManager.addCommand(message)
            
            val mathOps = listOf("some", "somar", "subtraia", "subtrair", "multiplique", "multiplicar", "divida", "dividir", "agir")
            
            val isMathOperation = mathOps.any { message.lowercase().contains(it) }

            if (isMathOperation) {
                val operation = mathOps.find { message.lowercase().contains(it) } ?: message
                val intent = Intent(this, MathActivity::class.java).apply {
                    putExtra("EXTRA_OPERATION", operation)
                }
                startActivity(intent)
            } else {
                val intent = Intent(this, ResponseActivity::class.java).apply {
                    putExtra("EXTRA_MESSAGE", message)
                }
                startActivity(intent)
            }
            
            // Clear the field so it's empty when we return
            editTextMessage.text.clear()
        }

        buttonHistory.setOnClickListener {
            val intent = Intent(this, HistoryActivity::class.java)
            startActivity(intent)
        }
    }
}
