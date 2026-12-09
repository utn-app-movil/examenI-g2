package cr.ac.utn.examenI.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import cr.ac.utn.examenI.data.local.*
import cr.ac.utn.examenI.data.remote.*
import cr.ac.utn.examenI.data.repository.*
import cr.ac.utn.examenI.domain.model.*
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class TerritoryViewModel(application: Application) : AndroidViewModel(application) {
    private val db = AppDatabase.getInstance(application)
    private val repository = TerritoryRepository(db.territoryDao(), ApiClient.createService(TerritoryApiService::class.java))

    fun getProvinces() = repository.getProvincesFlow()
    fun getCantons(provinceId: String) = repository.getCantonsFlow(provinceId)
    fun getDistricts(cantonId: String) = repository.getDistrictsFlow(cantonId)

    suspend fun syncTerritory() = repository.syncTerritory()
}

// 1. App
class AppViewModel(application: Application) : AndroidViewModel(application) {
    private val db = AppDatabase.getInstance(application)
    val repository = AppRepository(db.appDao(), db.masterCatalogDao(), ApiClient.createService(AppApiService::class.java))
    val itemsFlow: Flow<List<AppModel>> = repository.getAllFlow().map { list -> list.map { it.toDomain() } }
    suspend fun getById(id: String): AppModel? = repository.getById(id)?.toDomain()
    suspend fun fetchCatalog(): List<String> = repository.fetchCatalog()
    suspend fun syncList() = repository.syncList()
    suspend fun save(item: AppModel, isNew: Boolean): Boolean = repository.save(item.toEntity(), isNew)
    suspend fun delete(id: String): Boolean = repository.delete(id)
}

// 2. Bid
class BidViewModel(application: Application) : AndroidViewModel(application) {
    private val db = AppDatabase.getInstance(application)
    val repository = BidRepository(db.bidDao(), db.masterCatalogDao(), ApiClient.createService(BidApiService::class.java))
    val itemsFlow: Flow<List<BidModel>> = repository.getAllFlow().map { list -> list.map { it.toDomain() } }
    suspend fun getById(id: String): BidModel? = repository.getById(id)?.toDomain()
    suspend fun fetchCatalog(): List<String> = repository.fetchCatalog()
    suspend fun syncList() = repository.syncList()
    suspend fun save(item: BidModel, isNew: Boolean): Boolean = repository.save(item.toEntity(), isNew)
    suspend fun delete(id: String): Boolean = repository.delete(id)
}

// 3. Cli
class CliViewModel(application: Application) : AndroidViewModel(application) {
    private val db = AppDatabase.getInstance(application)
    val repository = CliRepository(db.cliDao(), db.masterCatalogDao(), ApiClient.createService(CliApiService::class.java))
    val itemsFlow: Flow<List<CliModel>> = repository.getAllFlow().map { list -> list.map { it.toDomain() } }
    suspend fun getById(id: String): CliModel? = repository.getById(id)?.toDomain()
    suspend fun fetchCatalog(): List<String> = repository.fetchCatalog()
    suspend fun syncList() = repository.syncList()
    suspend fun save(item: CliModel, isNew: Boolean): Boolean = repository.save(item.toEntity(), isNew)
    suspend fun delete(id: String): Boolean = repository.delete(id)
}

// 4. Dash
class DashViewModel(application: Application) : AndroidViewModel(application) {
    private val db = AppDatabase.getInstance(application)
    val repository = DashRepository(db.dashDao(), db.masterCatalogDao(), ApiClient.createService(DashApiService::class.java))
    val itemsFlow: Flow<List<DashModel>> = repository.getAllFlow().map { list -> list.map { it.toDomain() } }
    suspend fun getById(id: String): DashModel? = repository.getById(id)?.toDomain()
    suspend fun fetchCatalog(): List<String> = repository.fetchCatalog()
    suspend fun syncList() = repository.syncList()
    suspend fun save(item: DashModel, isNew: Boolean): Boolean = repository.save(item.toEntity(), isNew)
    suspend fun delete(id: String): Boolean = repository.delete(id)
}

// 5. Ens
class EnsViewModel(application: Application) : AndroidViewModel(application) {
    private val db = AppDatabase.getInstance(application)
    val repository = EnsRepository(db.ensDao(), db.masterCatalogDao(), ApiClient.createService(EnsApiService::class.java))
    val itemsFlow: Flow<List<EnsModel>> = repository.getAllFlow().map { list -> list.map { it.toDomain() } }
    suspend fun getById(id: String): EnsModel? = repository.getById(id)?.toDomain()
    suspend fun fetchCatalog(): List<String> = repository.fetchCatalog()
    suspend fun syncList() = repository.syncList()
    suspend fun save(item: EnsModel, isNew: Boolean): Boolean = repository.save(item.toEntity(), isNew)
    suspend fun delete(id: String): Boolean = repository.delete(id)
}

// 6. Eve
class EveViewModel(application: Application) : AndroidViewModel(application) {
    private val db = AppDatabase.getInstance(application)
    val repository = EveRepository(db.eveDao(), db.masterCatalogDao(), ApiClient.createService(EveApiService::class.java))
    val itemsFlow: Flow<List<EveModel>> = repository.getAllFlow().map { list -> list.map { it.toDomain() } }
    suspend fun getById(id: String): EveModel? = repository.getById(id)?.toDomain()
    suspend fun fetchCatalog(): List<String> = repository.fetchCatalog()
    suspend fun syncList() = repository.syncList()
    suspend fun save(item: EveModel, isNew: Boolean): Boolean = repository.save(item.toEntity(), isNew)
    suspend fun delete(id: String): Boolean = repository.delete(id)
}

// 7. Exch
class ExchViewModel(application: Application) : AndroidViewModel(application) {
    private val db = AppDatabase.getInstance(application)
    val repository = ExchRepository(db.exchDao(), db.masterCatalogDao(), ApiClient.createService(ExchApiService::class.java))
    val itemsFlow: Flow<List<ExchModel>> = repository.getAllFlow().map { list -> list.map { it.toDomain() } }
    suspend fun getById(id: String): ExchModel? = repository.getById(id)?.toDomain()
    suspend fun fetchCatalog(): List<String> = repository.fetchCatalog()
    suspend fun syncList() = repository.syncList()
    suspend fun save(item: ExchModel, isNew: Boolean): Boolean = repository.save(item.toEntity(), isNew)
    suspend fun delete(id: String): Boolean = repository.delete(id)
}

// 8. Fli
class FliViewModel(application: Application) : AndroidViewModel(application) {
    private val db = AppDatabase.getInstance(application)
    val repository = FliRepository(db.fliDao(), db.masterCatalogDao(), ApiClient.createService(FliApiService::class.java))
    val itemsFlow: Flow<List<FliModel>> = repository.getAllFlow().map { list -> list.map { it.toDomain() } }
    suspend fun getById(id: String): FliModel? = repository.getById(id)?.toDomain()
    suspend fun fetchCatalog(): List<String> = repository.fetchCatalog()
    suspend fun syncList() = repository.syncList()
    suspend fun save(item: FliModel, isNew: Boolean): Boolean = repository.save(item.toEntity(), isNew)
    suspend fun delete(id: String): Boolean = repository.delete(id)
}

// 9. Inv
class InvViewModel(application: Application) : AndroidViewModel(application) {
    private val db = AppDatabase.getInstance(application)
    val repository = InvRepository(db.invDao(), db.masterCatalogDao(), ApiClient.createService(InvApiService::class.java))
    val itemsFlow: Flow<List<InvModel>> = repository.getAllFlow().map { list -> list.map { it.toDomain() } }
    suspend fun getById(id: String): InvModel? = repository.getById(id)?.toDomain()
    suspend fun fetchCatalog(): List<String> = repository.fetchCatalog()
    suspend fun syncList() = repository.syncList()
    suspend fun save(item: InvModel, isNew: Boolean): Boolean = repository.save(item.toEntity(), isNew)
    suspend fun delete(id: String): Boolean = repository.delete(id)
}

// 10. Lib
class LibViewModel(application: Application) : AndroidViewModel(application) {
    private val db = AppDatabase.getInstance(application)
    val repository = LibRepository(db.libDao(), db.masterCatalogDao(), ApiClient.createService(LibApiService::class.java))
    val itemsFlow: Flow<List<LibModel>> = repository.getAllFlow().map { list -> list.map { it.toDomain() } }
    suspend fun getById(id: String): LibModel? = repository.getById(id)?.toDomain()
    suspend fun fetchCatalog(): List<String> = repository.fetchCatalog()
    suspend fun syncList() = repository.syncList()
    suspend fun save(item: LibModel, isNew: Boolean): Boolean = repository.save(item.toEntity(), isNew)
    suspend fun delete(id: String): Boolean = repository.delete(id)
}

// 11. Lic
class LicViewModel(application: Application) : AndroidViewModel(application) {
    private val db = AppDatabase.getInstance(application)
    val repository = LicRepository(db.licDao(), db.masterCatalogDao(), ApiClient.createService(LicApiService::class.java))
    val itemsFlow: Flow<List<LicModel>> = repository.getAllFlow().map { list -> list.map { it.toDomain() } }
    suspend fun getById(id: String): LicModel? = repository.getById(id)?.toDomain()
    suspend fun fetchCatalog(): List<String> = repository.fetchCatalog()
    suspend fun syncList() = repository.syncList()
    suspend fun save(item: LicModel, isNew: Boolean): Boolean = repository.save(item.toEntity(), isNew)
    suspend fun delete(id: String): Boolean = repository.delete(id)
}

// 12. Mark
class MarkViewModel(application: Application) : AndroidViewModel(application) {
    private val db = AppDatabase.getInstance(application)
    val repository = MarkRepository(db.markDao(), db.masterCatalogDao(), ApiClient.createService(MarkApiService::class.java))
    val itemsFlow: Flow<List<MarkModel>> = repository.getAllFlow().map { list -> list.map { it.toDomain() } }
    suspend fun getById(id: String): MarkModel? = repository.getById(id)?.toDomain()
    suspend fun fetchCatalog(): List<String> = repository.fetchCatalog()
    suspend fun syncList() = repository.syncList()
    suspend fun save(item: MarkModel, isNew: Boolean): Boolean = repository.save(item.toEntity(), isNew)
    suspend fun delete(id: String): Boolean = repository.delete(id)
}

// 13. Med
class MedViewModel(application: Application) : AndroidViewModel(application) {
    private val db = AppDatabase.getInstance(application)
    val repository = MedRepository(db.medDao(), db.masterCatalogDao(), ApiClient.createService(MedApiService::class.java))
    val itemsFlow: Flow<List<MedModel>> = repository.getAllFlow().map { list -> list.map { it.toDomain() } }
    suspend fun getById(id: String): MedModel? = repository.getById(id)?.toDomain()
    suspend fun fetchCatalog(): List<String> = repository.fetchCatalog()
    suspend fun syncList() = repository.syncList()
    suspend fun save(item: MedModel, isNew: Boolean): Boolean = repository.save(item.toEntity(), isNew)
    suspend fun delete(id: String): Boolean = repository.delete(id)
}

// 14. Notif
class NotifViewModel(application: Application) : AndroidViewModel(application) {
    private val db = AppDatabase.getInstance(application)
    val repository = NotifRepository(db.notifDao(), db.masterCatalogDao(), ApiClient.createService(NotifApiService::class.java))
    val itemsFlow: Flow<List<NotifModel>> = repository.getAllFlow().map { list -> list.map { it.toDomain() } }
    suspend fun getById(id: String): NotifModel? = repository.getById(id)?.toDomain()
    suspend fun fetchCatalog(): List<String> = repository.fetchCatalog()
    suspend fun syncList() = repository.syncList()
    suspend fun save(item: NotifModel, isNew: Boolean): Boolean = repository.save(item.toEntity(), isNew)
    suspend fun delete(id: String): Boolean = repository.delete(id)
}

// 15. Pay
class PayViewModel(application: Application) : AndroidViewModel(application) {
    private val db = AppDatabase.getInstance(application)
    val repository = PayRepository(db.payDao(), db.masterCatalogDao(), ApiClient.createService(PayApiService::class.java))
    val itemsFlow: Flow<List<PayModel>> = repository.getAllFlow().map { list -> list.map { it.toDomain() } }
    suspend fun getById(id: String): PayModel? = repository.getById(id)?.toDomain()
    suspend fun fetchCatalog(): List<String> = repository.fetchCatalog()
    suspend fun syncList() = repository.syncList()
    suspend fun save(item: PayModel, isNew: Boolean): Boolean = repository.save(item.toEntity(), isNew)
    suspend fun delete(id: String): Boolean = repository.delete(id)
}

// 16. Payen
class PayenViewModel(application: Application) : AndroidViewModel(application) {
    private val db = AppDatabase.getInstance(application)
    val repository = PayenRepository(db.payenDao(), db.masterCatalogDao(), ApiClient.createService(PayenApiService::class.java))
    val itemsFlow: Flow<List<PayenModel>> = repository.getAllFlow().map { list -> list.map { it.toDomain() } }
    suspend fun getById(id: String): PayenModel? = repository.getById(id)?.toDomain()
    suspend fun fetchCatalog(): List<String> = repository.fetchCatalog()
    suspend fun syncList() = repository.syncList()
    suspend fun save(item: PayenModel, isNew: Boolean): Boolean = repository.save(item.toEntity(), isNew)
    suspend fun delete(id: String): Boolean = repository.delete(id)
}

// 17. Pha
class PhaViewModel(application: Application) : AndroidViewModel(application) {
    private val db = AppDatabase.getInstance(application)
    val repository = PhaRepository(db.phaDao(), db.masterCatalogDao(), ApiClient.createService(PhaApiService::class.java))
    val itemsFlow: Flow<List<PhaModel>> = repository.getAllFlow().map { list -> list.map { it.toDomain() } }
    suspend fun getById(id: String): PhaModel? = repository.getById(id)?.toDomain()
    suspend fun fetchCatalog(): List<String> = repository.fetchCatalog()
    suspend fun syncList() = repository.syncList()
    suspend fun save(item: PhaModel, isNew: Boolean): Boolean = repository.save(item.toEntity(), isNew)
    suspend fun delete(id: String): Boolean = repository.delete(id)
}

// 18. Prod
class ProdViewModel(application: Application) : AndroidViewModel(application) {
    private val db = AppDatabase.getInstance(application)
    val repository = ProdRepository(db.prodDao(), db.masterCatalogDao(), ApiClient.createService(ProdApiService::class.java))
    val itemsFlow: Flow<List<ProdModel>> = repository.getAllFlow().map { list -> list.map { it.toDomain() } }
    suspend fun getById(id: String): ProdModel? = repository.getById(id)?.toDomain()
    suspend fun fetchCatalog(): List<String> = repository.fetchCatalog()
    suspend fun syncList() = repository.syncList()
    suspend fun save(item: ProdModel, isNew: Boolean): Boolean = repository.save(item.toEntity(), isNew)
    suspend fun delete(id: String): Boolean = repository.delete(id)
}

// 19. Recru
class RecruViewModel(application: Application) : AndroidViewModel(application) {
    private val db = AppDatabase.getInstance(application)
    val repository = RecruRepository(db.recruDao(), db.masterCatalogDao(), ApiClient.createService(RecruApiService::class.java))
    val itemsFlow: Flow<List<RecruModel>> = repository.getAllFlow().map { list -> list.map { it.toDomain() } }
    suspend fun getById(id: String): RecruModel? = repository.getById(id)?.toDomain()
    suspend fun fetchCatalog(): List<String> = repository.fetchCatalog()
    suspend fun syncList() = repository.syncList()
    suspend fun save(item: RecruModel, isNew: Boolean): Boolean = repository.save(item.toEntity(), isNew)
    suspend fun delete(id: String): Boolean = repository.delete(id)
}

// 20. Recy
class RecyViewModel(application: Application) : AndroidViewModel(application) {
    private val db = AppDatabase.getInstance(application)
    val repository = RecyRepository(db.recyDao(), db.masterCatalogDao(), ApiClient.createService(RecyApiService::class.java))
    val itemsFlow: Flow<List<RecyModel>> = repository.getAllFlow().map { list -> list.map { it.toDomain() } }
    suspend fun getById(id: String): RecyModel? = repository.getById(id)?.toDomain()
    suspend fun fetchCatalog(): List<String> = repository.fetchCatalog()
    suspend fun syncList() = repository.syncList()
    suspend fun save(item: RecyModel, isNew: Boolean): Boolean = repository.save(item.toEntity(), isNew)
    suspend fun delete(id: String): Boolean = repository.delete(id)
}

// 21. Rent
class RentViewModel(application: Application) : AndroidViewModel(application) {
    private val db = AppDatabase.getInstance(application)
    val repository = RentRepository(db.rentDao(), db.masterCatalogDao(), ApiClient.createService(RentApiService::class.java))
    val itemsFlow: Flow<List<RentModel>> = repository.getAllFlow().map { list -> list.map { it.toDomain() } }
    suspend fun getById(id: String): RentModel? = repository.getById(id)?.toDomain()
    suspend fun fetchCatalog(): List<String> = repository.fetchCatalog()
    suspend fun syncList() = repository.syncList()
    suspend fun save(item: RentModel, isNew: Boolean): Boolean = repository.save(item.toEntity(), isNew)
    suspend fun delete(id: String): Boolean = repository.delete(id)
}

// 22. Ship
class ShipViewModel(application: Application) : AndroidViewModel(application) {
    private val db = AppDatabase.getInstance(application)
    val repository = ShipRepository(db.shipDao(), db.masterCatalogDao(), ApiClient.createService(ShipApiService::class.java))
    val itemsFlow: Flow<List<ShipModel>> = repository.getAllFlow().map { list -> list.map { it.toDomain() } }
    suspend fun getById(id: String): ShipModel? = repository.getById(id)?.toDomain()
    suspend fun fetchCatalog(): List<String> = repository.fetchCatalog()
    suspend fun syncList() = repository.syncList()
    suspend fun save(item: ShipModel, isNew: Boolean): Boolean = repository.save(item.toEntity(), isNew)
    suspend fun delete(id: String): Boolean = repository.delete(id)
}

// 23. Sin
class SinViewModel(application: Application) : AndroidViewModel(application) {
    private val db = AppDatabase.getInstance(application)
    val repository = SinRepository(db.sinDao(), db.masterCatalogDao(), ApiClient.createService(SinApiService::class.java))
    val itemsFlow: Flow<List<SinModel>> = repository.getAllFlow().map { list -> list.map { it.toDomain() } }
    suspend fun getById(id: String): SinModel? = repository.getById(id)?.toDomain()
    suspend fun fetchCatalog(): List<String> = repository.fetchCatalog()
    suspend fun syncList() = repository.syncList()
    suspend fun save(item: SinModel, isNew: Boolean): Boolean = repository.save(item.toEntity(), isNew)
    suspend fun delete(id: String): Boolean = repository.delete(id)
}

// 24. Train
class TrainViewModel(application: Application) : AndroidViewModel(application) {
    private val db = AppDatabase.getInstance(application)
    val repository = TrainRepository(db.trainDao(), db.masterCatalogDao(), ApiClient.createService(TrainApiService::class.java))
    val itemsFlow: Flow<List<TrainModel>> = repository.getAllFlow().map { list -> list.map { it.toDomain() } }
    suspend fun getById(id: String): TrainModel? = repository.getById(id)?.toDomain()
    suspend fun fetchCatalog(): List<String> = repository.fetchCatalog()
    suspend fun syncList() = repository.syncList()
    suspend fun save(item: TrainModel, isNew: Boolean): Boolean = repository.save(item.toEntity(), isNew)
    suspend fun delete(id: String): Boolean = repository.delete(id)
}

// 25. Vac
class VacViewModel(application: Application) : AndroidViewModel(application) {
    private val db = AppDatabase.getInstance(application)
    val repository = VacRepository(db.vacDao(), db.masterCatalogDao(), ApiClient.createService(VacApiService::class.java))
    val itemsFlow: Flow<List<VacModel>> = repository.getAllFlow().map { list -> list.map { it.toDomain() } }
    suspend fun getById(id: String): VacModel? = repository.getById(id)?.toDomain()
    suspend fun fetchCatalog(): List<String> = repository.fetchCatalog()
    suspend fun syncList() = repository.syncList()
    suspend fun save(item: VacModel, isNew: Boolean): Boolean = repository.save(item.toEntity(), isNew)
    suspend fun delete(id: String): Boolean = repository.delete(id)
}

// 26. Veh
class VehViewModel(application: Application) : AndroidViewModel(application) {
    private val db = AppDatabase.getInstance(application)
    val repository = VehRepository(db.vehDao(), db.masterCatalogDao(), ApiClient.createService(VehApiService::class.java))
    val itemsFlow: Flow<List<VehModel>> = repository.getAllFlow().map { list -> list.map { it.toDomain() } }
    suspend fun getById(id: String): VehModel? = repository.getById(id)?.toDomain()
    suspend fun fetchCatalog(): List<String> = repository.fetchCatalog()
    suspend fun syncList() = repository.syncList()
    suspend fun save(item: VehModel, isNew: Boolean): Boolean = repository.save(item.toEntity(), isNew)
    suspend fun delete(id: String): Boolean = repository.delete(id)
}

// 27. Wat
class WatViewModel(application: Application) : AndroidViewModel(application) {
    private val db = AppDatabase.getInstance(application)
    val repository = WatRepository(db.watDao(), db.masterCatalogDao(), ApiClient.createService(WatApiService::class.java))
    val itemsFlow: Flow<List<WatModel>> = repository.getAllFlow().map { list -> list.map { it.toDomain() } }
    suspend fun getById(id: String): WatModel? = repository.getById(id)?.toDomain()
    suspend fun fetchCatalog(): List<String> = repository.fetchCatalog()
    suspend fun syncList() = repository.syncList()
    suspend fun save(item: WatModel, isNew: Boolean): Boolean = repository.save(item.toEntity(), isNew)
    suspend fun delete(id: String): Boolean = repository.delete(id)
}
