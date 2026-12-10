package cr.ac.utn.examenI.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import cr.ac.utn.examenI.domain.model.VehModel

@Entity(tableName = "tbl_vehicles")
data class VehEntity(
    @PrimaryKey val recordId: String,
    val id: String,
    val name: String,
    val firstName: String,
    val lastName: String,
    val phone: Int,
    val email: String,
    val address: String,
    val plateNumber: String,
    val model: String,
    val batteryCapacityKwh: Double,
    val rangeKm: Int,
    val status: String,
    val lastMaintenanceDate: String,
    val createdBy: String
) {
    fun toDomain() = VehModel(
        recordId = recordId,
        id = id,
        name = name,
        firstName = firstName,
        lastName = lastName,
        phone = phone,
        email = email,
        address = address,
        plateNumber = plateNumber,
        model = model,
        batteryCapacityKwh = batteryCapacityKwh,
        rangeKm = rangeKm,
        status = status,
        lastMaintenanceDate = lastMaintenanceDate,
        createdBy = createdBy
    )
}

fun VehModel.toEntity() = VehEntity(
    recordId = if (recordId.isNotEmpty()) recordId else id,
    id = id,
    name = name,
    firstName = firstName,
    lastName = lastName,
    phone = phone,
    email = email,
    address = address,
    plateNumber = plateNumber,
    model = model,
    batteryCapacityKwh = batteryCapacityKwh,
    rangeKm = rangeKm,
    status = status,
    lastMaintenanceDate = lastMaintenanceDate,
    createdBy = createdBy
)
