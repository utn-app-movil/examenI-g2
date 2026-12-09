package cr.ac.utn.examenI.data.remote

import cr.ac.utn.examenI.data.local.*
import retrofit2.Response
import retrofit2.http.*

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
    val categories: List<String>? = null,
    val branches: List<String>? = null,
    val availableBooks: List<String>? = null,
    val licenseCategories: List<String>? = null,
    val channels: List<String>? = null,
    val targetAudiences: List<String>? = null,
    val medications: List<String>? = null,
    val priorities: List<String>? = null,
    val payPeriods: List<String>? = null,
    val paymentMethods: List<String>? = null,
    val statuses: List<String>? = null,
    val degrees: List<String>? = null,
    val materialTypes: List<String>? = null,
    val courses: List<String>? = null,
    val manufacturers: List<String>? = null,
    val vehicleModels: List<String>? = null
)

// 1. App
interface AppApiService {
    @GET("api/appointments/catalog")
    suspend fun getCatalog(): Response<ApiResponse<CatalogResponseDto>>
    @GET("api/appointments")
    suspend fun getAll(): Response<ApiResponse<List<AppEntity>>>
    @POST("api/appointments")
    suspend fun create(@Body item: AppEntity): Response<ApiResponse<AppEntity>>
    @PUT("api/appointments/{id}")
    suspend fun update(@Path("id") id: String, @Body item: AppEntity): Response<ApiResponse<AppEntity>>
    @DELETE("api/appointments/{id}")
    suspend fun delete(@Path("id") id: String): Response<ApiResponse<Unit>>
}

// 2. Bid
interface BidApiService {
    @GET("api/bids/catalog")
    suspend fun getCatalog(): Response<ApiResponse<CatalogResponseDto>>
    @GET("api/bids")
    suspend fun getAll(): Response<ApiResponse<List<BidEntity>>>
    @POST("api/bids")
    suspend fun create(@Body item: BidEntity): Response<ApiResponse<BidEntity>>
    @PUT("api/bids/{id}")
    suspend fun update(@Path("id") id: String, @Body item: BidEntity): Response<ApiResponse<BidEntity>>
    @DELETE("api/bids/{id}")
    suspend fun delete(@Path("id") id: String): Response<ApiResponse<Unit>>
}

// 3. Cli
interface CliApiService {
    @GET("api/clients/catalog")
    suspend fun getCatalog(): Response<ApiResponse<CatalogResponseDto>>
    @GET("api/clients")
    suspend fun getAll(): Response<ApiResponse<List<CliEntity>>>
    @POST("api/clients")
    suspend fun create(@Body item: CliEntity): Response<ApiResponse<CliEntity>>
    @PUT("api/clients/{id}")
    suspend fun update(@Path("id") id: String, @Body item: CliEntity): Response<ApiResponse<CliEntity>>
    @DELETE("api/clients/{id}")
    suspend fun delete(@Path("id") id: String): Response<ApiResponse<Unit>>
}

// 4. Dash
interface DashApiService {
    @GET("api/dashboard/catalog")
    suspend fun getCatalog(): Response<ApiResponse<CatalogResponseDto>>
    @GET("api/dashboard")
    suspend fun getAll(): Response<ApiResponse<List<DashEntity>>>
    @POST("api/dashboard")
    suspend fun create(@Body item: DashEntity): Response<ApiResponse<DashEntity>>
    @PUT("api/dashboard/{id}")
    suspend fun update(@Path("id") id: String, @Body item: DashEntity): Response<ApiResponse<DashEntity>>
    @DELETE("api/dashboard/{id}")
    suspend fun delete(@Path("id") id: String): Response<ApiResponse<Unit>>
}

// 5. Ens
interface EnsApiService {
    @GET("api/lab-tests/catalog")
    suspend fun getCatalog(): Response<ApiResponse<CatalogResponseDto>>
    @GET("api/lab-tests")
    suspend fun getAll(): Response<ApiResponse<List<EnsEntity>>>
    @POST("api/lab-tests")
    suspend fun create(@Body item: EnsEntity): Response<ApiResponse<EnsEntity>>
    @PUT("api/lab-tests/{id}")
    suspend fun update(@Path("id") id: String, @Body item: EnsEntity): Response<ApiResponse<EnsEntity>>
    @DELETE("api/lab-tests/{id}")
    suspend fun delete(@Path("id") id: String): Response<ApiResponse<Unit>>
}

// 6. Eve
interface EveApiService {
    @GET("api/events/catalog")
    suspend fun getCatalog(): Response<ApiResponse<CatalogResponseDto>>
    @GET("api/events")
    suspend fun getAll(): Response<ApiResponse<List<EveEntity>>>
    @POST("api/events")
    suspend fun create(@Body item: EveEntity): Response<ApiResponse<EveEntity>>
    @PUT("api/events/{id}")
    suspend fun update(@Path("id") id: String, @Body item: EveEntity): Response<ApiResponse<EveEntity>>
    @DELETE("api/events/{id}")
    suspend fun delete(@Path("id") id: String): Response<ApiResponse<Unit>>
}

// 7. Exch
interface ExchApiService {
    @GET("api/exchanges/catalog")
    suspend fun getCatalog(): Response<ApiResponse<CatalogResponseDto>>
    @GET("api/exchanges")
    suspend fun getAll(): Response<ApiResponse<List<ExchEntity>>>
    @POST("api/exchanges")
    suspend fun create(@Body item: ExchEntity): Response<ApiResponse<ExchEntity>>
    @PUT("api/exchanges/{id}")
    suspend fun update(@Path("id") id: String, @Body item: ExchEntity): Response<ApiResponse<ExchEntity>>
    @DELETE("api/exchanges/{id}")
    suspend fun delete(@Path("id") id: String): Response<ApiResponse<Unit>>
}

// 8. Fli
interface FliApiService {
    @GET("api/flights/catalog")
    suspend fun getCatalog(): Response<ApiResponse<CatalogResponseDto>>
    @GET("api/flights")
    suspend fun getAll(): Response<ApiResponse<List<FliEntity>>>
    @POST("api/flights")
    suspend fun create(@Body item: FliEntity): Response<ApiResponse<FliEntity>>
    @PUT("api/flights/{id}")
    suspend fun update(@Path("id") id: String, @Body item: FliEntity): Response<ApiResponse<FliEntity>>
    @DELETE("api/flights/{id}")
    suspend fun delete(@Path("id") id: String): Response<ApiResponse<Unit>>
}

// 9. Inv
interface InvApiService {
    @GET("api/inventory/catalog")
    suspend fun getCatalog(): Response<ApiResponse<CatalogResponseDto>>
    @GET("api/inventory")
    suspend fun getAll(): Response<ApiResponse<List<InvEntity>>>
    @POST("api/inventory")
    suspend fun create(@Body item: InvEntity): Response<ApiResponse<InvEntity>>
    @PUT("api/inventory/{id}")
    suspend fun update(@Path("id") id: String, @Body item: InvEntity): Response<ApiResponse<InvEntity>>
    @DELETE("api/inventory/{id}")
    suspend fun delete(@Path("id") id: String): Response<ApiResponse<Unit>>
}

// 10. Lib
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

// 11. Lic
interface LicApiService {
    @GET("api/licenses/catalog")
    suspend fun getCatalog(): Response<ApiResponse<CatalogResponseDto>>
    @GET("api/licenses")
    suspend fun getAll(): Response<ApiResponse<List<LicEntity>>>
    @POST("api/licenses")
    suspend fun create(@Body item: LicEntity): Response<ApiResponse<LicEntity>>
    @PUT("api/licenses/{id}")
    suspend fun update(@Path("id") id: String, @Body item: LicEntity): Response<ApiResponse<LicEntity>>
    @DELETE("api/licenses/{id}")
    suspend fun delete(@Path("id") id: String): Response<ApiResponse<Unit>>
}

// 12. Mark
interface MarkApiService {
    @GET("api/marketing/catalog")
    suspend fun getCatalog(): Response<ApiResponse<CatalogResponseDto>>
    @GET("api/marketing")
    suspend fun getAll(): Response<ApiResponse<List<MarkEntity>>>
    @POST("api/marketing")
    suspend fun create(@Body item: MarkEntity): Response<ApiResponse<MarkEntity>>
    @PUT("api/marketing/{id}")
    suspend fun update(@Path("id") id: String, @Body item: MarkEntity): Response<ApiResponse<MarkEntity>>
    @DELETE("api/marketing/{id}")
    suspend fun delete(@Path("id") id: String): Response<ApiResponse<Unit>>
}

// 13. Med
interface MedApiService {
    @GET("api/medications/catalog")
    suspend fun getCatalog(): Response<ApiResponse<CatalogResponseDto>>
    @GET("api/medications")
    suspend fun getAll(): Response<ApiResponse<List<MedEntity>>>
    @POST("api/medications")
    suspend fun create(@Body item: MedEntity): Response<ApiResponse<MedEntity>>
    @PUT("api/medications/{id}")
    suspend fun update(@Path("id") id: String, @Body item: MedEntity): Response<ApiResponse<MedEntity>>
    @DELETE("api/medications/{id}")
    suspend fun delete(@Path("id") id: String): Response<ApiResponse<Unit>>
}

// 14. Notif
interface NotifApiService {
    @GET("api/notifications/catalog")
    suspend fun getCatalog(): Response<ApiResponse<CatalogResponseDto>>
    @GET("api/notifications")
    suspend fun getAll(): Response<ApiResponse<List<NotifEntity>>>
    @POST("api/notifications")
    suspend fun create(@Body item: NotifEntity): Response<ApiResponse<NotifEntity>>
    @PUT("api/notifications/{id}")
    suspend fun update(@Path("id") id: String, @Body item: NotifEntity): Response<ApiResponse<NotifEntity>>
    @DELETE("api/notifications/{id}")
    suspend fun delete(@Path("id") id: String): Response<ApiResponse<Unit>>
}

// 15. Pay
interface PayApiService {
    @GET("api/payroll/catalog")
    suspend fun getCatalog(): Response<ApiResponse<CatalogResponseDto>>
    @GET("api/payroll")
    suspend fun getAll(): Response<ApiResponse<List<PayEntity>>>
    @POST("api/payroll")
    suspend fun create(@Body item: PayEntity): Response<ApiResponse<PayEntity>>
    @PUT("api/payroll/{id}")
    suspend fun update(@Path("id") id: String, @Body item: PayEntity): Response<ApiResponse<PayEntity>>
    @DELETE("api/payroll/{id}")
    suspend fun delete(@Path("id") id: String): Response<ApiResponse<Unit>>
}

// 16. Payen
interface PayenApiService {
    @GET("api/policy-payments/catalog")
    suspend fun getCatalog(): Response<ApiResponse<CatalogResponseDto>>
    @GET("api/policy-payments")
    suspend fun getAll(): Response<ApiResponse<List<PayenEntity>>>
    @POST("api/policy-payments")
    suspend fun create(@Body item: PayenEntity): Response<ApiResponse<PayenEntity>>
    @PUT("api/policy-payments/{id}")
    suspend fun update(@Path("id") id: String, @Body item: PayenEntity): Response<ApiResponse<PayenEntity>>
    @DELETE("api/policy-payments/{id}")
    suspend fun delete(@Path("id") id: String): Response<ApiResponse<Unit>>
}

// 17. Pha
interface PhaApiService {
    @GET("api/pharmacy-sales/catalog")
    suspend fun getCatalog(): Response<ApiResponse<CatalogResponseDto>>
    @GET("api/pharmacy-sales")
    suspend fun getAll(): Response<ApiResponse<List<PhaEntity>>>
    @POST("api/pharmacy-sales")
    suspend fun create(@Body item: PhaEntity): Response<ApiResponse<PhaEntity>>
    @PUT("api/pharmacy-sales/{id}")
    suspend fun update(@Path("id") id: String, @Body item: PhaEntity): Response<ApiResponse<PhaEntity>>
    @DELETE("api/pharmacy-sales/{id}")
    suspend fun delete(@Path("id") id: String): Response<ApiResponse<Unit>>
}

// 18. Prod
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

// 19. Recru
interface RecruApiService {
    @GET("api/recruitment/catalog")
    suspend fun getCatalog(): Response<ApiResponse<CatalogResponseDto>>
    @GET("api/recruitment")
    suspend fun getAll(): Response<ApiResponse<List<RecruEntity>>>
    @POST("api/recruitment")
    suspend fun create(@Body item: RecruEntity): Response<ApiResponse<RecruEntity>>
    @PUT("api/recruitment/{id}")
    suspend fun update(@Path("id") id: String, @Body item: RecruEntity): Response<ApiResponse<RecruEntity>>
    @DELETE("api/recruitment/{id}")
    suspend fun delete(@Path("id") id: String): Response<ApiResponse<Unit>>
}

// 20. Recy
interface RecyApiService {
    @GET("api/recycling/catalog")
    suspend fun getCatalog(): Response<ApiResponse<CatalogResponseDto>>
    @GET("api/recycling")
    suspend fun getAll(): Response<ApiResponse<List<RecyEntity>>>
    @POST("api/recycling")
    suspend fun create(@Body item: RecyEntity): Response<ApiResponse<RecyEntity>>
    @PUT("api/recycling/{id}")
    suspend fun update(@Path("id") id: String, @Body item: RecyEntity): Response<ApiResponse<RecyEntity>>
    @DELETE("api/recycling/{id}")
    suspend fun delete(@Path("id") id: String): Response<ApiResponse<Unit>>
}

// 21. Rent
interface RentApiService {
    @GET("api/rentals/catalog")
    suspend fun getCatalog(): Response<ApiResponse<CatalogResponseDto>>
    @GET("api/rentals")
    suspend fun getAll(): Response<ApiResponse<List<RentEntity>>>
    @POST("api/rentals")
    suspend fun create(@Body item: RentEntity): Response<ApiResponse<RentEntity>>
    @PUT("api/rentals/{id}")
    suspend fun update(@Path("id") id: String, @Body item: RentEntity): Response<ApiResponse<RentEntity>>
    @DELETE("api/rentals/{id}")
    suspend fun delete(@Path("id") id: String): Response<ApiResponse<Unit>>
}

// 22. Ship
interface ShipApiService {
    @GET("api/shipping/catalog")
    suspend fun getCatalog(): Response<ApiResponse<CatalogResponseDto>>
    @GET("api/shipping")
    suspend fun getAll(): Response<ApiResponse<List<ShipEntity>>>
    @POST("api/shipping")
    suspend fun create(@Body item: ShipEntity): Response<ApiResponse<ShipEntity>>
    @PUT("api/shipping/{id}")
    suspend fun update(@Path("id") id: String, @Body item: ShipEntity): Response<ApiResponse<ShipEntity>>
    @DELETE("api/shipping/{id}")
    suspend fun delete(@Path("id") id: String): Response<ApiResponse<Unit>>
}

// 23. Sin
interface SinApiService {
    @GET("api/sinpe/catalog")
    suspend fun getCatalog(): Response<ApiResponse<CatalogResponseDto>>
    @GET("api/sinpe")
    suspend fun getAll(): Response<ApiResponse<List<SinEntity>>>
    @POST("api/sinpe")
    suspend fun create(@Body item: SinEntity): Response<ApiResponse<SinEntity>>
    @PUT("api/sinpe/{id}")
    suspend fun update(@Path("id") id: String, @Body item: SinEntity): Response<ApiResponse<SinEntity>>
    @DELETE("api/sinpe/{id}")
    suspend fun delete(@Path("id") id: String): Response<ApiResponse<Unit>>
}

// 24. Train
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

// 25. Vac
interface VacApiService {
    @GET("api/vaccines/catalog")
    suspend fun getCatalog(): Response<ApiResponse<CatalogResponseDto>>
    @GET("api/vaccines")
    suspend fun getAll(): Response<ApiResponse<List<VacEntity>>>
    @POST("api/vaccines")
    suspend fun create(@Body item: VacEntity): Response<ApiResponse<VacEntity>>
    @PUT("api/vaccines/{id}")
    suspend fun update(@Path("id") id: String, @Body item: VacEntity): Response<ApiResponse<VacEntity>>
    @DELETE("api/vaccines/{id}")
    suspend fun delete(@Path("id") id: String): Response<ApiResponse<Unit>>
}

// 26. Veh
interface VehApiService {
    @GET("api/vehicles/catalog")
    suspend fun getCatalog(): Response<ApiResponse<CatalogResponseDto>>
    @GET("api/vehicles")
    suspend fun getAll(): Response<ApiResponse<List<VehEntity>>>
    @POST("api/vehicles")
    suspend fun create(@Body item: VehEntity): Response<ApiResponse<VehEntity>>
    @PUT("api/vehicles/{id}")
    suspend fun update(@Path("id") id: String, @Body item: VehEntity): Response<ApiResponse<VehEntity>>
    @DELETE("api/vehicles/{id}")
    suspend fun delete(@Path("id") id: String): Response<ApiResponse<Unit>>
}

// 27. Wat
interface WatApiService {
    @GET("api/water-readings/catalog")
    suspend fun getCatalog(): Response<ApiResponse<CatalogResponseDto>>
    @GET("api/water-readings")
    suspend fun getAll(): Response<ApiResponse<List<WatEntity>>>
    @POST("api/water-readings")
    suspend fun create(@Body item: WatEntity): Response<ApiResponse<WatEntity>>
    @PUT("api/water-readings/{id}")
    suspend fun update(@Path("id") id: String, @Body item: WatEntity): Response<ApiResponse<WatEntity>>
    @DELETE("api/water-readings/{id}")
    suspend fun delete(@Path("id") id: String): Response<ApiResponse<Unit>>
}
