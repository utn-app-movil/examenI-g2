package cr.ac.utn.examenI.data.local

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey

@Entity(tableName = "user_session")
data class UserSessionEntity(
    @PrimaryKey val id: Int = 1,
    val token: String,
    val userId: String,
    val name: String,
    val email: String,
    val role: String
)

@Entity(tableName = "master_catalogs")
data class MasterCatalogEntity(
    @PrimaryKey val code: String,
    val category: String, // ej: "ESPECIALIDAD", "MONEDA", "PROVINCIA", "APORTE"
    val description: String,
    val numericValue: Double? = null
)

@Entity(tableName = "tbl_provincias")
data class ProvinceEntity(
    @PrimaryKey val id: String,
    val name: String
)

@Entity(
    tableName = "tbl_cantones",
    foreignKeys = [
        ForeignKey(
            entity = ProvinceEntity::class,
            parentColumns = ["id"],
            childColumns = ["provinceId"],
            onDelete = ForeignKey.CASCADE
        )
    ]
)
data class CantonEntity(
    @PrimaryKey val id: String,
    val provinceId: String,
    val name: String
)

@Entity(
    tableName = "tbl_distritos",
    foreignKeys = [
        ForeignKey(
            entity = CantonEntity::class,
            parentColumns = ["id"],
            childColumns = ["cantonId"],
            onDelete = ForeignKey.CASCADE
        )
    ]
)
data class DistrictEntity(
    @PrimaryKey val id: String,
    val cantonId: String,
    val name: String
)
