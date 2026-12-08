package com.leo.carteirinhadigital2devest.feature.turmas.domain.repository

import com.leo.carteirinhadigital2devest.feature.turmas.domain.model.Turma

interface TurmaRepository {
    suspend fun listar(): Result<List<Turma>>
}
