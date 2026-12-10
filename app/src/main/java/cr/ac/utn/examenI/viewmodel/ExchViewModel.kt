package cr.ac.utn.examenI.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import cr.ac.utn.examenI.data.local.*
import cr.ac.utn.examenI.data.remote.ApiClient
import cr.ac.utn.examenI.data.remote.ExchApiService
import cr.ac.utn.examenI.data.repository.ExchRepository
import cr.ac.utn.examenI.domain.model.ExchModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class ExchViewModel(application: Application) : AndroidViewModel(application), IBaseViewModel<ExchModel> {
    private val db = AppDatabase.getInstance(application)
    val repository = ExchRepository(db.exchDao(), db.masterCatalogDao(), ApiClient.createService(ExchApiService::class.java))

    override val itemsFlow: Flow<List<ExchModel>> = repository.getAllFlow().map { list -> list.map { it.toDomain() } }
    override suspend fun getById(id: String): ExchModel? = repository.getById(id)?.toDomain()
    override suspend fun fetchCatalog(): List<String> = repository.fetchCatalog()
    override suspend fun syncList() = repository.syncList()
    override suspend fun save(item: ExchModel, isNew: Boolean): Boolean = repository.save(item.toEntity(), isNew)
    override suspend fun delete(id: String): Boolean = repository.delete(id)
}
