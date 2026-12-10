package cr.ac.utn.examenI.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import cr.ac.utn.examenI.data.local.*
import cr.ac.utn.examenI.data.remote.ApiClient
import cr.ac.utn.examenI.data.remote.PhaApiService
import cr.ac.utn.examenI.data.repository.PhaRepository
import cr.ac.utn.examenI.domain.model.PhaModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class PhaViewModel(application: Application) : AndroidViewModel(application), IBaseViewModel<PhaModel> {
    private val db = AppDatabase.getInstance(application)
    val repository = PhaRepository(db.phaDao(), db.masterCatalogDao(), ApiClient.createService(PhaApiService::class.java))

    override val itemsFlow: Flow<List<PhaModel>> = repository.getAllFlow().map { list -> list.map { it.toDomain() } }
    override suspend fun getById(id: String): PhaModel? = repository.getById(id)?.toDomain()
    override suspend fun fetchCatalog(): List<String> = repository.fetchCatalog()
    override suspend fun syncList() = repository.syncList()
    override suspend fun save(item: PhaModel, isNew: Boolean): Boolean = repository.save(item.toEntity(), isNew)
    override suspend fun delete(id: String): Boolean = repository.delete(id)
}
