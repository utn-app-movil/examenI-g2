package cr.ac.utn.examenI.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import cr.ac.utn.examenI.domain.model.VacModel

@Entity(tableName = "tbl_vaccines")
data class VacEntity(
    @PrimaryKey val recordId: String,
    val id: String,
    val name: String,
    val firstName: String,
    val lastName: String,
    val phone: Int,
    val email: String,
    val address: String,
    val vaccineName: String,
    val doseNumber: Int,
    val manufacturer: String,
    val batchNumber: String,
    val nextDoseDate: String,
    val applicationDate: String,
    val createdBy: String
) {
    fun toDomain() = VacModel(
        recordId = recordId,
        id = id,
        name = name,
        firstName = firstName,
        lastName = lastName,
        phone = phone,
        email = email,
        address = address,
        vaccineName = vaccineName,
        doseNumber = doseNumber,
        manufacturer = manufacturer,
        batchNumber = batchNumber,
        nextDoseDate = nextDoseDate,
        applicationDate = applicationDate,
        createdBy = createdBy
    )
}

fun VacModel.toEntity() = VacEntity(
    recordId = if (recordId.isNotEmpty()) recordId else id,
    id = id,
    name = name,
    firstName = firstName,
    lastName = lastName,
    phone = phone,
    email = email,
    address = address,
    vaccineName = vaccineName,
    doseNumber = doseNumber,
    manufacturer = manufacturer,
    batchNumber = batchNumber,
    nextDoseDate = nextDoseDate,
    applicationDate = applicationDate,
    createdBy = createdBy
)
