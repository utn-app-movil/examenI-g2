package cr.ac.utn.examenI.data.remote

import cr.ac.utn.examenI.data.local.BidEntity
import cr.ac.utn.examenI.data.remote.catalog.*
import retrofit2.Response
import retrofit2.http.*

interface BidApiService {
    @GET("api/bids/catalog")
    suspend fun getCatalog(): Response<ApiResponse<BidCatalogDto>>
    @GET("api/bids")
    suspend fun getAll(): Response<ApiResponse<List<BidEntity>>>
    @POST("api/bids")
    suspend fun create(@Body item: BidEntity): Response<ApiResponse<BidEntity>>
    @PUT("api/bids/{id}")
    suspend fun update(@Path("id") id: String, @Body item: BidEntity): Response<ApiResponse<BidEntity>>
    @DELETE("api/bids/{id}")
    suspend fun delete(@Path("id") id: String): Response<ApiResponse<Unit>>
}
