package com.leo.carteirinhadigital2devest.feature.turmas.data.remote.service

import com.leo.carteirinhadigital2devest.feature.turmas.data.remote.dto.TurmaDto
import retrofit2.http.GET

interface TurmaApi {
    @GET("professores/me/turmas")
    suspend fun listar(): List<TurmaDto>
}
