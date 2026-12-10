package cr.ac.utn.examenI.data.remote

import cr.ac.utn.examenI.data.local.PayenEntity
import retrofit2.Response
import retrofit2.http.*

interface PayenApiService {
    @GET("api/policy-payments/catalog")
    suspend fun getCatalog(): Response<ApiResponse<CatalogResponseDto>>
    @GET("api/policy-payments")
    suspend fun getAll(): Response<ApiResponse<List<PayenEntity>>>
    @POST("api/policy-payments")
    suspend fun create(@Body item: PayenEntity): Response<ApiResponse<PayenEntity>>
    @PUT("api/policy-payments/{id}")
    suspend fun update(@Path("id") id: String, @Body item: PayenEntity): Response<ApiResponse<PayenEntity>>
    @DELETE("api/policy-payments/{id}")
    suspend fun delete(@Path("id") id: String): Response<ApiResponse<Unit>>
}
