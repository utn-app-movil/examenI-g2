package cr.ac.utn.examenI.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [
        UserSessionEntity::class,
        MasterCatalogEntity::class,
        ProvinceEntity::class,
        CantonEntity::class,
        DistrictEntity::class,
        AppEntity::class,
        BidEntity::class,
        CliEntity::class,
        DashEntity::class,
        EnsEntity::class,
        EveEntity::class,
        ExchEntity::class,
        FliEntity::class,
        InvEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun userSessionDao(): UserSessionDao
    abstract fun masterCatalogDao(): MasterCatalogDao
    abstract fun territoryDao(): TerritoryDao
    abstract fun appDao(): AppDao
    abstract fun bidDao(): BidDao
    abstract fun cliDao(): CliDao
    abstract fun dashDao(): DashDao
    abstract fun ensDao(): EnsDao
    abstract fun eveDao(): EveDao
    abstract fun exchDao(): ExchDao
    abstract fun fliDao(): FliDao
    abstract fun invDao(): InvDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "examen_database"
                )
                    .fallbackToDestructiveMigration()
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
