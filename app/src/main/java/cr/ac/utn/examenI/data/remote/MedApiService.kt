package cr.ac.utn.examenI.data.remote

import cr.ac.utn.examenI.data.local.MedEntity
import retrofit2.Response
import retrofit2.http.*

interface MedApiService {
    @GET("api/medications/catalog")
    suspend fun getCatalog(): Response<ApiResponse<CatalogResponseDto>>
    @GET("api/medications")
    suspend fun getAll(): Response<ApiResponse<List<MedEntity>>>
    @POST("api/medications")
    suspend fun create(@Body item: MedEntity): Response<ApiResponse<MedEntity>>
    @PUT("api/medications/{id}")
    suspend fun update(@Path("id") id: String, @Body item: MedEntity): Response<ApiResponse<MedEntity>>
    @DELETE("api/medications/{id}")
    suspend fun delete(@Path("id") id: String): Response<ApiResponse<Unit>>
}
