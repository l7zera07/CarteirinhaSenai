package com.leo.carteirinhadigital2devest.app.navigation

import android.widget.Toast
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.leo.carteirinhadigital2devest.app.di.AppContainer
import com.leo.carteirinhadigital2devest.app.session.SessionViewModel
import com.leo.carteirinhadigital2devest.app.session.SessionViewModelFactory
import com.leo.carteirinhadigital2devest.app.ui.AppShell
import com.leo.carteirinhadigital2devest.feature.cadastro.presentation.CadastroViewModel
import com.leo.carteirinhadigital2devest.feature.cadastro.presentation.screen.CadastroScreen
import com.leo.carteirinhadigital2devest.feature.carteirinha.presetantion.screen.CarteirinhaScreen
import com.leo.carteirinhadigital2devest.feature.home_aluno.presentation.screen.HomeScreen
import com.leo.carteirinhadigital2devest.feature.login.domain.model.UsuarioLogado
import com.leo.carteirinhadigital2devest.feature.login.presentation.LoginViewModel
import com.leo.carteirinhadigital2devest.feature.login.presentation.factory.LoginViewModelFactory
import com.leo.carteirinhadigital2devest.feature.login.presentation.screen.LoginScreen
import com.leo.carteirinhadigital2devest.feature.professor.presentation.ProfessorViewModel
import com.leo.carteirinhadigital2devest.feature.professor.presentation.screen.AlunosTurmaScreen
import com.leo.carteirinhadigital2devest.feature.professor.presentation.screen.HomeProfessorScreen
import com.leo.carteirinhadigital2devest.feature.professor.presentation.screen.NotasScreen
import com.leo.carteirinhadigital2devest.feature.turmas.presentation.TurmasViewModel
import com.leo.carteirinhadigital2devest.feature.turmas.presentation.factory.TurmasViewModelFactory
import com.leo.carteirinhadigital2devest.feature.turmas.presentation.screen.TurmasScreen
import com.leo.carteirinhadigital2devest.feature.unidadecurriculares_professor.presentation.UnidadeCurricularProfessorViewModel
import com.leo.carteirinhadigital2devest.feature.unidadecurriculares_professor.presentation.factory.UnidadeCurricularProfessorViewModelFactory
import com.leo.carteirinhadigital2devest.feature.unidadecurriculares_professor.presentation.screen.UnidadeCurricularProfessorScreen
import com.leo.carteirinhadigital2devest.feature.unidadecurriculares.presentation.UnidadeCurricularViewModel
import com.leo.carteirinhadigital2devest.feature.unidadecurriculares.presentation.factory.UnidadeCurricularViewModelFactory
import com.leo.carteirinhadigital2devest.feature.unidadecurriculares.presentation.screen.UnidadeCurricularScreen

@Composable
fun AppNavHost(
    navController: NavHostController,
    darkTheme: Boolean,
    onDarkThemeChange: (Boolean) -> Unit,
    container: AppContainer
) {
    val sessionFactory = remember(container.sessionTokenStore) {
        SessionViewModelFactory(
            sessionTokenStore = container.sessionTokenStore
        )
    }

    val sessionViewModel: SessionViewModel = viewModel(factory = sessionFactory)
    val usuarioLogado by sessionViewModel.usuarioLogado.collectAsStateWithLifecycle()
    val usuario = usuarioLogado

    // A escolha turma -> aluno -> notas vive aqui para atravessar as três telas.
    val professorFactory = remember(container.professorRepository) {
        viewModelFactory {
            initializer { ProfessorViewModel(repository = container.professorRepository) }
        }
    }
    val professorViewModel: ProfessorViewModel = viewModel(factory = professorFactory)

    fun logout() {
        sessionViewModel.limparSessao()
        professorViewModel.limpar()
        navController.navigate(Routes.Login.route) {
            popUpTo(navController.graph.findStartDestination().id) {
                inclusive = true
            }
            launchSingleTop = true
        }
    }

    @Composable
    fun Tela(
        title: String,
        usuario: UsuarioLogado,
        canNavigateBack: Boolean,
        fundoCinza: Boolean = false,
        content: @Composable (Modifier) -> Unit
    ) {
        AppShell(
            title = title,
            usuarioLogado = usuario,
            canNavigateBack = canNavigateBack,
            fundoCinza = fundoCinza,
            darkTheme = darkTheme,
            onDarkThemeChange = onDarkThemeChange,
            onNavigateBack = { navController.popBackStack() },
            onLogout = { logout() }
        ) { innerPadding ->
            content(
                Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            )
        }
    }

    NavHost(
        navController = navController,
        startDestination = Routes.Login.route
    ) {

        composable(Routes.Login.route) {
            val loginFactory = remember(container.loginRepository) {
                LoginViewModelFactory(
                    repository = container.loginRepository
                )
            }

            val loginViewModel: LoginViewModel = viewModel(factory = loginFactory)

            LoginScreen(
                viewModel = loginViewModel,
                onCriarContaClick = {
                    navController.navigate(Routes.Cadastro.route) {
                        launchSingleTop = true
                    }
                },
                onLoginSucesso = { logado ->
                    sessionViewModel.setUsuarioLogado(logado)
                    val destino = if (logado.ehProfessor) {
                        Routes.HomeProfessor.route
                    } else {
                        Routes.HomeAluno.route
                    }
                    navController.navigate(destino) {
                        popUpTo(Routes.Login.route) {
                            inclusive = true
                        }
                        launchSingleTop = true
                    }
                }
            )
        }

        composable(Routes.Cadastro.route) {
            val context = LocalContext.current
            val cadastroFactory = remember(container.cadastroRepository) {
                viewModelFactory {
                    initializer { CadastroViewModel(repository = container.cadastroRepository) }
                }
            }
            val cadastroViewModel: CadastroViewModel = viewModel(factory = cadastroFactory)

            CadastroScreen(
                viewModel = cadastroViewModel,
                onVoltarParaLogin = { navController.popBackStack() },
                onCadastroConcluido = {
                    Toast.makeText(
                        context,
                        "Conta criada! Agora é só entrar.",
                        Toast.LENGTH_LONG
                    ).show()
                    navController.popBackStack()
                }
            )
        }

        composable(Routes.HomeAluno.route) {
            if (usuario == null) {
                RedirecionarParaLogin(navController)
            } else {
                Tela(title = "Início", usuario = usuario, canNavigateBack = false) { modifier ->
                    HomeScreen(
                        usuarioLogado = usuario,
                        onUnidadeCurricularClick = {
                            navController.navigate(Routes.UCAluno.route)
                        },
                        onCarteirinhaClick = {
                            navController.navigate(Routes.Carteirinha.route)
                        },
                        modifier = modifier
                    )
                }
            }
        }

        composable(Routes.HomeProfessor.route) {
            if (usuario == null) {
                RedirecionarParaLogin(navController)
            } else {
                Tela(title = "Início", usuario = usuario, canNavigateBack = false) { modifier ->
                    HomeProfessorScreen(
                        onUnidadeCurricularClick = {
                            navController.navigate(Routes.UCProfessor.route)
                        },
                        onTurmasClick = {
                            navController.navigate(Routes.Turmas.route)
                        },
                        onCarteirinhaClick = {
                            navController.navigate(Routes.Carteirinha.route)
                        },
                        modifier = modifier
                    )
                }
            }
        }

        composable(Routes.Carteirinha.route) {
            if (usuario == null) {
                RedirecionarParaLogin(navController)
            } else {
                Tela(title = "Carteirinha", usuario = usuario, canNavigateBack = true) { modifier ->
                    CarteirinhaScreen(
                        usuarioLogado = usuario,
                        modifier = modifier
                    )
                }
            }
        }

        composable(Routes.UCAluno.route) {
            if (usuario == null) {
                RedirecionarParaLogin(navController)
            } else {
                val ucFactory = remember(container.unidadeCurricularRepository) {
                    UnidadeCurricularViewModelFactory(
                        repository = container.unidadeCurricularRepository
                    )
                }
                val ucViewModel: UnidadeCurricularViewModel = viewModel(factory = ucFactory)

                Tela(
                    title = "Unidades Curriculares",
                    usuario = usuario,
                    canNavigateBack = true,
                    fundoCinza = true
                ) { modifier ->
                    UnidadeCurricularScreen(
                        viewModel = ucViewModel,
                        modifier = modifier
                    )
                }
            }
        }

        composable(Routes.Turmas.route) {
            if (usuario == null) {
                RedirecionarParaLogin(navController)
            } else {
                val turmasFactory = remember(container.turmaRepository) {
                    TurmasViewModelFactory(
                        repository = container.turmaRepository
                    )
                }
                val turmasViewModel: TurmasViewModel = viewModel(factory = turmasFactory)

                Tela(
                    title = "Turmas",
                    usuario = usuario,
                    canNavigateBack = true,
                    fundoCinza = true
                ) { modifier ->
                    TurmasScreen(
                        viewModel = turmasViewModel,
                        onTurmaClick = { turma ->
                            professorViewModel.selecionarTurma(turma.codigo)
                            navController.navigate(Routes.AlunosTurma.route)
                        },
                        modifier = modifier
                    )
                }
            }
        }

        composable(Routes.UCProfessor.route) {
            if (usuario == null) {
                RedirecionarParaLogin(navController)
            } else {
                val ucProfessorFactory = remember(container.unidadeCurricularProfessorRepository) {
                    UnidadeCurricularProfessorViewModelFactory(
                        repository = container.unidadeCurricularProfessorRepository
                    )
                }
                val ucProfessorViewModel: UnidadeCurricularProfessorViewModel =
                    viewModel(factory = ucProfessorFactory)

                Tela(
                    title = "Unidades Curriculares",
                    usuario = usuario,
                    canNavigateBack = true,
                    fundoCinza = true
                ) { modifier ->
                    UnidadeCurricularProfessorScreen(
                        viewModel = ucProfessorViewModel,
                        modifier = modifier
                    )
                }
            }
        }

        composable(Routes.AlunosTurma.route) {
            if (usuario == null) {
                RedirecionarParaLogin(navController)
            } else {
                Tela(title = "Alunos", usuario = usuario, canNavigateBack = true, fundoCinza = true) { modifier ->
                    AlunosTurmaScreen(
                        viewModel = professorViewModel,
                        onAlunoClick = { aluno ->
                            professorViewModel.selecionarAluno(aluno)
                            navController.navigate(Routes.Notas.route)
                        },
                        onSemTurma = { navController.popBackStack() },
                        modifier = modifier
                    )
                }
            }
        }

        composable(Routes.Notas.route) {
            if (usuario == null) {
                RedirecionarParaLogin(navController)
            } else {
                Tela(title = "Notas", usuario = usuario, canNavigateBack = true, fundoCinza = true) { modifier ->
                    NotasScreen(
                        viewModel = professorViewModel,
                        onSemSelecao = { navController.popBackStack() },
                        modifier = modifier
                    )
                }
            }
        }
    }
}

@Composable
private fun RedirecionarParaLogin(
    navController: NavHostController
) {
    LaunchedEffect(Unit) {
        navController.navigate(Routes.Login.route) {
            popUpTo(navController.graph.findStartDestination().id) {
                inclusive = true
            }
            launchSingleTop = true
        }
    }
}
