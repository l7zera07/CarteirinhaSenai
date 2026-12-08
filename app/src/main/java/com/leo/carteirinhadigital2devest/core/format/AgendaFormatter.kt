package com.leo.carteirinhadigital2devest.core.format

import java.text.Normalizer

private val ACENTOS = Regex("\\p{Mn}+")

/** ["SEGUNDA", "QUARTA"] -> "Seg · Qua" */
fun List<String>.formatarDiasSemana(): String {
    if (isEmpty()) return "-"
    return joinToString(" · ") { abreviarDia(it) }
}

/** "19:00" e "22:30" -> "19:00 – 22:30" */
fun formatarHorario(inicio: String, fim: String): String {
    return when {
        inicio.isBlank() && fim.isBlank() -> "-"
        fim.isBlank() -> inicio
        inicio.isBlank() -> fim
        else -> "$inicio – $fim"
    }
}

private fun abreviarDia(dia: String): String {
    val normalizado = Normalizer
        .normalize(dia.trim(), Normalizer.Form.NFD)
        .replace(ACENTOS, "")
        .uppercase()

    return when {
        normalizado.startsWith("SEG") -> "Seg"
        normalizado.startsWith("TER") -> "Ter"
        normalizado.startsWith("QUA") -> "Qua"
        normalizado.startsWith("QUI") -> "Qui"
        normalizado.startsWith("SEX") -> "Sex"
        normalizado.startsWith("SAB") -> "Sáb"
        normalizado.startsWith("DOM") -> "Dom"
        else -> dia.trim().lowercase().replaceFirstChar { it.uppercase() }
    }
}
