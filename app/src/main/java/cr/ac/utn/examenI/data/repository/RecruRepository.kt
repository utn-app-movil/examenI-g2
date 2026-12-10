package cr.ac.utn.examenI.data.repository

import cr.ac.utn.examenI.data.local.*
import cr.ac.utn.examenI.data.remote.*
import kotlinx.coroutines.flow.Flow

class RecruRepository(private val dao: RecruDao, private val catalogDao: MasterCatalogDao, private val api: RecruApiService) {
    fun getAllFlow(): Flow<List<RecruEntity>> = dao.getAllFlow()
    suspend fun getById(id: String): RecruEntity? = dao.getById(id)
    suspend fun fetchCatalog(): List<String> {
        try {
            val response = api.getCatalog()
            val list = response.body()?.data?.degrees ?: response.body()?.data?.statuses ?: emptyList()
            if (list.isNotEmpty()) catalogDao.upsertAll(list.map { MasterCatalogEntity(code = it, category = "RECRU_CATALOG", description = it) })
            if (list.isNotEmpty()) return list
        } catch (e: Exception) { e.printStackTrace() }
        return catalogDao.getByCategory("RECRU_CATALOG").map { it.code }
    }
    suspend fun syncList() {
        try {
            val response = api.getAll()
            if (response.isSuccessful && response.body()?.data != null) dao.upsertAll(response.body()!!.data!!)
        } catch (e: Exception) { e.printStackTrace() }
    }
    suspend fun save(item: RecruEntity, isNew: Boolean): Boolean {
        try {
            val res = if (isNew) api.create(item) else api.update(item.recordId, item)
            val updated = res.body()?.data ?: item
            dao.upsert(updated)
            return true
        } catch (e: Exception) { e.printStackTrace(); dao.upsert(item); return true }
    }
    suspend fun delete(id: String): Boolean {
        try { api.delete(id) } catch (e: Exception) { e.printStackTrace() }
        dao.deleteById(id)
        return true
    }
}
