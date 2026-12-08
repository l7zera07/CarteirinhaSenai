package com.leo.carteirinhadigital2devest.app.ui

import androidx.annotation.DrawableRes
import com.leo.carteirinhadigital2devest.R
import com.leo.carteirinhadigital2devest.feature.login.domain.model.UsuarioLogado

/** Foto exibida para o usuário: ilustração do professor ou a foto padrão do aluno. */
@DrawableRes
fun UsuarioLogado.avatarRes(): Int =
    if (ehProfessor) R.drawable.professor else R.drawable.login
