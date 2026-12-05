package cr.ac.utn.examenI.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import cr.ac.utn.examenI.data.local.AppDatabase
import cr.ac.utn.examenI.data.local.toEntity
import cr.ac.utn.examenI.data.remote.ApiClient
import cr.ac.utn.examenI.data.remote.AppApiService
import cr.ac.utn.examenI.data.remote.BidApiService
import cr.ac.utn.examenI.data.remote.CliApiService
import cr.ac.utn.examenI.data.remote.DashApiService
import cr.ac.utn.examenI.data.remote.EnsApiService
import cr.ac.utn.examenI.data.remote.EveApiService
import cr.ac.utn.examenI.data.remote.ExchApiService
import cr.ac.utn.examenI.data.remote.FliApiService
import cr.ac.utn.examenI.data.remote.InvApiService
import cr.ac.utn.examenI.data.repository.AppRepository
import cr.ac.utn.examenI.data.repository.BidRepository
import cr.ac.utn.examenI.data.repository.CliRepository
import cr.ac.utn.examenI.data.repository.DashRepository
import cr.ac.utn.examenI.data.repository.EnsRepository
import cr.ac.utn.examenI.data.repository.EveRepository
import cr.ac.utn.examenI.data.repository.ExchRepository
import cr.ac.utn.examenI.data.repository.FliRepository
import cr.ac.utn.examenI.data.repository.InvRepository
import cr.ac.utn.examenI.domain.model.AppModel
import cr.ac.utn.examenI.domain.model.BidModel
import cr.ac.utn.examenI.domain.model.CliModel
import cr.ac.utn.examenI.domain.model.DashModel
import cr.ac.utn.examenI.domain.model.EnsModel
import cr.ac.utn.examenI.domain.model.EveModel
import cr.ac.utn.examenI.domain.model.ExchModel
import cr.ac.utn.examenI.domain.model.FliModel
import cr.ac.utn.examenI.domain.model.InvModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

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
