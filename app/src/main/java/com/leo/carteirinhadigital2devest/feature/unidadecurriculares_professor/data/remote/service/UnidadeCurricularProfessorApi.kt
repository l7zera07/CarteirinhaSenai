package com.leo.carteirinhadigital2devest.feature.unidadecurriculares_professor.data.remote.service

import com.leo.carteirinhadigital2devest.feature.unidadecurriculares_professor.data.remote.dto.UnidadeCurricularProfessorDto
import retrofit2.http.GET

interface UnidadeCurricularProfessorApi {
    @GET("professores/me/unidades-curriculares")
    suspend fun listar(): List<UnidadeCurricularProfessorDto>
}
