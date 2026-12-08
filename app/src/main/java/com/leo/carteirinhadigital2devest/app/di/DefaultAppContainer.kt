package com.leo.carteirinhadigital2devest.app.di

import com.leo.carteirinhadigital2devest.core.auth.SessionTokenStore
import com.leo.carteirinhadigital2devest.core.network.NetworkClient
import com.leo.carteirinhadigital2devest.feature.cadastro.data.repository.FakeCadastroRepository
import com.leo.carteirinhadigital2devest.feature.cadastro.domain.repository.CadastroRepository
import com.leo.carteirinhadigital2devest.feature.login.data.remote.service.AuthApi
import com.leo.carteirinhadigital2devest.feature.login.data.repository.ApiLoginRepositoryImpl
import com.leo.carteirinhadigital2devest.feature.login.domain.repository.LoginRepository
import com.leo.carteirinhadigital2devest.feature.professor.data.repository.FakeProfessorRepository
import com.leo.carteirinhadigital2devest.feature.professor.domain.repository.ProfessorRepository
import com.leo.carteirinhadigital2devest.feature.turmas.data.remote.service.TurmaApi
import com.leo.carteirinhadigital2devest.feature.turmas.data.repository.ApiTurmaRepositoryImpl
import com.leo.carteirinhadigital2devest.feature.turmas.domain.repository.TurmaRepository
import com.leo.carteirinhadigital2devest.feature.unidadecurriculares.data.remote.service.UnidadeCurricularApi
import com.leo.carteirinhadigital2devest.feature.unidadecurriculares.data.repository.ApiUnidadeCurricularRepositoryImpl
import com.leo.carteirinhadigital2devest.feature.unidadecurriculares.domain.repository.UnidadeCurricularRepository
import com.leo.carteirinhadigital2devest.feature.unidadecurriculares_professor.data.remote.service.UnidadeCurricularProfessorApi
import com.leo.carteirinhadigital2devest.feature.unidadecurriculares_professor.data.repository.ApiUnidadeCurricularProfessorRepositoryImpl
import com.leo.carteirinhadigital2devest.feature.unidadecurriculares_professor.domain.repository.UnidadeCurricularProfessorRepository

class DefaultAppContainer : AppContainer {

    override val sessionTokenStore: SessionTokenStore = SessionTokenStore()

    private val networkClient =
        NetworkClient(
            baseUrl = BASE_URL,
            sessionTokenStore = sessionTokenStore
        )

    // Login: cliente público (ainda não existe token).
    private val authApi: AuthApi by lazy {
        networkClient.createPublic(AuthApi::class.java)
    }

    // Demais chamadas: cliente autenticado (o AuthInterceptor envia o Bearer token).
    private val unidadeCurricularApi: UnidadeCurricularApi by lazy {
        networkClient.createAuthenticated(UnidadeCurricularApi::class.java)
    }

    private val turmaApi: TurmaApi by lazy {
        networkClient.createAuthenticated(TurmaApi::class.java)
    }

    private val unidadeCurricularProfessorApi: UnidadeCurricularProfessorApi by lazy {
        networkClient.createAuthenticated(UnidadeCurricularProfessorApi::class.java)
    }

    override val loginRepository: LoginRepository by lazy {
        ApiLoginRepositoryImpl(api = authApi)
    }

    override val unidadeCurricularRepository: UnidadeCurricularRepository by lazy {
        ApiUnidadeCurricularRepositoryImpl(api = unidadeCurricularApi)
    }

    override val turmaRepository: TurmaRepository by lazy {
        ApiTurmaRepositoryImpl(api = turmaApi)
    }

    override val unidadeCurricularProfessorRepository: UnidadeCurricularProfessorRepository by lazy {
        ApiUnidadeCurricularProfessorRepositoryImpl(api = unidadeCurricularProfessorApi)
    }

    // Sem endpoint na API: cadastro, alunos da turma e lançamento de notas usam dados de exemplo.
    override val cadastroRepository: CadastroRepository by lazy {
        FakeCadastroRepository()
    }

    override val professorRepository: ProfessorRepository by lazy {
        FakeProfessorRepository()
    }

    companion object {
        private const val BASE_URL = "http://10.0.2.2:8080/"
    }
}
