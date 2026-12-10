package cr.ac.utn.examenI.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import cr.ac.utn.examenI.data.local.*
import cr.ac.utn.examenI.data.remote.ApiClient
import cr.ac.utn.examenI.data.remote.WatApiService
import cr.ac.utn.examenI.data.repository.WatRepository
import cr.ac.utn.examenI.domain.model.WatModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class WatViewModel(application: Application) : AndroidViewModel(application), IBaseViewModel<WatModel> {
    private val db = AppDatabase.getInstance(application)
    val repository = WatRepository(db.watDao(), db.masterCatalogDao(), ApiClient.createService(WatApiService::class.java))

    override val itemsFlow: Flow<List<WatModel>> = repository.getAllFlow().map { list -> list.map { it.toDomain() } }
    override suspend fun getById(id: String): WatModel? = repository.getById(id)?.toDomain()
    override suspend fun fetchCatalog(): List<String> = repository.fetchCatalog()
    override suspend fun syncList() = repository.syncList()
    override suspend fun save(item: WatModel, isNew: Boolean): Boolean = repository.save(item.toEntity(), isNew)
    override suspend fun delete(id: String): Boolean = repository.delete(id)
}
