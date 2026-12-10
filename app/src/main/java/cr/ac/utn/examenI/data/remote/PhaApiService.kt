package cr.ac.utn.examenI.data.remote

import cr.ac.utn.examenI.data.local.PhaEntity
import retrofit2.Response
import retrofit2.http.*

interface PhaApiService {
    @GET("api/pharmacy-sales/catalog")
    suspend fun getCatalog(): Response<ApiResponse<CatalogResponseDto>>
    @GET("api/pharmacy-sales")
    suspend fun getAll(): Response<ApiResponse<List<PhaEntity>>>
    @POST("api/pharmacy-sales")
    suspend fun create(@Body item: PhaEntity): Response<ApiResponse<PhaEntity>>
    @PUT("api/pharmacy-sales/{id}")
    suspend fun update(@Path("id") id: String, @Body item: PhaEntity): Response<ApiResponse<PhaEntity>>
    @DELETE("api/pharmacy-sales/{id}")
    suspend fun delete(@Path("id") id: String): Response<ApiResponse<Unit>>
}
