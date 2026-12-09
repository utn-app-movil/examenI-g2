package cr.ac.utn.examenI.data.repository

import cr.ac.utn.examenI.data.local.*
import cr.ac.utn.examenI.data.remote.*
import kotlinx.coroutines.flow.Flow

class TerritoryRepository(
    private val dao: TerritoryDao,
    private val api: TerritoryApiService
) {
    fun getProvincesFlow() = dao.getAllProvincesFlow()
    fun getCantonsFlow(provinceId: String) = dao.getCantonsByProvinceFlow(provinceId)
    fun getDistrictsFlow(cantonId: String) = dao.getDistrictsByCantonFlow(cantonId)

    suspend fun syncTerritory() {
        try {
            val response = api.getTerritoryHierarchy()
            if (response.isSuccessful && response.body()?.data != null) {
                val provincesDto = response.body()!!.data!!
                val provinceEntities = provincesDto.map { ProvinceEntity(id = it.id, name = it.name) }
                val cantonEntities = mutableListOf<CantonEntity>()
                val districtEntities = mutableListOf<DistrictEntity>()

                provincesDto.forEach { prov ->
                    prov.cantons?.forEach { cant ->
                        cantonEntities.add(CantonEntity(id = cant.id, provinceId = prov.id, name = cant.name))
                        cant.districts?.forEach { dist ->
                            districtEntities.add(DistrictEntity(id = dist.id, cantonId = cant.id, name = dist.name))
                        }
                    }
                }

                dao.upsertProvinces(provinceEntities)
                dao.upsertCantons(cantonEntities)
                dao.upsertDistricts(districtEntities)
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
}

// 1. App
class AppRepository(private val dao: AppDao, private val catalogDao: MasterCatalogDao, private val api: AppApiService) {
    fun getAllFlow(): Flow<List<AppEntity>> = dao.getAllFlow()
    suspend fun getById(id: String): AppEntity? = dao.getById(id)
    suspend fun fetchCatalog(): List<String> {
        try {
            val response = api.getCatalog()
            val list = response.body()?.data?.specialties ?: response.body()?.data?.doctors ?: emptyList()
            if (list.isNotEmpty()) {
                catalogDao.upsertAll(list.map { MasterCatalogEntity(code = it, category = "APP_CATALOG", description = it) })
            }
            if (list.isNotEmpty()) return list
        } catch (e: Exception) { e.printStackTrace() }
        return catalogDao.getByCategory("APP_CATALOG").map { it.code }
    }
    suspend fun syncList() {
        try {
            val response = api.getAll()
            if (response.isSuccessful && response.body()?.data != null) {
                dao.upsertAll(response.body()!!.data!!)
            }
        } catch (e: Exception) { e.printStackTrace() }
    }
    suspend fun save(item: AppEntity, isNew: Boolean): Boolean {
        try {
            val res = if (isNew) api.create(item) else api.update(item.recordId, item)
            val updatedItem = res.body()?.data ?: item
            dao.upsert(updatedItem)
            return true
        } catch (e: Exception) {
            e.printStackTrace()
            dao.upsert(item)
            return true
        }
    }
    suspend fun delete(id: String): Boolean {
        try { api.delete(id) } catch (e: Exception) { e.printStackTrace() }
        dao.deleteById(id)
        return true
    }
}

// 2. Bid
class BidRepository(private val dao: BidDao, private val catalogDao: MasterCatalogDao, private val api: BidApiService) {
    fun getAllFlow(): Flow<List<BidEntity>> = dao.getAllFlow()
    suspend fun getById(id: String): BidEntity? = dao.getById(id)
    suspend fun fetchCatalog(): List<String> {
        try {
            val response = api.getCatalog()
            val list = response.body()?.data?.articles ?: emptyList()
            if (list.isNotEmpty()) catalogDao.upsertAll(list.map { MasterCatalogEntity(code = it, category = "BID_CATALOG", description = it) })
            if (list.isNotEmpty()) return list
        } catch (e: Exception) { e.printStackTrace() }
        return catalogDao.getByCategory("BID_CATALOG").map { it.code }
    }
    suspend fun syncList() {
        try {
            val response = api.getAll()
            if (response.isSuccessful && response.body()?.data != null) dao.upsertAll(response.body()!!.data!!)
        } catch (e: Exception) { e.printStackTrace() }
    }
    suspend fun save(item: BidEntity, isNew: Boolean): Boolean {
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

// 3. Cli
class CliRepository(private val dao: CliDao, private val catalogDao: MasterCatalogDao, private val api: CliApiService) {
    fun getAllFlow(): Flow<List<CliEntity>> = dao.getAllFlow()
    suspend fun getById(id: String): CliEntity? = dao.getById(id)
    suspend fun fetchCatalog(): List<String> {
        try {
            val response = api.getCatalog()
            val list = response.body()?.data?.services ?: emptyList()
            if (list.isNotEmpty()) catalogDao.upsertAll(list.map { MasterCatalogEntity(code = it, category = "CLI_CATALOG", description = it) })
            if (list.isNotEmpty()) return list
        } catch (e: Exception) { e.printStackTrace() }
        return catalogDao.getByCategory("CLI_CATALOG").map { it.code }
    }
    suspend fun syncList() {
        try {
            val response = api.getAll()
            if (response.isSuccessful && response.body()?.data != null) dao.upsertAll(response.body()!!.data!!)
        } catch (e: Exception) { e.printStackTrace() }
    }
    suspend fun save(item: CliEntity, isNew: Boolean): Boolean {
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

// 4. Dash
class DashRepository(private val dao: DashDao, private val catalogDao: MasterCatalogDao, private val api: DashApiService) {
    fun getAllFlow(): Flow<List<DashEntity>> = dao.getAllFlow()
    suspend fun getById(id: String): DashEntity? = dao.getById(id)
    suspend fun fetchCatalog(): List<String> {
        try {
            val response = api.getCatalog()
            val list = response.body()?.data?.contributionTypes ?: emptyList()
            if (list.isNotEmpty()) catalogDao.upsertAll(list.map { MasterCatalogEntity(code = it, category = "DASH_CATALOG", description = it) })
            if (list.isNotEmpty()) return list
        } catch (e: Exception) { e.printStackTrace() }
        return catalogDao.getByCategory("DASH_CATALOG").map { it.code }
    }
    suspend fun syncList() {
        try {
            val response = api.getAll()
            if (response.isSuccessful && response.body()?.data != null) dao.upsertAll(response.body()!!.data!!)
        } catch (e: Exception) { e.printStackTrace() }
    }
    suspend fun save(item: DashEntity, isNew: Boolean): Boolean {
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

// 5. Ens
class EnsRepository(private val dao: EnsDao, private val catalogDao: MasterCatalogDao, private val api: EnsApiService) {
    fun getAllFlow(): Flow<List<EnsEntity>> = dao.getAllFlow()
    suspend fun getById(id: String): EnsEntity? = dao.getById(id)
    suspend fun fetchCatalog(): List<String> {
        try {
            val response = api.getCatalog()
            val list = response.body()?.data?.companies ?: emptyList()
            if (list.isNotEmpty()) catalogDao.upsertAll(list.map { MasterCatalogEntity(code = it, category = "ENS_CATALOG", description = it) })
            if (list.isNotEmpty()) return list
        } catch (e: Exception) { e.printStackTrace() }
        return catalogDao.getByCategory("ENS_CATALOG").map { it.code }
    }
    suspend fun syncList() {
        try {
            val response = api.getAll()
            if (response.isSuccessful && response.body()?.data != null) dao.upsertAll(response.body()!!.data!!)
        } catch (e: Exception) { e.printStackTrace() }
    }
    suspend fun save(item: EnsEntity, isNew: Boolean): Boolean {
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

// 6. Eve
class EveRepository(private val dao: EveDao, private val catalogDao: MasterCatalogDao, private val api: EveApiService) {
    fun getAllFlow(): Flow<List<EveEntity>> = dao.getAllFlow()
    suspend fun getById(id: String): EveEntity? = dao.getById(id)
    suspend fun fetchCatalog(): List<String> {
        try {
            val response = api.getCatalog()
            val list = response.body()?.data?.eventTypes ?: emptyList()
            if (list.isNotEmpty()) catalogDao.upsertAll(list.map { MasterCatalogEntity(code = it, category = "EVE_CATALOG", description = it) })
            if (list.isNotEmpty()) return list
        } catch (e: Exception) { e.printStackTrace() }
        return catalogDao.getByCategory("EVE_CATALOG").map { it.code }
    }
    suspend fun syncList() {
        try {
            val response = api.getAll()
            if (response.isSuccessful && response.body()?.data != null) dao.upsertAll(response.body()!!.data!!)
        } catch (e: Exception) { e.printStackTrace() }
    }
    suspend fun save(item: EveEntity, isNew: Boolean): Boolean {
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

// 7. Exch
class ExchRepository(private val dao: ExchDao, private val catalogDao: MasterCatalogDao, private val api: ExchApiService) {
    fun getAllFlow(): Flow<List<ExchEntity>> = dao.getAllFlow()
    suspend fun getById(id: String): ExchEntity? = dao.getById(id)
    suspend fun fetchCatalog(): List<String> {
        try {
            val response = api.getCatalog()
            val list = response.body()?.data?.currencies ?: emptyList()
            if (list.isNotEmpty()) catalogDao.upsertAll(list.map { MasterCatalogEntity(code = it, category = "EXCH_CATALOG", description = it) })
            if (list.isNotEmpty()) return list
        } catch (e: Exception) { e.printStackTrace() }
        return catalogDao.getByCategory("EXCH_CATALOG").map { it.code }
    }
    suspend fun syncList() {
        try {
            val response = api.getAll()
            if (response.isSuccessful && response.body()?.data != null) dao.upsertAll(response.body()!!.data!!)
        } catch (e: Exception) { e.printStackTrace() }
    }
    suspend fun save(item: ExchEntity, isNew: Boolean): Boolean {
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

// 8. Fli
class FliRepository(private val dao: FliDao, private val catalogDao: MasterCatalogDao, private val api: FliApiService) {
    fun getAllFlow(): Flow<List<FliEntity>> = dao.getAllFlow()
    suspend fun getById(id: String): FliEntity? = dao.getById(id)
    suspend fun fetchCatalog(): List<String> {
        try {
            val response = api.getCatalog()
            val list = response.body()?.data?.airports ?: emptyList()
            if (list.isNotEmpty()) catalogDao.upsertAll(list.map { MasterCatalogEntity(code = it, category = "FLI_CATALOG", description = it) })
            if (list.isNotEmpty()) return list
        } catch (e: Exception) { e.printStackTrace() }
        return catalogDao.getByCategory("FLI_CATALOG").map { it.code }
    }
    suspend fun syncList() {
        try {
            val response = api.getAll()
            if (response.isSuccessful && response.body()?.data != null) dao.upsertAll(response.body()!!.data!!)
        } catch (e: Exception) { e.printStackTrace() }
    }
    suspend fun save(item: FliEntity, isNew: Boolean): Boolean {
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

// 9. Inv
class InvRepository(private val dao: InvDao, private val catalogDao: MasterCatalogDao, private val api: InvApiService) {
    fun getAllFlow(): Flow<List<InvEntity>> = dao.getAllFlow()
    suspend fun getById(id: String): InvEntity? = dao.getById(id)
    suspend fun fetchCatalog(): List<String> {
        try {
            val response = api.getCatalog()
            val list = response.body()?.data?.suppliers ?: emptyList()
            if (list.isNotEmpty()) catalogDao.upsertAll(list.map { MasterCatalogEntity(code = it, category = "INV_CATALOG", description = it) })
            if (list.isNotEmpty()) return list
        } catch (e: Exception) { e.printStackTrace() }
        return catalogDao.getByCategory("INV_CATALOG").map { it.code }
    }
    suspend fun syncList() {
        try {
            val response = api.getAll()
            if (response.isSuccessful && response.body()?.data != null) dao.upsertAll(response.body()!!.data!!)
        } catch (e: Exception) { e.printStackTrace() }
    }
    suspend fun save(item: InvEntity, isNew: Boolean): Boolean {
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

// 10. Lib
class LibRepository(private val dao: LibDao, private val catalogDao: MasterCatalogDao, private val api: LibApiService) {
    fun getAllFlow(): Flow<List<LibEntity>> = dao.getAllFlow()
    suspend fun getById(id: String): LibEntity? = dao.getById(id)
    suspend fun fetchCatalog(): List<String> {
        try {
            val response = api.getCatalog()
            val list = response.body()?.data?.branches ?: response.body()?.data?.availableBooks ?: emptyList()
            if (list.isNotEmpty()) catalogDao.upsertAll(list.map { MasterCatalogEntity(code = it, category = "LIB_CATALOG", description = it) })
            if (list.isNotEmpty()) return list
        } catch (e: Exception) { e.printStackTrace() }
        return catalogDao.getByCategory("LIB_CATALOG").map { it.code }
    }
    suspend fun syncList() {
        try {
            val response = api.getAll()
            if (response.isSuccessful && response.body()?.data != null) dao.upsertAll(response.body()!!.data!!)
        } catch (e: Exception) { e.printStackTrace() }
    }
    suspend fun save(item: LibEntity, isNew: Boolean): Boolean {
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

// 11. Lic
class LicRepository(private val dao: LicDao, private val catalogDao: MasterCatalogDao, private val api: LicApiService) {
    fun getAllFlow(): Flow<List<LicEntity>> = dao.getAllFlow()
    suspend fun getById(id: String): LicEntity? = dao.getById(id)
    suspend fun fetchCatalog(): List<String> {
        try {
            val response = api.getCatalog()
            val list = response.body()?.data?.licenseCategories ?: emptyList()
            if (list.isNotEmpty()) catalogDao.upsertAll(list.map { MasterCatalogEntity(code = it, category = "LIC_CATALOG", description = it) })
            if (list.isNotEmpty()) return list
        } catch (e: Exception) { e.printStackTrace() }
        return catalogDao.getByCategory("LIC_CATALOG").map { it.code }
    }
    suspend fun syncList() {
        try {
            val response = api.getAll()
            if (response.isSuccessful && response.body()?.data != null) dao.upsertAll(response.body()!!.data!!)
        } catch (e: Exception) { e.printStackTrace() }
    }
    suspend fun save(item: LicEntity, isNew: Boolean): Boolean {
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

// 12. Mark
class MarkRepository(private val dao: MarkDao, private val catalogDao: MasterCatalogDao, private val api: MarkApiService) {
    fun getAllFlow(): Flow<List<MarkEntity>> = dao.getAllFlow()
    suspend fun getById(id: String): MarkEntity? = dao.getById(id)
    suspend fun fetchCatalog(): List<String> {
        try {
            val response = api.getCatalog()
            val list = response.body()?.data?.channels ?: emptyList()
            if (list.isNotEmpty()) catalogDao.upsertAll(list.map { MasterCatalogEntity(code = it, category = "MARK_CATALOG", description = it) })
            if (list.isNotEmpty()) return list
        } catch (e: Exception) { e.printStackTrace() }
        return catalogDao.getByCategory("MARK_CATALOG").map { it.code }
    }
    suspend fun syncList() {
        try {
            val response = api.getAll()
            if (response.isSuccessful && response.body()?.data != null) dao.upsertAll(response.body()!!.data!!)
        } catch (e: Exception) { e.printStackTrace() }
    }
    suspend fun save(item: MarkEntity, isNew: Boolean): Boolean {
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

// 13. Med
class MedRepository(private val dao: MedDao, private val catalogDao: MasterCatalogDao, private val api: MedApiService) {
    fun getAllFlow(): Flow<List<MedEntity>> = dao.getAllFlow()
    suspend fun getById(id: String): MedEntity? = dao.getById(id)
    suspend fun fetchCatalog(): List<String> {
        try {
            val response = api.getCatalog()
            val list = response.body()?.data?.medications ?: emptyList()
            if (list.isNotEmpty()) catalogDao.upsertAll(list.map { MasterCatalogEntity(code = it, category = "MED_CATALOG", description = it) })
            if (list.isNotEmpty()) return list
        } catch (e: Exception) { e.printStackTrace() }
        return catalogDao.getByCategory("MED_CATALOG").map { it.code }
    }
    suspend fun syncList() {
        try {
            val response = api.getAll()
            if (response.isSuccessful && response.body()?.data != null) dao.upsertAll(response.body()!!.data!!)
        } catch (e: Exception) { e.printStackTrace() }
    }
    suspend fun save(item: MedEntity, isNew: Boolean): Boolean {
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

// 14. Notif
class NotifRepository(private val dao: NotifDao, private val catalogDao: MasterCatalogDao, private val api: NotifApiService) {
    fun getAllFlow(): Flow<List<NotifEntity>> = dao.getAllFlow()
    suspend fun getById(id: String): NotifEntity? = dao.getById(id)
    suspend fun fetchCatalog(): List<String> {
        try {
            val response = api.getCatalog()
            val list = response.body()?.data?.priorities ?: emptyList()
            if (list.isNotEmpty()) catalogDao.upsertAll(list.map { MasterCatalogEntity(code = it, category = "NOTIF_CATALOG", description = it) })
            if (list.isNotEmpty()) return list
        } catch (e: Exception) { e.printStackTrace() }
        return catalogDao.getByCategory("NOTIF_CATALOG").map { it.code }
    }
    suspend fun syncList() {
        try {
            val response = api.getAll()
            if (response.isSuccessful && response.body()?.data != null) dao.upsertAll(response.body()!!.data!!)
        } catch (e: Exception) { e.printStackTrace() }
    }
    suspend fun save(item: NotifEntity, isNew: Boolean): Boolean {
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

// 15. Pay
class PayRepository(private val dao: PayDao, private val catalogDao: MasterCatalogDao, private val api: PayApiService) {
    fun getAllFlow(): Flow<List<PayEntity>> = dao.getAllFlow()
    suspend fun getById(id: String): PayEntity? = dao.getById(id)
    suspend fun fetchCatalog(): List<String> {
        try {
            val response = api.getCatalog()
            val list = response.body()?.data?.payPeriods ?: emptyList()
            if (list.isNotEmpty()) catalogDao.upsertAll(list.map { MasterCatalogEntity(code = it, category = "PAY_CATALOG", description = it) })
            if (list.isNotEmpty()) return list
        } catch (e: Exception) { e.printStackTrace() }
        return catalogDao.getByCategory("PAY_CATALOG").map { it.code }
    }
    suspend fun syncList() {
        try {
            val response = api.getAll()
            if (response.isSuccessful && response.body()?.data != null) dao.upsertAll(response.body()!!.data!!)
        } catch (e: Exception) { e.printStackTrace() }
    }
    suspend fun save(item: PayEntity, isNew: Boolean): Boolean {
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

// 16. Payen
class PayenRepository(private val dao: PayenDao, private val catalogDao: MasterCatalogDao, private val api: PayenApiService) {
    fun getAllFlow(): Flow<List<PayenEntity>> = dao.getAllFlow()
    suspend fun getById(id: String): PayenEntity? = dao.getById(id)
    suspend fun fetchCatalog(): List<String> {
        try {
            val response = api.getCatalog()
            val list = response.body()?.data?.paymentMethods ?: emptyList()
            if (list.isNotEmpty()) catalogDao.upsertAll(list.map { MasterCatalogEntity(code = it, category = "PAYEN_CATALOG", description = it) })
            if (list.isNotEmpty()) return list
        } catch (e: Exception) { e.printStackTrace() }
        return catalogDao.getByCategory("PAYEN_CATALOG").map { it.code }
    }
    suspend fun syncList() {
        try {
            val response = api.getAll()
            if (response.isSuccessful && response.body()?.data != null) dao.upsertAll(response.body()!!.data!!)
        } catch (e: Exception) { e.printStackTrace() }
    }
    suspend fun save(item: PayenEntity, isNew: Boolean): Boolean {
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

// 17. Pha
class PhaRepository(private val dao: PhaDao, private val catalogDao: MasterCatalogDao, private val api: PhaApiService) {
    fun getAllFlow(): Flow<List<PhaEntity>> = dao.getAllFlow()
    suspend fun getById(id: String): PhaEntity? = dao.getById(id)
    suspend fun fetchCatalog(): List<String> {
        try {
            val response = api.getCatalog()
            val list = response.body()?.data?.medications ?: emptyList()
            if (list.isNotEmpty()) catalogDao.upsertAll(list.map { MasterCatalogEntity(code = it, category = "PHA_CATALOG", description = it) })
            if (list.isNotEmpty()) return list
        } catch (e: Exception) { e.printStackTrace() }
        return catalogDao.getByCategory("PHA_CATALOG").map { it.code }
    }
    suspend fun syncList() {
        try {
            val response = api.getAll()
            if (response.isSuccessful && response.body()?.data != null) dao.upsertAll(response.body()!!.data!!)
        } catch (e: Exception) { e.printStackTrace() }
    }
    suspend fun save(item: PhaEntity, isNew: Boolean): Boolean {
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

// 18. Prod
class ProdRepository(private val dao: ProdDao, private val catalogDao: MasterCatalogDao, private val api: ProdApiService) {
    fun getAllFlow(): Flow<List<ProdEntity>> = dao.getAllFlow()
    suspend fun getById(id: String): ProdEntity? = dao.getById(id)
    suspend fun fetchCatalog(): List<String> {
        try {
            val response = api.getCatalog()
            val list = response.body()?.data?.categories ?: emptyList()
            if (list.isNotEmpty()) catalogDao.upsertAll(list.map { MasterCatalogEntity(code = it, category = "PROD_CATALOG", description = it) })
            if (list.isNotEmpty()) return list
        } catch (e: Exception) { e.printStackTrace() }
        return catalogDao.getByCategory("PROD_CATALOG").map { it.code }
    }
    suspend fun syncList() {
        try {
            val response = api.getAll()
            if (response.isSuccessful && response.body()?.data != null) dao.upsertAll(response.body()!!.data!!)
        } catch (e: Exception) { e.printStackTrace() }
    }
    suspend fun save(item: ProdEntity, isNew: Boolean): Boolean {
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

// 19. Recru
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

// 20. Recy
class RecyRepository(private val dao: RecyDao, private val catalogDao: MasterCatalogDao, private val api: RecyApiService) {
    fun getAllFlow(): Flow<List<RecyEntity>> = dao.getAllFlow()
    suspend fun getById(id: String): RecyEntity? = dao.getById(id)
    suspend fun fetchCatalog(): List<String> {
        try {
            val response = api.getCatalog()
            val list = response.body()?.data?.materialTypes ?: emptyList()
            if (list.isNotEmpty()) catalogDao.upsertAll(list.map { MasterCatalogEntity(code = it, category = "RECY_CATALOG", description = it) })
            if (list.isNotEmpty()) return list
        } catch (e: Exception) { e.printStackTrace() }
        return catalogDao.getByCategory("RECY_CATALOG").map { it.code }
    }
    suspend fun syncList() {
        try {
            val response = api.getAll()
            if (response.isSuccessful && response.body()?.data != null) dao.upsertAll(response.body()!!.data!!)
        } catch (e: Exception) { e.printStackTrace() }
    }
    suspend fun save(item: RecyEntity, isNew: Boolean): Boolean {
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

// 21. Rent
class RentRepository(private val dao: RentDao, private val catalogDao: MasterCatalogDao, private val api: RentApiService) {
    fun getAllFlow(): Flow<List<RentEntity>> = dao.getAllFlow()
    suspend fun getById(id: String): RentEntity? = dao.getById(id)
    suspend fun fetchCatalog(): List<String> {
        try {
            val response = api.getCatalog()
            val list = response.body()?.data?.statuses ?: emptyList()
            if (list.isNotEmpty()) catalogDao.upsertAll(list.map { MasterCatalogEntity(code = it, category = "RENT_CATALOG", description = it) })
            if (list.isNotEmpty()) return list
        } catch (e: Exception) { e.printStackTrace() }
        return catalogDao.getByCategory("RENT_CATALOG").map { it.code }
    }
    suspend fun syncList() {
        try {
            val response = api.getAll()
            if (response.isSuccessful && response.body()?.data != null) dao.upsertAll(response.body()!!.data!!)
        } catch (e: Exception) { e.printStackTrace() }
    }
    suspend fun save(item: RentEntity, isNew: Boolean): Boolean {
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

// 22. Ship
class ShipRepository(private val dao: ShipDao, private val catalogDao: MasterCatalogDao, private val api: ShipApiService) {
    fun getAllFlow(): Flow<List<ShipEntity>> = dao.getAllFlow()
    suspend fun getById(id: String): ShipEntity? = dao.getById(id)
    suspend fun fetchCatalog(): List<String> {
        try {
            val response = api.getCatalog()
            val list = response.body()?.data?.statuses ?: emptyList()
            if (list.isNotEmpty()) catalogDao.upsertAll(list.map { MasterCatalogEntity(code = it, category = "SHIP_CATALOG", description = it) })
            if (list.isNotEmpty()) return list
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

// 23. Sin
class SinRepository(private val dao: SinDao, private val catalogDao: MasterCatalogDao, private val api: SinApiService) {
    fun getAllFlow(): Flow<List<SinEntity>> = dao.getAllFlow()
    suspend fun getById(id: String): SinEntity? = dao.getById(id)
    suspend fun fetchCatalog(): List<String> {
        try {
            val response = api.getCatalog()
            val list = response.body()?.data?.banks ?: emptyList()
            if (list.isNotEmpty()) catalogDao.upsertAll(list.map { MasterCatalogEntity(code = it, category = "SIN_CATALOG", description = it) })
            if (list.isNotEmpty()) return list
        } catch (e: Exception) { e.printStackTrace() }
        return catalogDao.getByCategory("SIN_CATALOG").map { it.code }
    }
    suspend fun syncList() {
        try {
            val response = api.getAll()
            if (response.isSuccessful && response.body()?.data != null) dao.upsertAll(response.body()!!.data!!)
        } catch (e: Exception) { e.printStackTrace() }
    }
    suspend fun save(item: SinEntity, isNew: Boolean): Boolean {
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

// 24. Train
class TrainRepository(private val dao: TrainDao, private val catalogDao: MasterCatalogDao, private val api: TrainApiService) {
    fun getAllFlow(): Flow<List<TrainEntity>> = dao.getAllFlow()
    suspend fun getById(id: String): TrainEntity? = dao.getById(id)
    suspend fun fetchCatalog(): List<String> {
        try {
            val response = api.getCatalog()
            val list = response.body()?.data?.courses ?: emptyList()
            if (list.isNotEmpty()) catalogDao.upsertAll(list.map { MasterCatalogEntity(code = it, category = "TRAIN_CATALOG", description = it) })
            if (list.isNotEmpty()) return list
        } catch (e: Exception) { e.printStackTrace() }
        return catalogDao.getByCategory("TRAIN_CATALOG").map { it.code }
    }
    suspend fun syncList() {
        try {
            val response = api.getAll()
            if (response.isSuccessful && response.body()?.data != null) dao.upsertAll(response.body()!!.data!!)
        } catch (e: Exception) { e.printStackTrace() }
    }
    suspend fun save(item: TrainEntity, isNew: Boolean): Boolean {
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

// 25. Vac
class VacRepository(private val dao: VacDao, private val catalogDao: MasterCatalogDao, private val api: VacApiService) {
    fun getAllFlow(): Flow<List<VacEntity>> = dao.getAllFlow()
    suspend fun getById(id: String): VacEntity? = dao.getById(id)
    suspend fun fetchCatalog(): List<String> {
        try {
            val response = api.getCatalog()
            val list = response.body()?.data?.manufacturers ?: emptyList()
            if (list.isNotEmpty()) catalogDao.upsertAll(list.map { MasterCatalogEntity(code = it, category = "VAC_CATALOG", description = it) })
            if (list.isNotEmpty()) return list
        } catch (e: Exception) { e.printStackTrace() }
        return catalogDao.getByCategory("VAC_CATALOG").map { it.code }
    }
    suspend fun syncList() {
        try {
            val response = api.getAll()
            if (response.isSuccessful && response.body()?.data != null) dao.upsertAll(response.body()!!.data!!)
        } catch (e: Exception) { e.printStackTrace() }
    }
    suspend fun save(item: VacEntity, isNew: Boolean): Boolean {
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

// 26. Veh
class VehRepository(private val dao: VehDao, private val catalogDao: MasterCatalogDao, private val api: VehApiService) {
    fun getAllFlow(): Flow<List<VehEntity>> = dao.getAllFlow()
    suspend fun getById(id: String): VehEntity? = dao.getById(id)
    suspend fun fetchCatalog(): List<String> {
        try {
            val response = api.getCatalog()
            val list = response.body()?.data?.vehicleModels ?: emptyList()
            if (list.isNotEmpty()) catalogDao.upsertAll(list.map { MasterCatalogEntity(code = it, category = "VEH_CATALOG", description = it) })
            if (list.isNotEmpty()) return list
        } catch (e: Exception) { e.printStackTrace() }
        return catalogDao.getByCategory("VEH_CATALOG").map { it.code }
    }
    suspend fun syncList() {
        try {
            val response = api.getAll()
            if (response.isSuccessful && response.body()?.data != null) dao.upsertAll(response.body()!!.data!!)
        } catch (e: Exception) { e.printStackTrace() }
    }
    suspend fun save(item: VehEntity, isNew: Boolean): Boolean {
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

// 27. Wat
class WatRepository(private val dao: WatDao, private val catalogDao: MasterCatalogDao, private val api: WatApiService) {
    fun getAllFlow(): Flow<List<WatEntity>> = dao.getAllFlow()
    suspend fun getById(id: String): WatEntity? = dao.getById(id)
    suspend fun fetchCatalog(): List<String> {
        try {
            val response = api.getCatalog()
            val list = response.body()?.data?.statuses ?: emptyList()
            if (list.isNotEmpty()) catalogDao.upsertAll(list.map { MasterCatalogEntity(code = it, category = "WAT_CATALOG", description = it) })
            if (list.isNotEmpty()) return list
        } catch (e: Exception) { e.printStackTrace() }
        return catalogDao.getByCategory("WAT_CATALOG").map { it.code }
    }
    suspend fun syncList() {
        try {
            val response = api.getAll()
            if (response.isSuccessful && response.body()?.data != null) dao.upsertAll(response.body()!!.data!!)
        } catch (e: Exception) { e.printStackTrace() }
    }
    suspend fun save(item: WatEntity, isNew: Boolean): Boolean {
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
