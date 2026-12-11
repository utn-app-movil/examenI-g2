package cr.ac.utn.examenI.data.remote

import cr.ac.utn.examenI.data.local.VacEntity
import cr.ac.utn.examenI.data.remote.catalog.*
import retrofit2.Response
import retrofit2.http.*

interface VacApiService {
    @GET("api/vaccinations/catalog")
    suspend fun getCatalog(): Response<ApiResponse<VacCatalogDto>>
    @GET("api/vaccinations")
    suspend fun getAll(): Response<ApiResponse<List<VacEntity>>>
    @POST("api/vaccinations")
    suspend fun create(@Body item: VacEntity): Response<ApiResponse<VacEntity>>
    @PUT("api/vaccinations/{id}")
    suspend fun update(@Path("id") id: String, @Body item: VacEntity): Response<ApiResponse<VacEntity>>
    @DELETE("api/vaccinations/{id}")
    suspend fun delete(@Path("id") id: String): Response<ApiResponse<Unit>>
}
