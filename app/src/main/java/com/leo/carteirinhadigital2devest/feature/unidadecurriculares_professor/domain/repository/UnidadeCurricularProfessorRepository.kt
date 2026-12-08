package com.leo.carteirinhadigital2devest.feature.unidadecurriculares_professor.domain.repository

import com.leo.carteirinhadigital2devest.feature.unidadecurriculares_professor.domain.model.UnidadeCurricularProfessor

interface UnidadeCurricularProfessorRepository {
    suspend fun listar(): Result<List<UnidadeCurricularProfessor>>
}
