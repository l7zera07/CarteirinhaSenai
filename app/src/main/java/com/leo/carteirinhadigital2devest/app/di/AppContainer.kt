package com.leo.carteirinhadigital2devest.app.di

import com.leo.carteirinhadigital2devest.core.auth.SessionTokenStore
import com.leo.carteirinhadigital2devest.feature.cadastro.domain.repository.CadastroRepository
import com.leo.carteirinhadigital2devest.feature.login.domain.repository.LoginRepository
import com.leo.carteirinhadigital2devest.feature.professor.domain.repository.ProfessorRepository
import com.leo.carteirinhadigital2devest.feature.turmas.domain.repository.TurmaRepository
import com.leo.carteirinhadigital2devest.feature.unidadecurriculares.domain.repository.UnidadeCurricularRepository
import com.leo.carteirinhadigital2devest.feature.unidadecurriculares_professor.domain.repository.UnidadeCurricularProfessorRepository

interface AppContainer {
    val sessionTokenStore: SessionTokenStore

    val loginRepository: LoginRepository

    val unidadeCurricularRepository: UnidadeCurricularRepository

    /** Turmas do professor autenticado (GET professores/me/turmas). */
    val turmaRepository: TurmaRepository

    /** UCs do professor autenticado (GET professores/me/unidades-curriculares). */
    val unidadeCurricularProfessorRepository: UnidadeCurricularProfessorRepository

    // Telas extras do protótipo que ainda não têm endpoint na API (dados de exemplo).
    val cadastroRepository: CadastroRepository

    val professorRepository: ProfessorRepository
}
