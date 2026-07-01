package com.example.marcianoapp

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ResponseActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_response)

        val message = intent.getStringExtra("EXTRA_MESSAGE") ?: ""
        val isMath = intent.getBooleanExtra("IS_MATH", false)
        
        val marciano = MarcianoPremium {
            "Gira para a direita!"
        }
        
        val response = if (isMath) {
            val num1 = intent.getDoubleExtra("EXTRA_NUM1", 0.0)
            val num2 = intent.getDoubleExtra("EXTRA_NUM2", 0.0)
            marciano.responda(message, num1, num2)
        } else {
            marciano.responda(message)
        }

        val textViewResponse = findViewById<TextView>(R.id.textViewResponse)
        textViewResponse.text = response

        val buttonBack = findViewById<Button>(R.id.buttonBack)
        buttonBack.setOnClickListener {
            finish()
        }
    }
}
