package cr.ac.utn.examenI.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import cr.ac.utn.examenI.data.local.*
import cr.ac.utn.examenI.data.remote.ApiClient
import cr.ac.utn.examenI.data.remote.LicApiService
import cr.ac.utn.examenI.data.repository.LicRepository
import cr.ac.utn.examenI.domain.model.LicModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class LicViewModel(application: Application) : AndroidViewModel(application), IBaseViewModel<LicModel> {
    private val db = AppDatabase.getInstance(application)
    val repository = LicRepository(db.licDao(), db.masterCatalogDao(), ApiClient.createService(LicApiService::class.java))

    override val itemsFlow: Flow<List<LicModel>> = repository.getAllFlow().map { list -> list.map { it.toDomain() } }
    override suspend fun getById(id: String): LicModel? = repository.getById(id)?.toDomain()
    override suspend fun fetchCatalog(): List<String> = repository.fetchCatalog()
    override suspend fun syncList() = repository.syncList()
    override suspend fun save(item: LicModel, isNew: Boolean): Boolean = repository.save(item.toEntity(), isNew)
    override suspend fun delete(id: String): Boolean = repository.delete(id)
}
