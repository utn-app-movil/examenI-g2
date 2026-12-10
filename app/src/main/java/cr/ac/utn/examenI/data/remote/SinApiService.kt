package cr.ac.utn.examenI.data.remote

import cr.ac.utn.examenI.data.local.SinEntity
import retrofit2.Response
import retrofit2.http.*

interface SinApiService {
    @GET("api/sinpe/catalog")
    suspend fun getCatalog(): Response<ApiResponse<CatalogResponseDto>>
    @GET("api/sinpe")
    suspend fun getAll(): Response<ApiResponse<List<SinEntity>>>
    @POST("api/sinpe")
    suspend fun create(@Body item: SinEntity): Response<ApiResponse<SinEntity>>
    @PUT("api/sinpe/{id}")
    suspend fun update(@Path("id") id: String, @Body item: SinEntity): Response<ApiResponse<SinEntity>>
    @DELETE("api/sinpe/{id}")
    suspend fun delete(@Path("id") id: String): Response<ApiResponse<Unit>>
}
