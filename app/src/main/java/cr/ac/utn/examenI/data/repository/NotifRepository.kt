package cr.ac.utn.examenI.data.repository

import cr.ac.utn.examenI.data.local.*
import cr.ac.utn.examenI.data.remote.*
import cr.ac.utn.examenI.data.remote.catalog.*
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class NotifRepository(
    private val catalogDao: MasterCatalogDao,
    private val api: NotifApiService
) : IBaseRepository<NotifEntity> {

    private val _itemsFlow = MutableStateFlow<List<NotifEntity>>(emptyList())

    override fun getAllFlow(): Flow<List<NotifEntity>> = _itemsFlow.asStateFlow()

    override suspend fun getById(id: String): NotifEntity? {
        try {
            val response = api.getAll()
            if (response.isSuccessful && response.body()?.data != null) {
                val list = response.body()!!.data!!
                _itemsFlow.value = list
                return list.find { it.recordId == id || it.id == id }
            }
        } catch (e: Exception) { e.printStackTrace() }
        return _itemsFlow.value.find { it.recordId == id || it.id == id }
    }

    override suspend fun fetchCatalog(): List<String> {
        try {
            val response = api.getCatalog()
            val list = response.body()?.data?.priorities?.map { it.name } ?: emptyList()
            if (list.isNotEmpty()) {
                catalogDao.upsertAll(list.map { MasterCatalogEntity(code = it, category = "NOTIF_CATALOG", description = it) })
                return list
            }
        } catch (e: Exception) { e.printStackTrace() }
        return catalogDao.getByCategory("NOTIF_CATALOG").map { it.code }
    }

    override suspend fun syncList() {
        try {
            val response = api.getAll()
            if (response.isSuccessful && response.body()?.data != null) {
                _itemsFlow.value = response.body()!!.data!!
            }
        } catch (e: Exception) { e.printStackTrace() }
    }

    override suspend fun save(item: NotifEntity, isNew: Boolean): Boolean {
        try {
            val recordId = if (item.recordId.isNotEmpty()) item.recordId else item.id
            val res = if (isNew) api.create(item) else api.update(recordId, item)
            if (res.isSuccessful) {
                syncList()
                return true
            }
        } catch (e: Exception) { e.printStackTrace() }
        return false
    }

    override suspend fun delete(id: String): Boolean {
        try {
            val res = api.delete(id)
            if (res.isSuccessful) {
                syncList()
                return true
            }
        } catch (e: Exception) { e.printStackTrace() }
        return false
    }
}
