package cr.ac.utn.examenI.data.local

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import kotlinx.coroutines.flow.Flow

// 1. App
@Dao
interface AppDao {
    @Query("SELECT * FROM tbl_appointments")
    fun getAllFlow(): Flow<List<AppEntity>>

    @Query("SELECT * FROM tbl_appointments WHERE recordId = :recordId OR id = :recordId LIMIT 1")
    suspend fun getById(recordId: String): AppEntity?

    @Upsert
    suspend fun upsert(entity: AppEntity)

    @Upsert
    suspend fun upsertAll(entities: List<AppEntity>)

    @Query("DELETE FROM tbl_appointments WHERE recordId = :recordId OR id = :recordId")
    suspend fun deleteById(recordId: String)
}

// 2. Bid
@Dao
interface BidDao {
    @Query("SELECT * FROM tbl_bids")
    fun getAllFlow(): Flow<List<BidEntity>>

    @Query("SELECT * FROM tbl_bids WHERE recordId = :recordId OR id = :recordId LIMIT 1")
    suspend fun getById(recordId: String): BidEntity?

    @Upsert
    suspend fun upsert(entity: BidEntity)

    @Upsert
    suspend fun upsertAll(entities: List<BidEntity>)

    @Query("DELETE FROM tbl_bids WHERE recordId = :recordId OR id = :recordId")
    suspend fun deleteById(recordId: String)
}

// 3. Cli
@Dao
interface CliDao {
    @Query("SELECT * FROM tbl_clients")
    fun getAllFlow(): Flow<List<CliEntity>>

    @Query("SELECT * FROM tbl_clients WHERE recordId = :recordId OR id = :recordId LIMIT 1")
    suspend fun getById(recordId: String): CliEntity?

    @Upsert
    suspend fun upsert(entity: CliEntity)

    @Upsert
    suspend fun upsertAll(entities: List<CliEntity>)

    @Query("DELETE FROM tbl_clients WHERE recordId = :recordId OR id = :recordId")
    suspend fun deleteById(recordId: String)
}

// 4. Dash
@Dao
interface DashDao {
    @Query("SELECT * FROM tbl_dashboard")
    fun getAllFlow(): Flow<List<DashEntity>>

    @Query("SELECT * FROM tbl_dashboard WHERE recordId = :recordId OR id = :recordId LIMIT 1")
    suspend fun getById(recordId: String): DashEntity?

    @Upsert
    suspend fun upsert(entity: DashEntity)

    @Upsert
    suspend fun upsertAll(entities: List<DashEntity>)

    @Query("DELETE FROM tbl_dashboard WHERE recordId = :recordId OR id = :recordId")
    suspend fun deleteById(recordId: String)
}

// 5. Ens
@Dao
interface EnsDao {
    @Query("SELECT * FROM tbl_insurance_policies")
    fun getAllFlow(): Flow<List<EnsEntity>>

    @Query("SELECT * FROM tbl_insurance_policies WHERE recordId = :recordId OR id = :recordId LIMIT 1")
    suspend fun getById(recordId: String): EnsEntity?

    @Upsert
    suspend fun upsert(entity: EnsEntity)

    @Upsert
    suspend fun upsertAll(entities: List<EnsEntity>)

    @Query("DELETE FROM tbl_insurance_policies WHERE recordId = :recordId OR id = :recordId")
    suspend fun deleteById(recordId: String)
}

// 6. Eve
@Dao
interface EveDao {
    @Query("SELECT * FROM tbl_events")
    fun getAllFlow(): Flow<List<EveEntity>>

    @Query("SELECT * FROM tbl_events WHERE recordId = :recordId OR id = :recordId LIMIT 1")
    suspend fun getById(recordId: String): EveEntity?

    @Upsert
    suspend fun upsert(entity: EveEntity)

    @Upsert
    suspend fun upsertAll(entities: List<EveEntity>)

    @Query("DELETE FROM tbl_events WHERE recordId = :recordId OR id = :recordId")
    suspend fun deleteById(recordId: String)
}

// 7. Exch
@Dao
interface ExchDao {
    @Query("SELECT * FROM tbl_exchanges")
    fun getAllFlow(): Flow<List<ExchEntity>>

    @Query("SELECT * FROM tbl_exchanges WHERE recordId = :recordId OR id = :recordId LIMIT 1")
    suspend fun getById(recordId: String): ExchEntity?

    @Upsert
    suspend fun upsert(entity: ExchEntity)

    @Upsert
    suspend fun upsertAll(entities: List<ExchEntity>)

    @Query("DELETE FROM tbl_exchanges WHERE recordId = :recordId OR id = :recordId")
    suspend fun deleteById(recordId: String)
}

// 8. Fli
@Dao
interface FliDao {
    @Query("SELECT * FROM tbl_flights")
    fun getAllFlow(): Flow<List<FliEntity>>

    @Query("SELECT * FROM tbl_flights WHERE recordId = :recordId OR id = :recordId LIMIT 1")
    suspend fun getById(recordId: String): FliEntity?

    @Upsert
    suspend fun upsert(entity: FliEntity)

    @Upsert
    suspend fun upsertAll(entities: List<FliEntity>)

    @Query("DELETE FROM tbl_flights WHERE recordId = :recordId OR id = :recordId")
    suspend fun deleteById(recordId: String)
}

// 9. Inv
@Dao
interface InvDao {
    @Query("SELECT * FROM tbl_inventory")
    fun getAllFlow(): Flow<List<InvEntity>>

    @Query("SELECT * FROM tbl_inventory WHERE recordId = :recordId OR id = :recordId LIMIT 1")
    suspend fun getById(recordId: String): InvEntity?

    @Upsert
    suspend fun upsert(entity: InvEntity)

    @Upsert
    suspend fun upsertAll(entities: List<InvEntity>)

    @Query("DELETE FROM tbl_inventory WHERE recordId = :recordId OR id = :recordId")
    suspend fun deleteById(recordId: String)
}

// 10. Lib
@Dao
interface LibDao {
    @Query("SELECT * FROM tbl_books")
    fun getAllFlow(): Flow<List<LibEntity>>

    @Query("SELECT * FROM tbl_books WHERE recordId = :recordId OR id = :recordId LIMIT 1")
    suspend fun getById(recordId: String): LibEntity?

    @Upsert
    suspend fun upsert(entity: LibEntity)

    @Upsert
    suspend fun upsertAll(entities: List<LibEntity>)

    @Query("DELETE FROM tbl_books WHERE recordId = :recordId OR id = :recordId")
    suspend fun deleteById(recordId: String)
}

// 11. Lic
@Dao
interface LicDao {
    @Query("SELECT * FROM tbl_licenses")
    fun getAllFlow(): Flow<List<LicEntity>>

    @Query("SELECT * FROM tbl_licenses WHERE recordId = :recordId OR id = :recordId LIMIT 1")
    suspend fun getById(recordId: String): LicEntity?

    @Upsert
    suspend fun upsert(entity: LicEntity)

    @Upsert
    suspend fun upsertAll(entities: List<LicEntity>)

    @Query("DELETE FROM tbl_licenses WHERE recordId = :recordId OR id = :recordId")
    suspend fun deleteById(recordId: String)
}

// 12. Mark
@Dao
interface MarkDao {
    @Query("SELECT * FROM tbl_marketing")
    fun getAllFlow(): Flow<List<MarkEntity>>

    @Query("SELECT * FROM tbl_marketing WHERE recordId = :recordId OR id = :recordId LIMIT 1")
    suspend fun getById(recordId: String): MarkEntity?

    @Upsert
    suspend fun upsert(entity: MarkEntity)

    @Upsert
    suspend fun upsertAll(entities: List<MarkEntity>)

    @Query("DELETE FROM tbl_marketing WHERE recordId = :recordId OR id = :recordId")
    suspend fun deleteById(recordId: String)
}

// 13. Med
@Dao
interface MedDao {
    @Query("SELECT * FROM tbl_medications")
    fun getAllFlow(): Flow<List<MedEntity>>

    @Query("SELECT * FROM tbl_medications WHERE recordId = :recordId OR id = :recordId LIMIT 1")
    suspend fun getById(recordId: String): MedEntity?

    @Upsert
    suspend fun upsert(entity: MedEntity)

    @Upsert
    suspend fun upsertAll(entities: List<MedEntity>)

    @Query("DELETE FROM tbl_medications WHERE recordId = :recordId OR id = :recordId")
    suspend fun deleteById(recordId: String)
}

// 14. Notif
@Dao
interface NotifDao {
    @Query("SELECT * FROM tbl_notifications")
    fun getAllFlow(): Flow<List<NotifEntity>>

    @Query("SELECT * FROM tbl_notifications WHERE recordId = :recordId OR id = :recordId LIMIT 1")
    suspend fun getById(recordId: String): NotifEntity?

    @Upsert
    suspend fun upsert(entity: NotifEntity)

    @Upsert
    suspend fun upsertAll(entities: List<NotifEntity>)

    @Query("DELETE FROM tbl_notifications WHERE recordId = :recordId OR id = :recordId")
    suspend fun deleteById(recordId: String)
}

// 15. Pay
@Dao
interface PayDao {
    @Query("SELECT * FROM tbl_payroll")
    fun getAllFlow(): Flow<List<PayEntity>>

    @Query("SELECT * FROM tbl_payroll WHERE recordId = :recordId OR id = :recordId LIMIT 1")
    suspend fun getById(recordId: String): PayEntity?

    @Upsert
    suspend fun upsert(entity: PayEntity)

    @Upsert
    suspend fun upsertAll(entities: List<PayEntity>)

    @Query("DELETE FROM tbl_payroll WHERE recordId = :recordId OR id = :recordId")
    suspend fun deleteById(recordId: String)
}

// 16. Payen
@Dao
interface PayenDao {
    @Query("SELECT * FROM tbl_policy_payments")
    fun getAllFlow(): Flow<List<PayenEntity>>

    @Query("SELECT * FROM tbl_policy_payments WHERE recordId = :recordId OR id = :recordId LIMIT 1")
    suspend fun getById(recordId: String): PayenEntity?

    @Upsert
    suspend fun upsert(entity: PayenEntity)

    @Upsert
    suspend fun upsertAll(entities: List<PayenEntity>)

    @Query("DELETE FROM tbl_policy_payments WHERE recordId = :recordId OR id = :recordId")
    suspend fun deleteById(recordId: String)
}

// 17. Pha
@Dao
interface PhaDao {
    @Query("SELECT * FROM tbl_pharmacy_sales")
    fun getAllFlow(): Flow<List<PhaEntity>>

    @Query("SELECT * FROM tbl_pharmacy_sales WHERE recordId = :recordId OR id = :recordId LIMIT 1")
    suspend fun getById(recordId: String): PhaEntity?

    @Upsert
    suspend fun upsert(entity: PhaEntity)

    @Upsert
    suspend fun upsertAll(entities: List<PhaEntity>)

    @Query("DELETE FROM tbl_pharmacy_sales WHERE recordId = :recordId OR id = :recordId")
    suspend fun deleteById(recordId: String)
}

// 18. Prod
@Dao
interface ProdDao {
    @Query("SELECT * FROM tbl_product_orders")
    fun getAllFlow(): Flow<List<ProdEntity>>

    @Query("SELECT * FROM tbl_product_orders WHERE recordId = :recordId OR id = :recordId LIMIT 1")
    suspend fun getById(recordId: String): ProdEntity?

    @Upsert
    suspend fun upsert(entity: ProdEntity)

    @Upsert
    suspend fun upsertAll(entities: List<ProdEntity>)

    @Query("DELETE FROM tbl_product_orders WHERE recordId = :recordId OR id = :recordId")
    suspend fun deleteById(recordId: String)
}

// 19. Recru
@Dao
interface RecruDao {
    @Query("SELECT * FROM tbl_recruitment")
    fun getAllFlow(): Flow<List<RecruEntity>>

    @Query("SELECT * FROM tbl_recruitment WHERE recordId = :recordId OR id = :recordId LIMIT 1")
    suspend fun getById(recordId: String): RecruEntity?

    @Upsert
    suspend fun upsert(entity: RecruEntity)

    @Upsert
    suspend fun upsertAll(entities: List<RecruEntity>)

    @Query("DELETE FROM tbl_recruitment WHERE recordId = :recordId OR id = :recordId")
    suspend fun deleteById(recordId: String)
}

// 20. Recy
@Dao
interface RecyDao {
    @Query("SELECT * FROM tbl_recycling")
    fun getAllFlow(): Flow<List<RecyEntity>>

    @Query("SELECT * FROM tbl_recycling WHERE recordId = :recordId OR id = :recordId LIMIT 1")
    suspend fun getById(recordId: String): RecyEntity?

    @Upsert
    suspend fun upsert(entity: RecyEntity)

    @Upsert
    suspend fun upsertAll(entities: List<RecyEntity>)

    @Query("DELETE FROM tbl_recycling WHERE recordId = :recordId OR id = :recordId")
    suspend fun deleteById(recordId: String)
}

// 21. Rent
@Dao
interface RentDao {
    @Query("SELECT * FROM tbl_rentals")
    fun getAllFlow(): Flow<List<RentEntity>>

    @Query("SELECT * FROM tbl_rentals WHERE recordId = :recordId OR id = :recordId LIMIT 1")
    suspend fun getById(recordId: String): RentEntity?

    @Upsert
    suspend fun upsert(entity: RentEntity)

    @Upsert
    suspend fun upsertAll(entities: List<RentEntity>)

    @Query("DELETE FROM tbl_rentals WHERE recordId = :recordId OR id = :recordId")
    suspend fun deleteById(recordId: String)
}

// 22. Ship
@Dao
interface ShipDao {
    @Query("SELECT * FROM tbl_shipping")
    fun getAllFlow(): Flow<List<ShipEntity>>

    @Query("SELECT * FROM tbl_shipping WHERE recordId = :recordId OR id = :recordId LIMIT 1")
    suspend fun getById(recordId: String): ShipEntity?

    @Upsert
    suspend fun upsert(entity: ShipEntity)

    @Upsert
    suspend fun upsertAll(entities: List<ShipEntity>)

    @Query("DELETE FROM tbl_shipping WHERE recordId = :recordId OR id = :recordId")
    suspend fun deleteById(recordId: String)
}

// 23. Sin
@Dao
interface SinDao {
    @Query("SELECT * FROM tbl_sinpe")
    fun getAllFlow(): Flow<List<SinEntity>>

    @Query("SELECT * FROM tbl_sinpe WHERE recordId = :recordId OR id = :recordId LIMIT 1")
    suspend fun getById(recordId: String): SinEntity?

    @Upsert
    suspend fun upsert(entity: SinEntity)

    @Upsert
    suspend fun upsertAll(entities: List<SinEntity>)

    @Query("DELETE FROM tbl_sinpe WHERE recordId = :recordId OR id = :recordId")
    suspend fun deleteById(recordId: String)
}

// 24. Train
@Dao
interface TrainDao {
    @Query("SELECT * FROM tbl_training")
    fun getAllFlow(): Flow<List<TrainEntity>>

    @Query("SELECT * FROM tbl_training WHERE recordId = :recordId OR id = :recordId LIMIT 1")
    suspend fun getById(recordId: String): TrainEntity?

    @Upsert
    suspend fun upsert(entity: TrainEntity)

    @Upsert
    suspend fun upsertAll(entities: List<TrainEntity>)

    @Query("DELETE FROM tbl_training WHERE recordId = :recordId OR id = :recordId")
    suspend fun deleteById(recordId: String)
}

// 25. Vac
@Dao
interface VacDao {
    @Query("SELECT * FROM tbl_vaccines")
    fun getAllFlow(): Flow<List<VacEntity>>

    @Query("SELECT * FROM tbl_vaccines WHERE recordId = :recordId OR id = :recordId LIMIT 1")
    suspend fun getById(recordId: String): VacEntity?

    @Upsert
    suspend fun upsert(entity: VacEntity)

    @Upsert
    suspend fun upsertAll(entities: List<VacEntity>)

    @Query("DELETE FROM tbl_vaccines WHERE recordId = :recordId OR id = :recordId")
    suspend fun deleteById(recordId: String)
}

// 26. Veh
@Dao
interface VehDao {
    @Query("SELECT * FROM tbl_vehicles")
    fun getAllFlow(): Flow<List<VehEntity>>

    @Query("SELECT * FROM tbl_vehicles WHERE recordId = :recordId OR id = :recordId LIMIT 1")
    suspend fun getById(recordId: String): VehEntity?

    @Upsert
    suspend fun upsert(entity: VehEntity)

    @Upsert
    suspend fun upsertAll(entities: List<VehEntity>)

    @Query("DELETE FROM tbl_vehicles WHERE recordId = :recordId OR id = :recordId")
    suspend fun deleteById(recordId: String)
}

// 27. Wat
@Dao
interface WatDao {
    @Query("SELECT * FROM tbl_water_readings")
    fun getAllFlow(): Flow<List<WatEntity>>

    @Query("SELECT * FROM tbl_water_readings WHERE recordId = :recordId OR id = :recordId LIMIT 1")
    suspend fun getById(recordId: String): WatEntity?

    @Upsert
    suspend fun upsert(entity: WatEntity)

    @Upsert
    suspend fun upsertAll(entities: List<WatEntity>)

    @Query("DELETE FROM tbl_water_readings WHERE recordId = :recordId OR id = :recordId")
    suspend fun deleteById(recordId: String)
}
