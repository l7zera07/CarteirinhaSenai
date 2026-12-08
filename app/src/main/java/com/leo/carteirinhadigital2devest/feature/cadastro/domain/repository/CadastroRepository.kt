package com.leo.carteirinhadigital2devest.feature.cadastro.domain.repository

import com.leo.carteirinhadigital2devest.feature.cadastro.domain.model.NovoUsuario

interface CadastroRepository {
    suspend fun cadastrar(novoUsuario: NovoUsuario): Result<Unit>
}
