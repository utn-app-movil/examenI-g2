package cr.ac.utn.examenI.data.local

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import kotlinx.coroutines.flow.Flow

@Dao
interface AppDao {
    @Query("SELECT * FROM tbl_appointments ORDER BY appointmentDateTime ASC")
    fun getAllFlow(): Flow<List<AppEntity>>

    @Query("SELECT * FROM tbl_appointments WHERE id = :id LIMIT 1")
    suspend fun getById(id: String): AppEntity?

    @Upsert
    suspend fun upsert(item: AppEntity)

    @Upsert
    suspend fun upsertAll(items: List<AppEntity>)

    @Query("DELETE FROM tbl_appointments WHERE id = :id")
    suspend fun deleteById(id: String)
}

@Dao
interface BidDao {
    @Query("SELECT * FROM tbl_bids ORDER BY bidDateTime DESC")
    fun getAllFlow(): Flow<List<BidEntity>>

    @Query("SELECT * FROM tbl_bids WHERE id = :id LIMIT 1")
    suspend fun getById(id: String): BidEntity?

    @Upsert
    suspend fun upsert(item: BidEntity)

    @Upsert
    suspend fun upsertAll(items: List<BidEntity>)

    @Query("DELETE FROM tbl_bids WHERE id = :id")
    suspend fun deleteById(id: String)
}

@Dao
interface CliDao {
    @Query("SELECT * FROM tbl_clients ORDER BY companyName ASC")
    fun getAllFlow(): Flow<List<CliEntity>>

    @Query("SELECT * FROM tbl_clients WHERE id = :id LIMIT 1")
    suspend fun getById(id: String): CliEntity?

    @Upsert
    suspend fun upsert(item: CliEntity)

    @Upsert
    suspend fun upsertAll(items: List<CliEntity>)

    @Query("DELETE FROM tbl_clients WHERE id = :id")
    suspend fun deleteById(id: String)
}

@Dao
interface DashDao {
    @Query("SELECT * FROM tbl_dashboard ORDER BY year DESC, month DESC")
    fun getAllFlow(): Flow<List<DashEntity>>

    @Query("SELECT * FROM tbl_dashboard WHERE id = :id LIMIT 1")
    suspend fun getById(id: String): DashEntity?

    @Upsert
    suspend fun upsert(item: DashEntity)

    @Upsert
    suspend fun upsertAll(items: List<DashEntity>)

    @Query("DELETE FROM tbl_dashboard WHERE id = :id")
    suspend fun deleteById(id: String)
}

@Dao
interface EnsDao {
    @Query("SELECT * FROM tbl_insurance_policies ORDER BY startDate DESC")
    fun getAllFlow(): Flow<List<EnsEntity>>

    @Query("SELECT * FROM tbl_insurance_policies WHERE id = :id LIMIT 1")
    suspend fun getById(id: String): EnsEntity?

    @Upsert
    suspend fun upsert(item: EnsEntity)

    @Upsert
    suspend fun upsertAll(items: List<EnsEntity>)

    @Query("DELETE FROM tbl_insurance_policies WHERE id = :id")
    suspend fun deleteById(id: String)
}

@Dao
interface EveDao {
    @Query("SELECT * FROM tbl_events ORDER BY eventDateTime ASC")
    fun getAllFlow(): Flow<List<EveEntity>>

    @Query("SELECT * FROM tbl_events WHERE id = :id LIMIT 1")
    suspend fun getById(id: String): EveEntity?

    @Upsert
    suspend fun upsert(item: EveEntity)

    @Upsert
    suspend fun upsertAll(items: List<EveEntity>)

    @Query("DELETE FROM tbl_events WHERE id = :id")
    suspend fun deleteById(id: String)
}

@Dao
interface ExchDao {
    @Query("SELECT * FROM tbl_exchanges ORDER BY exchangeDateTime DESC")
    fun getAllFlow(): Flow<List<ExchEntity>>

    @Query("SELECT * FROM tbl_exchanges WHERE id = :id LIMIT 1")
    suspend fun getById(id: String): ExchEntity?

    @Upsert
    suspend fun upsert(item: ExchEntity)

    @Upsert
    suspend fun upsertAll(items: List<ExchEntity>)

    @Query("DELETE FROM tbl_exchanges WHERE id = :id")
    suspend fun deleteById(id: String)
}

@Dao
interface FliDao {
    @Query("SELECT * FROM tbl_flights ORDER BY flightDateTime ASC")
    fun getAllFlow(): Flow<List<FliEntity>>

    @Query("SELECT * FROM tbl_flights WHERE id = :id LIMIT 1")
    suspend fun getById(id: String): FliEntity?

    @Upsert
    suspend fun upsert(item: FliEntity)

    @Upsert
    suspend fun upsertAll(items: List<FliEntity>)

    @Query("DELETE FROM tbl_flights WHERE id = :id")
    suspend fun deleteById(id: String)
}

@Dao
interface InvDao {
    @Query("SELECT * FROM tbl_inventory ORDER BY entryDateTime DESC")
    fun getAllFlow(): Flow<List<InvEntity>>

    @Query("SELECT * FROM tbl_inventory WHERE id = :id LIMIT 1")
    suspend fun getById(id: String): InvEntity?

    @Upsert
    suspend fun upsert(item: InvEntity)

    @Upsert
    suspend fun upsertAll(items: List<InvEntity>)

    @Query("DELETE FROM tbl_inventory WHERE id = :id")
    suspend fun deleteById(id: String)
}
