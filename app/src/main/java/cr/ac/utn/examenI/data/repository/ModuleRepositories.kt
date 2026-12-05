package cr.ac.utn.examenI.data.repository

import cr.ac.utn.examenI.data.local.AppDao
import cr.ac.utn.examenI.data.local.AppEntity
import cr.ac.utn.examenI.data.local.BidDao
import cr.ac.utn.examenI.data.local.BidEntity
import cr.ac.utn.examenI.data.local.CliDao
import cr.ac.utn.examenI.data.local.CliEntity
import cr.ac.utn.examenI.data.local.DashDao
import cr.ac.utn.examenI.data.local.DashEntity
import cr.ac.utn.examenI.data.local.EnsDao
import cr.ac.utn.examenI.data.local.EnsEntity
import cr.ac.utn.examenI.data.local.EveDao
import cr.ac.utn.examenI.data.local.EveEntity
import cr.ac.utn.examenI.data.local.ExchDao
import cr.ac.utn.examenI.data.local.ExchEntity
import cr.ac.utn.examenI.data.local.FliDao
import cr.ac.utn.examenI.data.local.FliEntity
import cr.ac.utn.examenI.data.local.InvDao
import cr.ac.utn.examenI.data.local.InvEntity
import cr.ac.utn.examenI.data.local.MasterCatalogDao
import cr.ac.utn.examenI.data.local.MasterCatalogEntity
import cr.ac.utn.examenI.data.remote.AppApiService
import cr.ac.utn.examenI.data.remote.BidApiService
import cr.ac.utn.examenI.data.remote.CliApiService
import cr.ac.utn.examenI.data.remote.DashApiService
import cr.ac.utn.examenI.data.remote.EnsApiService
import cr.ac.utn.examenI.data.remote.EveApiService
import cr.ac.utn.examenI.data.remote.ExchApiService
import cr.ac.utn.examenI.data.remote.FliApiService
import cr.ac.utn.examenI.data.remote.InvApiService
import kotlinx.coroutines.flow.Flow

class AppRepository(
    private val dao: AppDao,
    private val catalogDao: MasterCatalogDao,
    private val api: AppApiService
) {
    fun getAllFlow(): Flow<List<AppEntity>> = dao.getAllFlow()
    suspend fun getById(id: String): AppEntity? = dao.getById(id)

    suspend fun fetchCatalog(): List<String> {
        try {
            val response = api.getCatalog()
            if (response.isSuccessful && response.body() != null) {
                val cat = response.body()!!
                val list = cat.specialties ?: cat.doctors ?: emptyList()
                if (list.isNotEmpty()) {
                    val entities = list.map { MasterCatalogEntity(code = it, category = "APP_SPECIALTY", description = it) }
                    catalogDao.upsertAll(entities)
                }
                return list
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
        return catalogDao.getByCategory("APP_SPECIALTY").map { it.code }
    }

    suspend fun syncList() {
        try {
            val response = api.getAll()
            if (response.isSuccessful && response.body() != null) {
                dao.upsertAll(response.body()!!)
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    suspend fun save(item: AppEntity, isNew: Boolean): Boolean {
        try {
            val res = if (isNew) api.create(item) else api.update(item.id, item)
            if (res.isSuccessful || isNew) {
                dao.upsert(item)
                return true
            }
        } catch (e: Exception) {
            e.printStackTrace()
            // Fallback for offline usage
            dao.upsert(item)
            return true
        }
        return false
    }

    suspend fun delete(id: String): Boolean {
        try {
            api.delete(id)
            dao.deleteById(id)
            return true
        } catch (e: Exception) {
            e.printStackTrace()
            dao.deleteById(id)
            return true
        }
    }
}

class BidRepository(
    private val dao: BidDao,
    private val catalogDao: MasterCatalogDao,
    private val api: BidApiService
) {
    fun getAllFlow(): Flow<List<BidEntity>> = dao.getAllFlow()
    suspend fun getById(id: String): BidEntity? = dao.getById(id)

    suspend fun fetchCatalog(): List<String> {
        try {
            val response = api.getCatalog()
            if (response.isSuccessful && response.body() != null) {
                val articles = response.body()?.articles ?: emptyList()
                if (articles.isNotEmpty()) {
                    val entities = articles.map { MasterCatalogEntity(code = it, category = "BID_ARTICLES", description = it) }
                    catalogDao.upsertAll(entities)
                }
                return articles
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
        return catalogDao.getByCategory("BID_ARTICLES").map { it.code }
    }

    suspend fun syncList() {
        try {
            val response = api.getAll()
            if (response.isSuccessful && response.body() != null) {
                dao.upsertAll(response.body()!!)
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    suspend fun save(item: BidEntity, isNew: Boolean): Boolean {
        try {
            val res = if (isNew) api.create(item) else api.update(item.id, item)
            if (res.isSuccessful || isNew) {
                dao.upsert(item)
                return true
            }
        } catch (e: Exception) {
            e.printStackTrace()
            dao.upsert(item)
            return true
        }
        return false
    }

    suspend fun delete(id: String): Boolean {
        try {
            api.delete(id)
            dao.deleteById(id)
            return true
        } catch (e: Exception) {
            e.printStackTrace()
            dao.deleteById(id)
            return true
        }
    }
}

class CliRepository(
    private val dao: CliDao,
    private val catalogDao: MasterCatalogDao,
    private val api: CliApiService
) {
    fun getAllFlow(): Flow<List<CliEntity>> = dao.getAllFlow()
    suspend fun getById(id: String): CliEntity? = dao.getById(id)

    suspend fun fetchCatalog(): List<String> {
        try {
            val response = api.getCatalog()
            if (response.isSuccessful && response.body() != null) {
                val services = response.body()?.services ?: emptyList()
                if (services.isNotEmpty()) {
                    val entities = services.map { MasterCatalogEntity(code = it, category = "CLI_SERVICES", description = it) }
                    catalogDao.upsertAll(entities)
                }
                return services
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
        return catalogDao.getByCategory("CLI_SERVICES").map { it.code }
    }

    suspend fun syncList() {
        try {
            val response = api.getAll()
            if (response.isSuccessful && response.body() != null) {
                dao.upsertAll(response.body()!!)
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    suspend fun save(item: CliEntity, isNew: Boolean): Boolean {
        try {
            val res = if (isNew) api.create(item) else api.update(item.id, item)
            if (res.isSuccessful || isNew) {
                dao.upsert(item)
                return true
            }
        } catch (e: Exception) {
            e.printStackTrace()
            dao.upsert(item)
            return true
        }
        return false
    }

    suspend fun delete(id: String): Boolean {
        try {
            api.delete(id)
            dao.deleteById(id)
            return true
        } catch (e: Exception) {
            e.printStackTrace()
            dao.deleteById(id)
            return true
        }
    }
}

class DashRepository(
    private val dao: DashDao,
    private val catalogDao: MasterCatalogDao,
    private val api: DashApiService
) {
    fun getAllFlow(): Flow<List<DashEntity>> = dao.getAllFlow()
    suspend fun getById(id: String): DashEntity? = dao.getById(id)

    suspend fun fetchCatalog(): List<String> {
        try {
            val response = api.getCatalog()
            if (response.isSuccessful && response.body() != null) {
                val types = response.body()?.contributionTypes ?: emptyList()
                if (types.isNotEmpty()) {
                    val entities = types.map { MasterCatalogEntity(code = it, category = "DASH_TYPES", description = it) }
                    catalogDao.upsertAll(entities)
                }
                return types
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
        return catalogDao.getByCategory("DASH_TYPES").map { it.code }
    }

    suspend fun syncList() {
        try {
            val response = api.getAll()
            if (response.isSuccessful && response.body() != null) {
                dao.upsertAll(response.body()!!)
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    suspend fun save(item: DashEntity, isNew: Boolean): Boolean {
        try {
            val res = if (isNew) api.create(item) else api.update(item.id, item)
            if (res.isSuccessful || isNew) {
                dao.upsert(item)
                return true
            }
        } catch (e: Exception) {
            e.printStackTrace()
            dao.upsert(item)
            return true
        }
        return false
    }

    suspend fun delete(id: String): Boolean {
        try {
            api.delete(id)
            dao.deleteById(id)
            return true
        } catch (e: Exception) {
            e.printStackTrace()
            dao.deleteById(id)
            return true
        }
    }
}

class EnsRepository(
    private val dao: EnsDao,
    private val catalogDao: MasterCatalogDao,
    private val api: EnsApiService
) {
    fun getAllFlow(): Flow<List<EnsEntity>> = dao.getAllFlow()
    suspend fun getById(id: String): EnsEntity? = dao.getById(id)

    suspend fun fetchCatalog(): List<String> {
        try {
            val response = api.getCatalog()
            if (response.isSuccessful && response.body() != null) {
                val companies = response.body()?.companies ?: emptyList()
                if (companies.isNotEmpty()) {
                    val entities = companies.map { MasterCatalogEntity(code = it, category = "ENS_COMPANIES", description = it) }
                    catalogDao.upsertAll(entities)
                }
                return companies
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
        return catalogDao.getByCategory("ENS_COMPANIES").map { it.code }
    }

    suspend fun syncList() {
        try {
            val response = api.getAll()
            if (response.isSuccessful && response.body() != null) {
                dao.upsertAll(response.body()!!)
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    suspend fun save(item: EnsEntity, isNew: Boolean): Boolean {
        try {
            val res = if (isNew) api.create(item) else api.update(item.id, item)
            if (res.isSuccessful || isNew) {
                dao.upsert(item)
                return true
            }
        } catch (e: Exception) {
            e.printStackTrace()
            dao.upsert(item)
            return true
        }
        return false
    }

    suspend fun delete(id: String): Boolean {
        try {
            api.delete(id)
            dao.deleteById(id)
            return true
        } catch (e: Exception) {
            e.printStackTrace()
            dao.deleteById(id)
            return true
        }
    }
}

class EveRepository(
    private val dao: EveDao,
    private val catalogDao: MasterCatalogDao,
    private val api: EveApiService
) {
    fun getAllFlow(): Flow<List<EveEntity>> = dao.getAllFlow()
    suspend fun getById(id: String): EveEntity? = dao.getById(id)

    suspend fun fetchCatalog(): List<String> {
        try {
            val response = api.getCatalog()
            if (response.isSuccessful && response.body() != null) {
                val types = response.body()?.eventTypes ?: emptyList()
                if (types.isNotEmpty()) {
                    val entities = types.map { MasterCatalogEntity(code = it, category = "EVE_TYPES", description = it) }
                    catalogDao.upsertAll(entities)
                }
                return types
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
        return catalogDao.getByCategory("EVE_TYPES").map { it.code }
    }

    suspend fun syncList() {
        try {
            val response = api.getAll()
            if (response.isSuccessful && response.body() != null) {
                dao.upsertAll(response.body()!!)
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    suspend fun save(item: EveEntity, isNew: Boolean): Boolean {
        try {
            val res = if (isNew) api.create(item) else api.update(item.id, item)
            if (res.isSuccessful || isNew) {
                dao.upsert(item)
                return true
            }
        } catch (e: Exception) {
            e.printStackTrace()
            dao.upsert(item)
            return true
        }
        return false
    }

    suspend fun delete(id: String): Boolean {
        try {
            api.delete(id)
            dao.deleteById(id)
            return true
        } catch (e: Exception) {
            e.printStackTrace()
            dao.deleteById(id)
            return true
        }
    }
}

class ExchRepository(
    private val dao: ExchDao,
    private val catalogDao: MasterCatalogDao,
    private val api: ExchApiService
) {
    fun getAllFlow(): Flow<List<ExchEntity>> = dao.getAllFlow()
    suspend fun getById(id: String): ExchEntity? = dao.getById(id)

    suspend fun fetchCatalog(): List<String> {
        try {
            val response = api.getCatalog()
            if (response.isSuccessful && response.body() != null) {
                val list = response.body()?.currencies ?: emptyList()
                if (list.isNotEmpty()) {
                    val entities = list.map { MasterCatalogEntity(code = it, category = "EXCH_CURRENCIES", description = it) }
                    catalogDao.upsertAll(entities)
                }
                return list
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
        return catalogDao.getByCategory("EXCH_CURRENCIES").map { it.code }
    }

    suspend fun syncList() {
        try {
            val response = api.getAll()
            if (response.isSuccessful && response.body() != null) {
                dao.upsertAll(response.body()!!)
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    suspend fun save(item: ExchEntity, isNew: Boolean): Boolean {
        try {
            val res = if (isNew) api.create(item) else api.update(item.id, item)
            if (res.isSuccessful || isNew) {
                dao.upsert(item)
                return true
            }
        } catch (e: Exception) {
            e.printStackTrace()
            dao.upsert(item)
            return true
        }
        return false
    }

    suspend fun delete(id: String): Boolean {
        try {
            api.delete(id)
            dao.deleteById(id)
            return true
        } catch (e: Exception) {
            e.printStackTrace()
            dao.deleteById(id)
            return true
        }
    }
}

class FliRepository(
    private val dao: FliDao,
    private val catalogDao: MasterCatalogDao,
    private val api: FliApiService
) {
    fun getAllFlow(): Flow<List<FliEntity>> = dao.getAllFlow()
    suspend fun getById(id: String): FliEntity? = dao.getById(id)

    suspend fun fetchCatalog(): List<String> {
        try {
            val response = api.getCatalog()
            if (response.isSuccessful && response.body() != null) {
                val list = response.body()?.airports ?: emptyList()
                if (list.isNotEmpty()) {
                    val entities = list.map { MasterCatalogEntity(code = it, category = "FLI_AIRPORTS", description = it) }
                    catalogDao.upsertAll(entities)
                }
                return list
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
        return catalogDao.getByCategory("FLI_AIRPORTS").map { it.code }
    }

    suspend fun syncList() {
        try {
            val response = api.getAll()
            if (response.isSuccessful && response.body() != null) {
                dao.upsertAll(response.body()!!)
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    suspend fun save(item: FliEntity, isNew: Boolean): Boolean {
        try {
            val res = if (isNew) api.create(item) else api.update(item.id, item)
            if (res.isSuccessful || isNew) {
                dao.upsert(item)
                return true
            }
        } catch (e: Exception) {
            e.printStackTrace()
            dao.upsert(item)
            return true
        }
        return false
    }

    suspend fun delete(id: String): Boolean {
        try {
            api.delete(id)
            dao.deleteById(id)
            return true
        } catch (e: Exception) {
            e.printStackTrace()
            dao.deleteById(id)
            return true
        }
    }
}

class InvRepository(
    private val dao: InvDao,
    private val catalogDao: MasterCatalogDao,
    private val api: InvApiService
) {
    fun getAllFlow(): Flow<List<InvEntity>> = dao.getAllFlow()
    suspend fun getById(id: String): InvEntity? = dao.getById(id)

    suspend fun fetchCatalog(): List<String> {
        try {
            val response = api.getCatalog()
            if (response.isSuccessful && response.body() != null) {
                val list = response.body()?.suppliers ?: emptyList()
                if (list.isNotEmpty()) {
                    val entities = list.map { MasterCatalogEntity(code = it, category = "INV_SUPPLIERS", description = it) }
                    catalogDao.upsertAll(entities)
                }
                return list
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
        return catalogDao.getByCategory("INV_SUPPLIERS").map { it.code }
    }

    suspend fun syncList() {
        try {
            val response = api.getAll()
            if (response.isSuccessful && response.body() != null) {
                dao.upsertAll(response.body()!!)
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    suspend fun save(item: InvEntity, isNew: Boolean): Boolean {
        try {
            val res = if (isNew) api.create(item) else api.update(item.id, item)
            if (res.isSuccessful || isNew) {
                dao.upsert(item)
                return true
            }
        } catch (e: Exception) {
            e.printStackTrace()
            dao.upsert(item)
            return true
        }
        return false
    }

    suspend fun delete(id: String): Boolean {
        try {
            api.delete(id)
            dao.deleteById(id)
            return true
        } catch (e: Exception) {
            e.printStackTrace()
            dao.deleteById(id)
            return true
        }
    }
}
