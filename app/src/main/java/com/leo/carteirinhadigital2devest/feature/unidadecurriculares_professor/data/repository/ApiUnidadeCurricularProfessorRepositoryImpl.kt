package com.leo.carteirinhadigital2devest.feature.unidadecurriculares_professor.data.repository

import com.leo.carteirinhadigital2devest.core.network.ApiErrorMapper
import com.leo.carteirinhadigital2devest.feature.unidadecurriculares_professor.data.remote.service.UnidadeCurricularProfessorApi
import com.leo.carteirinhadigital2devest.feature.unidadecurriculares_professor.domain.model.UnidadeCurricularProfessor
import com.leo.carteirinhadigital2devest.feature.unidadecurriculares_professor.domain.repository.UnidadeCurricularProfessorRepository

class ApiUnidadeCurricularProfessorRepositoryImpl(
    private val api: UnidadeCurricularProfessorApi
) : UnidadeCurricularProfessorRepository {

    override suspend fun listar(): Result<List<UnidadeCurricularProfessor>> {
        return ApiErrorMapper.executar {
            api.listar().map { it.toDomain() }
        }
    }
}
