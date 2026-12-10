package cr.ac.utn.examenI.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import cr.ac.utn.examenI.data.local.*
import cr.ac.utn.examenI.data.remote.ApiClient
import cr.ac.utn.examenI.data.remote.RentApiService
import cr.ac.utn.examenI.data.repository.RentRepository
import cr.ac.utn.examenI.domain.model.RentModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class RentViewModel(application: Application) : AndroidViewModel(application), IBaseViewModel<RentModel> {
    private val db = AppDatabase.getInstance(application)
    val repository = RentRepository(db.rentDao(), db.masterCatalogDao(), ApiClient.createService(RentApiService::class.java))

    override val itemsFlow: Flow<List<RentModel>> = repository.getAllFlow().map { list -> list.map { it.toDomain() } }
    override suspend fun getById(id: String): RentModel? = repository.getById(id)?.toDomain()
    override suspend fun fetchCatalog(): List<String> = repository.fetchCatalog()
    override suspend fun syncList() = repository.syncList()
    override suspend fun save(item: RentModel, isNew: Boolean): Boolean = repository.save(item.toEntity(), isNew)
    override suspend fun delete(id: String): Boolean = repository.delete(id)
}
