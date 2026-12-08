package com.leo.carteirinhadigital2devest.app.navigation

sealed class Routes(val route: String) {

    data object Login : Routes("login")

    data object Cadastro : Routes("cadastro")

    data object Carteirinha : Routes("carteirinha")

    data object HomeAluno : Routes("homeAluno")

    data object UCAluno : Routes("ucAluno")

    data object HomeProfessor : Routes("homeProfessor")

    data object Turmas : Routes("turmas")

    data object UCProfessor : Routes("ucProfessor")

    data object AlunosTurma : Routes("alunosTurma")

    data object Notas : Routes("notas")
}
