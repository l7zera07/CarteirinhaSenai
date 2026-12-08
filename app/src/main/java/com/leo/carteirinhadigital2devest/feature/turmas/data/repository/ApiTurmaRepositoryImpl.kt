package com.leo.carteirinhadigital2devest.feature.turmas.data.repository

import com.leo.carteirinhadigital2devest.core.network.ApiErrorMapper
import com.leo.carteirinhadigital2devest.feature.turmas.data.remote.service.TurmaApi
import com.leo.carteirinhadigital2devest.feature.turmas.domain.model.Turma
import com.leo.carteirinhadigital2devest.feature.turmas.domain.repository.TurmaRepository

class ApiTurmaRepositoryImpl(
    private val api: TurmaApi
) : TurmaRepository {

    override suspend fun listar(): Result<List<Turma>> {
        return ApiErrorMapper.executar {
            api.listar().map { it.toDomain() }
        }
    }
}
