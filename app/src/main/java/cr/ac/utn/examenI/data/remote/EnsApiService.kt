package cr.ac.utn.examenI.data.remote

import cr.ac.utn.examenI.data.local.EnsEntity
import cr.ac.utn.examenI.data.remote.catalog.*
import retrofit2.Response
import retrofit2.http.*

interface EnsApiService {
    @GET("api/lab-tests/catalog")
    suspend fun getCatalog(): Response<ApiResponse<EnsCatalogDto>>
    @GET("api/lab-tests")
    suspend fun getAll(): Response<ApiResponse<List<EnsEntity>>>
    @POST("api/lab-tests")
    suspend fun create(@Body item: EnsEntity): Response<ApiResponse<EnsEntity>>
    @PUT("api/lab-tests/{id}")
    suspend fun update(@Path("id") id: String, @Body item: EnsEntity): Response<ApiResponse<EnsEntity>>
    @DELETE("api/lab-tests/{id}")
    suspend fun delete(@Path("id") id: String): Response<ApiResponse<Unit>>
}
