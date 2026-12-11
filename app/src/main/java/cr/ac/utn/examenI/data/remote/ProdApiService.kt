package cr.ac.utn.examenI.data.remote

import cr.ac.utn.examenI.data.local.ProdEntity
import cr.ac.utn.examenI.data.remote.catalog.*
import retrofit2.Response
import retrofit2.http.*

interface ProdApiService {
    @GET("api/products/catalog")
    suspend fun getCatalog(): Response<ApiResponse<ProdCatalogDto>>
    @GET("api/products")
    suspend fun getAll(): Response<ApiResponse<List<ProdEntity>>>
    @POST("api/products")
    suspend fun create(@Body item: ProdEntity): Response<ApiResponse<ProdEntity>>
    @PUT("api/products/{id}")
    suspend fun update(@Path("id") id: String, @Body item: ProdEntity): Response<ApiResponse<ProdEntity>>
    @DELETE("api/products/{id}")
    suspend fun delete(@Path("id") id: String): Response<ApiResponse<Unit>>
}
