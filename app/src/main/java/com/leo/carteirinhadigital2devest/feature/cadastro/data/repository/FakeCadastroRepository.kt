package com.leo.carteirinhadigital2devest.feature.cadastro.data.repository

import com.leo.carteirinhadigital2devest.feature.cadastro.domain.model.NovoUsuario
import com.leo.carteirinhadigital2devest.feature.cadastro.domain.repository.CadastroRepository
import kotlinx.coroutines.delay

/** Cadastro de mentira: ainda não existe endpoint na API, então apenas simula o envio. */
class FakeCadastroRepository : CadastroRepository {
    override suspend fun cadastrar(novoUsuario: NovoUsuario): Result<Unit> {
        delay(1200)
        return Result.success(Unit)
    }
}
