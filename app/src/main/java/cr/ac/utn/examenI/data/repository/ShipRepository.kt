package cr.ac.utn.examenI.data.repository

import cr.ac.utn.examenI.data.local.*
import cr.ac.utn.examenI.data.remote.*
import kotlinx.coroutines.flow.Flow

class ShipRepository(private val dao: ShipDao, private val catalogDao: MasterCatalogDao, private val api: ShipApiService) {
    fun getAllFlow(): Flow<List<ShipEntity>> = dao.getAllFlow()
    suspend fun getById(id: String): ShipEntity? = dao.getById(id)
    suspend fun fetchCatalog(): List<String> {
        try {
            val response = api.getCatalog()
            val list = response.body()?.data?.containerTypes?.map { it.name } ?: emptyList()
            if (list.isNotEmpty()) {
                catalogDao.upsertAll(list.map { MasterCatalogEntity(code = it, category = "SHIP_CATALOG", description = it) })
                return list
            }
        } catch (e: Exception) { e.printStackTrace() }
        return catalogDao.getByCategory("SHIP_CATALOG").map { it.code }
    }
    suspend fun syncList() {
        try {
            val response = api.getAll()
            if (response.isSuccessful && response.body()?.data != null) dao.upsertAll(response.body()!!.data!!)
        } catch (e: Exception) { e.printStackTrace() }
    }
    suspend fun save(item: ShipEntity, isNew: Boolean): Boolean {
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
