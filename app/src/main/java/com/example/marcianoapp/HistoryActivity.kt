package com.example.marcianoapp

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.ListView
import androidx.appcompat.app.AppCompatActivity

class HistoryActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_history)

        val listViewHistory = findViewById<ListView>(R.id.listViewHistory)
        val buttonBack = findViewById<Button>(R.id.buttonBackHistory)

        val history = HistoryManager.getHistory()
        val adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, history)
        listViewHistory.adapter = adapter

        listViewHistory.setOnItemClickListener { _, _, position, _ ->
            val selectedCommand = history[position]
            
            // Move to top of history
            HistoryManager.addCommand(selectedCommand)
            adapter.notifyDataSetChanged()

            val mathOps = listOf("some", "somar", "subtraia", "subtrair", "multiplique", "multiplicar", "divida", "dividir", "agir")
            
            val isMathOperation = mathOps.any { selectedCommand.lowercase().contains(it) }

            if (isMathOperation) {
                val operation = mathOps.find { selectedCommand.lowercase().contains(it) } ?: selectedCommand
                val intent = Intent(this, MathActivity::class.java).apply {
                    putExtra("EXTRA_OPERATION", operation)
                }
                startActivity(intent)
            } else {
                val intent = Intent(this, ResponseActivity::class.java).apply {
                    putExtra("EXTRA_MESSAGE", selectedCommand)
                }
                startActivity(intent)
            }
        }

        buttonBack.setOnClickListener {
            finish()
        }
    }
}
