package cr.ac.utn.examenI.data.remote

import cr.ac.utn.examenI.data.local.InvEntity
import cr.ac.utn.examenI.data.remote.catalog.*
import retrofit2.Response
import retrofit2.http.*

interface InvApiService {
    @GET("api/inventory/catalog")
    suspend fun getCatalog(): Response<ApiResponse<InvCatalogDto>>
    @GET("api/inventory")
    suspend fun getAll(): Response<ApiResponse<List<InvEntity>>>
    @POST("api/inventory")
    suspend fun create(@Body item: InvEntity): Response<ApiResponse<InvEntity>>
    @PUT("api/inventory/{id}")
    suspend fun update(@Path("id") id: String, @Body item: InvEntity): Response<ApiResponse<InvEntity>>
    @DELETE("api/inventory/{id}")
    suspend fun delete(@Path("id") id: String): Response<ApiResponse<Unit>>
}
