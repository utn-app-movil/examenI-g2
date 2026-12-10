package cr.ac.utn.examenI.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import cr.ac.utn.examenI.data.local.*
import cr.ac.utn.examenI.data.remote.ApiClient
import cr.ac.utn.examenI.data.remote.VehApiService
import cr.ac.utn.examenI.data.repository.VehRepository
import cr.ac.utn.examenI.domain.model.VehModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class VehViewModel(application: Application) : AndroidViewModel(application), IBaseViewModel<VehModel> {
    private val db = AppDatabase.getInstance(application)
    val repository = VehRepository(db.vehDao(), db.masterCatalogDao(), ApiClient.createService(VehApiService::class.java))

    override val itemsFlow: Flow<List<VehModel>> = repository.getAllFlow().map { list -> list.map { it.toDomain() } }
    override suspend fun getById(id: String): VehModel? = repository.getById(id)?.toDomain()
    override suspend fun fetchCatalog(): List<String> = repository.fetchCatalog()
    override suspend fun syncList() = repository.syncList()
    override suspend fun save(item: VehModel, isNew: Boolean): Boolean = repository.save(item.toEntity(), isNew)
    override suspend fun delete(id: String): Boolean = repository.delete(id)
}
