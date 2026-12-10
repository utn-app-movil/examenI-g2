package cr.ac.utn.examenI.data.remote

import cr.ac.utn.examenI.data.local.LibEntity
import retrofit2.Response
import retrofit2.http.*

interface LibApiService {
    @GET("api/books/catalog")
    suspend fun getCatalog(): Response<ApiResponse<CatalogResponseDto>>
    @GET("api/books")
    suspend fun getAll(): Response<ApiResponse<List<LibEntity>>>
    @POST("api/books")
    suspend fun create(@Body item: LibEntity): Response<ApiResponse<LibEntity>>
    @PUT("api/books/{id}")
    suspend fun update(@Path("id") id: String, @Body item: LibEntity): Response<ApiResponse<LibEntity>>
    @DELETE("api/books/{id}")
    suspend fun delete(@Path("id") id: String): Response<ApiResponse<Unit>>
}
