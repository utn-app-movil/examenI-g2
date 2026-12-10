package cr.ac.utn.examenI.data.remote

import cr.ac.utn.examenI.data.local.ProdEntity
import retrofit2.Response
import retrofit2.http.*

interface ProdApiService {
    @GET("api/product-orders/catalog")
    suspend fun getCatalog(): Response<ApiResponse<CatalogResponseDto>>
    @GET("api/product-orders")
    suspend fun getAll(): Response<ApiResponse<List<ProdEntity>>>
    @POST("api/product-orders")
    suspend fun create(@Body item: ProdEntity): Response<ApiResponse<ProdEntity>>
    @PUT("api/product-orders/{id}")
    suspend fun update(@Path("id") id: String, @Body item: ProdEntity): Response<ApiResponse<ProdEntity>>
    @DELETE("api/product-orders/{id}")
    suspend fun delete(@Path("id") id: String): Response<ApiResponse<Unit>>
}
