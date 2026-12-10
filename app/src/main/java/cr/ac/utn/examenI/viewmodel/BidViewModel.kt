package cr.ac.utn.examenI.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import cr.ac.utn.examenI.data.local.*
import cr.ac.utn.examenI.data.remote.ApiClient
import cr.ac.utn.examenI.data.remote.BidApiService
import cr.ac.utn.examenI.data.repository.BidRepository
import cr.ac.utn.examenI.domain.model.BidModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class BidViewModel(application: Application) : AndroidViewModel(application), IBaseViewModel<BidModel> {
    private val db = AppDatabase.getInstance(application)
    val repository = BidRepository(db.bidDao(), db.masterCatalogDao(), ApiClient.createService(BidApiService::class.java))

    override val itemsFlow: Flow<List<BidModel>> = repository.getAllFlow().map { list -> list.map { it.toDomain() } }
    override suspend fun getById(id: String): BidModel? = repository.getById(id)?.toDomain()
    override suspend fun fetchCatalog(): List<String> = repository.fetchCatalog()
    override suspend fun syncList() = repository.syncList()
    override suspend fun save(item: BidModel, isNew: Boolean): Boolean = repository.save(item.toEntity(), isNew)
    override suspend fun delete(id: String): Boolean = repository.delete(id)
}
