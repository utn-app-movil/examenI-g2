package cr.ac.utn.examenI.data.remote

import cr.ac.utn.examenI.data.local.TrainEntity
import retrofit2.Response
import retrofit2.http.*

interface TrainApiService {
    @GET("api/training/catalog")
    suspend fun getCatalog(): Response<ApiResponse<CatalogResponseDto>>
    @GET("api/training")
    suspend fun getAll(): Response<ApiResponse<List<TrainEntity>>>
    @POST("api/training")
    suspend fun create(@Body item: TrainEntity): Response<ApiResponse<TrainEntity>>
    @PUT("api/training/{id}")
    suspend fun update(@Path("id") id: String, @Body item: TrainEntity): Response<ApiResponse<TrainEntity>>
    @DELETE("api/training/{id}")
    suspend fun delete(@Path("id") id: String): Response<ApiResponse<Unit>>
}
