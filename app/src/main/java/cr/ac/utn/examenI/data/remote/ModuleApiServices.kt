package cr.ac.utn.examenI.data.remote

import cr.ac.utn.examenI.data.local.AppEntity
import cr.ac.utn.examenI.data.local.BidEntity
import cr.ac.utn.examenI.data.local.CliEntity
import cr.ac.utn.examenI.data.local.DashEntity
import cr.ac.utn.examenI.data.local.EnsEntity
import cr.ac.utn.examenI.data.local.EveEntity
import cr.ac.utn.examenI.data.local.ExchEntity
import cr.ac.utn.examenI.data.local.FliEntity
import cr.ac.utn.examenI.data.local.InvEntity
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path

// Generic Catalog DTO for modules that return lists or maps of strings
data class CatalogResponseDto(
    val doctors: List<String>? = null,
    val specialties: List<String>? = null,
    val articles: List<String>? = null,
    val services: List<String>? = null,
    val contributionTypes: List<String>? = null,
    val fiscalYears: List<Int>? = null,
    val testTypes: List<String>? = null,
    val companies: List<String>? = null,
    val insuranceTypes: List<String>? = null,
    val eventTypes: List<String>? = null,
    val venues: List<String>? = null,
    val currencies: List<String>? = null,
    val banks: List<String>? = null,
    val airports: List<String>? = null,
    val airplaneModels: List<String>? = null,
    val suppliers: List<String>? = null,
    val categories: List<String>? = null
)

// --- 1. App (Appointments) ---
interface AppApiService {
    @GET("api/appointments/catalog")
    suspend fun getCatalog(): Response<CatalogResponseDto>

    @GET("api/appointments")
    suspend fun getAll(): Response<List<AppEntity>>

    @POST("api/appointments")
    suspend fun create(@Body item: AppEntity): Response<AppEntity>

    @PUT("api/appointments/{id}")
    suspend fun update(@Path("id") id: String, @Body item: AppEntity): Response<AppEntity>

    @DELETE("api/appointments/{id}")
    suspend fun delete(@Path("id") id: String): Response<Unit>
}

// --- 2. Bid (Subastas) ---
interface BidApiService {
    @GET("api/bids/catalog")
    suspend fun getCatalog(): Response<CatalogResponseDto>

    @GET("api/bids")
    suspend fun getAll(): Response<List<BidEntity>>

    @POST("api/bids")
    suspend fun create(@Body item: BidEntity): Response<BidEntity>

    @PUT("api/bids/{id}")
    suspend fun update(@Path("id") id: String, @Body item: BidEntity): Response<BidEntity>

    @DELETE("api/bids/{id}")
    suspend fun delete(@Path("id") id: String): Response<Unit>
}

// --- 3. Cli (Clientes) ---
interface CliApiService {
    @GET("api/clients/catalog")
    suspend fun getCatalog(): Response<CatalogResponseDto>

    @GET("api/clients")
    suspend fun getAll(): Response<List<CliEntity>>

    @POST("api/clients")
    suspend fun create(@Body item: CliEntity): Response<CliEntity>

    @PUT("api/clients/{id}")
    suspend fun update(@Path("id") id: String, @Body item: CliEntity): Response<CliEntity>

    @DELETE("api/clients/{id}")
    suspend fun delete(@Path("id") id: String): Response<Unit>
}

// --- 4. Dash (Dashboard) ---
interface DashApiService {
    @GET("api/dashboard/catalog")
    suspend fun getCatalog(): Response<CatalogResponseDto>

    @GET("api/dashboard")
    suspend fun getAll(): Response<List<DashEntity>>

    @POST("api/dashboard")
    suspend fun create(@Body item: DashEntity): Response<DashEntity>

    @PUT("api/dashboard/{id}")
    suspend fun update(@Path("id") id: String, @Body item: DashEntity): Response<DashEntity>

    @DELETE("api/dashboard/{id}")
    suspend fun delete(@Path("id") id: String): Response<Unit>
}

// --- 5. Ens (Lab Tests / Insurance) ---
interface EnsApiService {
    @GET("api/lab-tests/catalog")
    suspend fun getCatalog(): Response<CatalogResponseDto>

    @GET("api/lab-tests")
    suspend fun getAll(): Response<List<EnsEntity>>

    @POST("api/lab-tests")
    suspend fun create(@Body item: EnsEntity): Response<EnsEntity>

    @PUT("api/lab-tests/{id}")
    suspend fun update(@Path("id") id: String, @Body item: EnsEntity): Response<EnsEntity>

    @DELETE("api/lab-tests/{id}")
    suspend fun delete(@Path("id") id: String): Response<Unit>
}

// --- 6. Eve (Events) ---
interface EveApiService {
    @GET("api/events/catalog")
    suspend fun getCatalog(): Response<CatalogResponseDto>

    @GET("api/events")
    suspend fun getAll(): Response<List<EveEntity>>

    @POST("api/events")
    suspend fun create(@Body item: EveEntity): Response<EveEntity>

    @PUT("api/events/{id}")
    suspend fun update(@Path("id") id: String, @Body item: EveEntity): Response<EveEntity>

    @DELETE("api/events/{id}")
    suspend fun delete(@Path("id") id: String): Response<Unit>
}

// --- 7. Exch (Exchanges) ---
interface ExchApiService {
    @GET("api/exchanges/catalog")
    suspend fun getCatalog(): Response<CatalogResponseDto>

    @GET("api/exchanges")
    suspend fun getAll(): Response<List<ExchEntity>>

    @POST("api/exchanges")
    suspend fun create(@Body item: ExchEntity): Response<ExchEntity>

    @PUT("api/exchanges/{id}")
    suspend fun update(@Path("id") id: String, @Body item: ExchEntity): Response<ExchEntity>

    @DELETE("api/exchanges/{id}")
    suspend fun delete(@Path("id") id: String): Response<Unit>
}

// --- 8. Fli (Flights) ---
interface FliApiService {
    @GET("api/flights/catalog")
    suspend fun getCatalog(): Response<CatalogResponseDto>

    @GET("api/flights")
    suspend fun getAll(): Response<List<FliEntity>>

    @POST("api/flights")
    suspend fun create(@Body item: FliEntity): Response<FliEntity>

    @PUT("api/flights/{id}")
    suspend fun update(@Path("id") id: String, @Body item: FliEntity): Response<FliEntity>

    @DELETE("api/flights/{id}")
    suspend fun delete(@Path("id") id: String): Response<Unit>
}

// --- 9. Inv (Inventory) ---
interface InvApiService {
    @GET("api/inventory/catalog")
    suspend fun getCatalog(): Response<CatalogResponseDto>

    @GET("api/inventory")
    suspend fun getAll(): Response<List<InvEntity>>

    @POST("api/inventory")
    suspend fun create(@Body item: InvEntity): Response<InvEntity>

    @PUT("api/inventory/{id}")
    suspend fun update(@Path("id") id: String, @Body item: InvEntity): Response<InvEntity>

    @DELETE("api/inventory/{id}")
    suspend fun delete(@Path("id") id: String): Response<Unit>
}
