package com.example.marcianoapp

fun interface MarcianoInterface {
    fun agir(): String
}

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
            val res = when(comando.lowercase()) {
                "some" -> oper1 + oper2
                "subtraia" -> oper1 - oper2
                "multiplique" -> oper1 * oper2
                "divida" -> if (oper2 != 0.0) oper1 / oper2 else "Não divida por zero"
                else -> "Ou não"
            }
            return "Essa eu sei. $res"
        }
        else return super.responda(comando)
    }
}

open class MarcianoPremium(val acao: MarcianoInterface): MarcianoAvancado() {
    override fun responda(comando: String): String {
        return if (comando.lowercase() == "agir") {
            "É pra já!\n${acao.agir()}"
        } else super.responda(comando)
    }
}
