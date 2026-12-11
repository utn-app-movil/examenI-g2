package cr.ac.utn.examenI.data.remote

import cr.ac.utn.examenI.data.local.VehEntity
import cr.ac.utn.examenI.data.remote.catalog.*
import retrofit2.Response
import retrofit2.http.*

interface VehApiService {
    @GET("api/vehicles/catalog")
    suspend fun getCatalog(): Response<ApiResponse<VehCatalogDto>>
    @GET("api/vehicles")
    suspend fun getAll(): Response<ApiResponse<List<VehEntity>>>
    @POST("api/vehicles")
    suspend fun create(@Body item: VehEntity): Response<ApiResponse<VehEntity>>
    @PUT("api/vehicles/{id}")
    suspend fun update(@Path("id") id: String, @Body item: VehEntity): Response<ApiResponse<VehEntity>>
    @DELETE("api/vehicles/{id}")
    suspend fun delete(@Path("id") id: String): Response<ApiResponse<Unit>>
}
