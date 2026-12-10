package cr.ac.utn.examenI.data.remote

import cr.ac.utn.examenI.data.local.ShipEntity
import retrofit2.Response
import retrofit2.http.*

interface ShipApiService {
    @GET("api/shipping/catalog")
    suspend fun getCatalog(): Response<ApiResponse<CatalogResponseDto>>
    @GET("api/shipping")
    suspend fun getAll(): Response<ApiResponse<List<ShipEntity>>>
    @POST("api/shipping")
    suspend fun create(@Body item: ShipEntity): Response<ApiResponse<ShipEntity>>
    @PUT("api/shipping/{id}")
    suspend fun update(@Path("id") id: String, @Body item: ShipEntity): Response<ApiResponse<ShipEntity>>
    @DELETE("api/shipping/{id}")
    suspend fun delete(@Path("id") id: String): Response<ApiResponse<Unit>>
}
