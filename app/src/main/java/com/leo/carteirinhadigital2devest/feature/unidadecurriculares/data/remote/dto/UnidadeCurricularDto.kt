package com.leo.carteirinhadigital2devest.feature.unidadecurriculares.data.remote.dto

import com.leo.carteirinhadigital2devest.feature.unidadecurriculares.domain.model.UnidadeCurricular
import kotlinx.serialization.Serializable

@Serializable
data class UnidadeCurricularDto(
    val id: String,
    val nome: String,
    val professor: String,
    val nota1: Double,
    val nota2: Double,
    val media: Double,
    val faltas: Int,
    val semestre: Int? = null
) {

    fun toDomain(): UnidadeCurricular {
        return UnidadeCurricular(
            id = id,
            nome = nome,
            professor = professor,
            nota1 = nota1,
            nota2 = nota2,
            media = media,
            faltas = faltas,
            semestre = semestre
        )
    }
}