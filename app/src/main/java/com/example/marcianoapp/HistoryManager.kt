package com.example.marcianoapp

object HistoryManager {
    private val history = mutableListOf<String>()

    fun addCommand(command: String) {
        if (command.isNotBlank()) {
            history.remove(command) // Remove if already exists to move to top
            history.add(0, command) // Add to the top of the list
        }
    }

    fun getHistory(): List<String> {
        return history
    }
}
