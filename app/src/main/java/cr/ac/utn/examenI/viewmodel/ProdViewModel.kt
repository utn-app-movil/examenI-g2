package cr.ac.utn.examenI.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import cr.ac.utn.examenI.data.local.*
import cr.ac.utn.examenI.data.remote.ApiClient
import cr.ac.utn.examenI.data.remote.ProdApiService
import cr.ac.utn.examenI.data.repository.ProdRepository
import cr.ac.utn.examenI.domain.model.ProdModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class ProdViewModel(application: Application) : AndroidViewModel(application), IBaseViewModel<ProdModel> {
    private val db = AppDatabase.getInstance(application)
    val repository = ProdRepository(db.prodDao(), db.masterCatalogDao(), ApiClient.createService(ProdApiService::class.java))

    override val itemsFlow: Flow<List<ProdModel>> = repository.getAllFlow().map { list -> list.map { it.toDomain() } }
    override suspend fun getById(id: String): ProdModel? = repository.getById(id)?.toDomain()
    override suspend fun fetchCatalog(): List<String> = repository.fetchCatalog()
    override suspend fun syncList() = repository.syncList()
    override suspend fun save(item: ProdModel, isNew: Boolean): Boolean = repository.save(item.toEntity(), isNew)
    override suspend fun delete(id: String): Boolean = repository.delete(id)
}
