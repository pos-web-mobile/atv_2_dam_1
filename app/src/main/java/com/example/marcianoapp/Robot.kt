package com.example.marcianoapp

open class Marciano() {
    val pergunta = "Certamente"
    val grito = "Opa! Calma aí!"
    val pergunta_grito = "Relaxa, eu sei o que estou fazendo!"
    val eu = "A responsabilidade é sua"
    val vazio = "Não me incomode"
    val outro = "Tudo bem, como quiser"

    open fun responda(comando: String): String {
        comando.run {
            return when {
                isNullOrBlank() -> vazio
                contains("eu", ignoreCase = true) -> eu
                contains("?") && isUppercase() -> pergunta_grito
                isUppercase() -> grito
                contains("?") -> pergunta
                else -> outro
            }
        }
    }

    private fun String.isUppercase(): Boolean {
        val words = this.split(" ").filter { it.isNotBlank() }
        if (words.isEmpty()) return false
        return words.all { word -> word.any { it.isLetter() } && word.uppercase() == word }
    }
}

open class MarcianoAvancado(): Marciano() {
    open fun responda(comando: String, oper1: Double? = null, oper2: Double? = null): String {
        if (oper1 != null && oper2 != null) {
            val cmd = comando.lowercase()
            val res = when {
                cmd.contains("some") || cmd.contains("somar") -> "${oper1 + oper2}"
                cmd.contains("subtraia") || cmd.contains("subtrair") -> "${oper1 - oper2}"
                cmd.contains("multiplique") || cmd.contains("multiplicar") -> "${oper1 * oper2}"
                cmd.contains("divida") || cmd.contains("dividir") -> if (oper2 != 0.0) "${oper1 / oper2}" else "Não divida por zero"
                else -> null
            }
            return if (res != null) {
                if (res == "Gira para a esquerda!") "É pra já!\n$res" else "Essa eu sei. $res"
            } else {
                super.responda(comando)
            }
        }
        return super.responda(comando)
    }
}
