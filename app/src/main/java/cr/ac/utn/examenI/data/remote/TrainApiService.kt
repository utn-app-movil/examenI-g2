package cr.ac.utn.examenI.data.remote

import cr.ac.utn.examenI.data.local.TrainEntity
import cr.ac.utn.examenI.data.remote.catalog.*
import retrofit2.Response
import retrofit2.http.*

interface TrainApiService {
    @GET("api/trainings/catalog")
    suspend fun getCatalog(): Response<ApiResponse<TrainCatalogDto>>
    @GET("api/trainings")
    suspend fun getAll(): Response<ApiResponse<List<TrainEntity>>>
    @POST("api/trainings")
    suspend fun create(@Body item: TrainEntity): Response<ApiResponse<TrainEntity>>
    @PUT("api/trainings/{id}")
    suspend fun update(@Path("id") id: String, @Body item: TrainEntity): Response<ApiResponse<TrainEntity>>
    @DELETE("api/trainings/{id}")
    suspend fun delete(@Path("id") id: String): Response<ApiResponse<Unit>>
}
