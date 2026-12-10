package cr.ac.utn.examenI.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import cr.ac.utn.examenI.data.local.*
import cr.ac.utn.examenI.data.remote.ApiClient
import cr.ac.utn.examenI.data.remote.FliApiService
import cr.ac.utn.examenI.data.repository.FliRepository
import cr.ac.utn.examenI.domain.model.FliModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class FliViewModel(application: Application) : AndroidViewModel(application), IBaseViewModel<FliModel> {
    private val db = AppDatabase.getInstance(application)
    val repository = FliRepository(db.fliDao(), db.masterCatalogDao(), ApiClient.createService(FliApiService::class.java))

    override val itemsFlow: Flow<List<FliModel>> = repository.getAllFlow().map { list -> list.map { it.toDomain() } }
    override suspend fun getById(id: String): FliModel? = repository.getById(id)?.toDomain()
    override suspend fun fetchCatalog(): List<String> = repository.fetchCatalog()
    override suspend fun syncList() = repository.syncList()
    override suspend fun save(item: FliModel, isNew: Boolean): Boolean = repository.save(item.toEntity(), isNew)
    override suspend fun delete(id: String): Boolean = repository.delete(id)
}
