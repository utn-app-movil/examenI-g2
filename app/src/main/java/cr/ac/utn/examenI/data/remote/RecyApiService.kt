package cr.ac.utn.examenI.data.remote

import cr.ac.utn.examenI.data.local.RecyEntity
import cr.ac.utn.examenI.data.remote.catalog.*
import retrofit2.Response
import retrofit2.http.*

interface RecyApiService {
    @GET("api/recycling/catalog")
    suspend fun getCatalog(): Response<ApiResponse<RecyCatalogDto>>
    @GET("api/recycling")
    suspend fun getAll(): Response<ApiResponse<List<RecyEntity>>>
    @POST("api/recycling")
    suspend fun create(@Body item: RecyEntity): Response<ApiResponse<RecyEntity>>
    @PUT("api/recycling/{id}")
    suspend fun update(@Path("id") id: String, @Body item: RecyEntity): Response<ApiResponse<RecyEntity>>
    @DELETE("api/recycling/{id}")
    suspend fun delete(@Path("id") id: String): Response<ApiResponse<Unit>>
}
