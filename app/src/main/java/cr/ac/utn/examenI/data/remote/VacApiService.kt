package cr.ac.utn.examenI.data.remote

import cr.ac.utn.examenI.data.local.VacEntity
import retrofit2.Response
import retrofit2.http.*

interface VacApiService {
    @GET("api/vaccines/catalog")
    suspend fun getCatalog(): Response<ApiResponse<CatalogResponseDto>>
    @GET("api/vaccines")
    suspend fun getAll(): Response<ApiResponse<List<VacEntity>>>
    @POST("api/vaccines")
    suspend fun create(@Body item: VacEntity): Response<ApiResponse<VacEntity>>
    @PUT("api/vaccines/{id}")
    suspend fun update(@Path("id") id: String, @Body item: VacEntity): Response<ApiResponse<VacEntity>>
    @DELETE("api/vaccines/{id}")
    suspend fun delete(@Path("id") id: String): Response<ApiResponse<Unit>>
}
