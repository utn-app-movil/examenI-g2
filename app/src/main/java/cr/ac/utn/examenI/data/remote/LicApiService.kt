package cr.ac.utn.examenI.data.remote

import cr.ac.utn.examenI.data.local.LicEntity
import cr.ac.utn.examenI.data.remote.catalog.*
import retrofit2.Response
import retrofit2.http.*

interface LicApiService {
    @GET("api/licenses/catalog")
    suspend fun getCatalog(): Response<ApiResponse<LicCatalogDto>>
    @GET("api/licenses")
    suspend fun getAll(): Response<ApiResponse<List<LicEntity>>>
    @POST("api/licenses")
    suspend fun create(@Body item: LicEntity): Response<ApiResponse<LicEntity>>
    @PUT("api/licenses/{id}")
    suspend fun update(@Path("id") id: String, @Body item: LicEntity): Response<ApiResponse<LicEntity>>
    @DELETE("api/licenses/{id}")
    suspend fun delete(@Path("id") id: String): Response<ApiResponse<Unit>>
}
