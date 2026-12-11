package cr.ac.utn.examenI.data.remote

import cr.ac.utn.examenI.data.local.WatEntity
import cr.ac.utn.examenI.data.remote.catalog.*
import retrofit2.Response
import retrofit2.http.*

interface WatApiService {
    @GET("api/water-readings/catalog")
    suspend fun getCatalog(): Response<ApiResponse<WatCatalogDto>>
    @GET("api/water-readings")
    suspend fun getAll(): Response<ApiResponse<List<WatEntity>>>
    @POST("api/water-readings")
    suspend fun create(@Body item: WatEntity): Response<ApiResponse<WatEntity>>
    @PUT("api/water-readings/{id}")
    suspend fun update(@Path("id") id: String, @Body item: WatEntity): Response<ApiResponse<WatEntity>>
    @DELETE("api/water-readings/{id}")
    suspend fun delete(@Path("id") id: String): Response<ApiResponse<Unit>>
}
