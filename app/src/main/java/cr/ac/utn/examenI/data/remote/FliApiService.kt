package cr.ac.utn.examenI.data.remote

import cr.ac.utn.examenI.data.local.FliEntity
import cr.ac.utn.examenI.data.remote.catalog.*
import retrofit2.Response
import retrofit2.http.*

interface FliApiService {
    @GET("api/flights/catalog")
    suspend fun getCatalog(): Response<ApiResponse<FliCatalogDto>>
    @GET("api/flights")
    suspend fun getAll(): Response<ApiResponse<List<FliEntity>>>
    @POST("api/flights")
    suspend fun create(@Body item: FliEntity): Response<ApiResponse<FliEntity>>
    @PUT("api/flights/{id}")
    suspend fun update(@Path("id") id: String, @Body item: FliEntity): Response<ApiResponse<FliEntity>>
    @DELETE("api/flights/{id}")
    suspend fun delete(@Path("id") id: String): Response<ApiResponse<Unit>>
}
