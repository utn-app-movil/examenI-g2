package cr.ac.utn.examenI.data.remote

import cr.ac.utn.examenI.data.local.AppEntity
import cr.ac.utn.examenI.data.remote.catalog.*
import retrofit2.Response
import retrofit2.http.*

interface AppApiService {
    @GET("api/appointments/catalog")
    suspend fun getCatalog(): Response<ApiResponse<AppCatalogDto>>
    @GET("api/appointments")
    suspend fun getAll(): Response<ApiResponse<List<AppEntity>>>
    @POST("api/appointments")
    suspend fun create(@Body item: AppEntity): Response<ApiResponse<AppEntity>>
    @PUT("api/appointments/{id}")
    suspend fun update(@Path("id") id: String, @Body item: AppEntity): Response<ApiResponse<AppEntity>>
    @DELETE("api/appointments/{id}")
    suspend fun delete(@Path("id") id: String): Response<ApiResponse<Unit>>
}
