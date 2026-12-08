package com.leo.carteirinhadigital2devest.feature.unidadecurriculares.domain.repository

import com.leo.carteirinhadigital2devest.feature.unidadecurriculares.domain.model.UnidadeCurricular

interface UnidadeCurricularRepository {
    suspend fun listar():Result<List<UnidadeCurricular>>
}