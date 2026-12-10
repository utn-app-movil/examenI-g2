package cr.ac.utn.examenI.data.remote

import cr.ac.utn.examenI.data.local.MarkEntity
import retrofit2.Response
import retrofit2.http.*

interface MarkApiService {
    @GET("api/marketing/catalog")
    suspend fun getCatalog(): Response<ApiResponse<CatalogResponseDto>>
    @GET("api/marketing")
    suspend fun getAll(): Response<ApiResponse<List<MarkEntity>>>
    @POST("api/marketing")
    suspend fun create(@Body item: MarkEntity): Response<ApiResponse<MarkEntity>>
    @PUT("api/marketing/{id}")
    suspend fun update(@Path("id") id: String, @Body item: MarkEntity): Response<ApiResponse<MarkEntity>>
    @DELETE("api/marketing/{id}")
    suspend fun delete(@Path("id") id: String): Response<ApiResponse<Unit>>
}
