package cr.ac.utn.examenI.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import cr.ac.utn.examenI.data.local.*
import cr.ac.utn.examenI.data.remote.ApiClient
import cr.ac.utn.examenI.data.remote.AppApiService
import cr.ac.utn.examenI.data.repository.AppRepository
import cr.ac.utn.examenI.domain.model.AppModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class AppViewModel(application: Application) : AndroidViewModel(application), IBaseViewModel<AppModel> {
    private val db = AppDatabase.getInstance(application)
    val repository = AppRepository(db.appDao(), db.masterCatalogDao(), ApiClient.createService(AppApiService::class.java))

    override val itemsFlow: Flow<List<AppModel>> = repository.getAllFlow().map { list -> list.map { it.toDomain() } }
    override suspend fun getById(id: String): AppModel? = repository.getById(id)?.toDomain()
    override suspend fun fetchCatalog(): List<String> = repository.fetchCatalog()
    override suspend fun syncList() = repository.syncList()
    override suspend fun save(item: AppModel, isNew: Boolean): Boolean = repository.save(item.toEntity(), isNew)
    override suspend fun delete(id: String): Boolean = repository.delete(id)
}
