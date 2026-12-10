package cr.ac.utn.examenI.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import cr.ac.utn.examenI.data.local.*
import cr.ac.utn.examenI.data.remote.ApiClient
import cr.ac.utn.examenI.data.remote.NotifApiService
import cr.ac.utn.examenI.data.repository.NotifRepository
import cr.ac.utn.examenI.domain.model.NotifModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class NotifViewModel(application: Application) : AndroidViewModel(application), IBaseViewModel<NotifModel> {
    private val db = AppDatabase.getInstance(application)
    val repository = NotifRepository(db.notifDao(), db.masterCatalogDao(), ApiClient.createService(NotifApiService::class.java))

    override val itemsFlow: Flow<List<NotifModel>> = repository.getAllFlow().map { list -> list.map { it.toDomain() } }
    override suspend fun getById(id: String): NotifModel? = repository.getById(id)?.toDomain()
    override suspend fun fetchCatalog(): List<String> = repository.fetchCatalog()
    override suspend fun syncList() = repository.syncList()
    override suspend fun save(item: NotifModel, isNew: Boolean): Boolean = repository.save(item.toEntity(), isNew)
    override suspend fun delete(id: String): Boolean = repository.delete(id)
}
