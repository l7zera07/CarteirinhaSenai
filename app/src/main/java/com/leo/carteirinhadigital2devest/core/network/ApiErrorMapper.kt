package com.leo.carteirinhadigital2devest.core.network

import kotlinx.coroutines.CancellationException
import kotlinx.serialization.SerializationException
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json
import retrofit2.HttpException
import java.io.IOException

/** Traduz falhas do Retrofit/OkHttp em mensagens que a tela pode mostrar ao usuário. */
object ApiErrorMapper {

    private val json = Json { ignoreUnknownKeys = true }

    @Serializable
    private data class ErroBody(val message: String? = null)

    /** Executa a chamada da API e devolve Result já com a mensagem de erro tratada. */
    suspend fun <T> executar(chamada: suspend () -> T): Result<T> {
        return try {
            Result.success(chamada())
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            Result.failure(mapear(e))
        }
    }

    fun mapear(throwable: Throwable): Throwable {
        return when (throwable) {
            is HttpException -> mapearHttp(throwable)
            is IOException -> IllegalStateException(
                "Não foi possível conectar à API. Verifique se ela está rodando e a sua conexão."
            )
            is SerializationException -> IllegalStateException(
                "A resposta da API veio em um formato inesperado."
            )
            else -> IllegalStateException(
                throwable.message ?: "Erro inesperado ao falar com a API."
            )
        }
    }

    private fun mapearHttp(exception: HttpException): Throwable {
        val mensagemDaApi = runCatching {
            exception.response()?.errorBody()?.string()?.let { corpo ->
                json.decodeFromString<ErroBody>(corpo).message
            }
        }.getOrNull()

        val mensagem = when (exception.code()) {
            401 -> "Sessão expirada. Faça login novamente."
            403 -> "Você não tem permissão para acessar estes dados."
            404 -> "Recurso não encontrado na API."
            else -> mensagemDaApi ?: "Erro no servidor (${exception.code()})."
        }
        return IllegalStateException(mensagem)
    }
}
