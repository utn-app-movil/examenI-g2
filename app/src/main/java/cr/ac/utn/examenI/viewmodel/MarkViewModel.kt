package cr.ac.utn.examenI.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import cr.ac.utn.examenI.data.local.*
import cr.ac.utn.examenI.data.remote.ApiClient
import cr.ac.utn.examenI.data.remote.MarkApiService
import cr.ac.utn.examenI.data.repository.MarkRepository
import cr.ac.utn.examenI.domain.model.MarkModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class MarkViewModel(application: Application) : AndroidViewModel(application), IBaseViewModel<MarkModel> {
    private val db = AppDatabase.getInstance(application)
    val repository = MarkRepository(db.markDao(), db.masterCatalogDao(), ApiClient.createService(MarkApiService::class.java))

    override val itemsFlow: Flow<List<MarkModel>> = repository.getAllFlow().map { list -> list.map { it.toDomain() } }
    override suspend fun getById(id: String): MarkModel? = repository.getById(id)?.toDomain()
    override suspend fun fetchCatalog(): List<String> = repository.fetchCatalog()
    override suspend fun syncList() = repository.syncList()
    override suspend fun save(item: MarkModel, isNew: Boolean): Boolean = repository.save(item.toEntity(), isNew)
    override suspend fun delete(id: String): Boolean = repository.delete(id)
}
