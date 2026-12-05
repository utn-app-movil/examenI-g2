package cr.ac.utn.examenI.data.remote

import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

data class LoginRequest(
    val username: String,
    val password: String
)

data class UserDto(
    val id: String,
    val name: String,
    val email: String,
    val role: String
)

data class CurrencyCatalogDto(
    val code: String,
    val rate: Double
)

data class LoginCatalogsDto(
    val currencies: List<CurrencyCatalogDto>? = null,
    val provinces: List<String>? = null
)

data class LoginResponse(
    val token: String,
    val user: UserDto,
    val catalogs: LoginCatalogsDto? = null
)

interface AuthApiService {
    @POST("api/auth/login")
    suspend fun login(@Body request: LoginRequest): Response<LoginResponse>
}
