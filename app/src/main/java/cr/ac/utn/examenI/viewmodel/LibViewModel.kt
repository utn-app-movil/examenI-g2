package cr.ac.utn.examenI.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import cr.ac.utn.examenI.data.local.*
import cr.ac.utn.examenI.data.remote.ApiClient
import cr.ac.utn.examenI.data.remote.LibApiService
import cr.ac.utn.examenI.data.repository.LibRepository
import cr.ac.utn.examenI.domain.model.LibModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class LibViewModel(application: Application) : AndroidViewModel(application), IBaseViewModel<LibModel> {
    private val db = AppDatabase.getInstance(application)
    val repository = LibRepository(db.libDao(), db.masterCatalogDao(), ApiClient.createService(LibApiService::class.java))

    override val itemsFlow: Flow<List<LibModel>> = repository.getAllFlow().map { list -> list.map { it.toDomain() } }
    override suspend fun getById(id: String): LibModel? = repository.getById(id)?.toDomain()
    override suspend fun fetchCatalog(): List<String> = repository.fetchCatalog()
    override suspend fun syncList() = repository.syncList()
    override suspend fun save(item: LibModel, isNew: Boolean): Boolean = repository.save(item.toEntity(), isNew)
    override suspend fun delete(id: String): Boolean = repository.delete(id)
}
