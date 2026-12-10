package cr.ac.utn.examenI.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import cr.ac.utn.examenI.domain.model.AppModel

@Entity(tableName = "tbl_appointments")
data class AppEntity(
    @PrimaryKey val recordId: String,
    val id: String,
    val name: String,
    val firstName: String,
    val lastName: String,
    val phone: Int,
    val email: String,
    val address: String,
    val doctorName: String,
    val specialty: String,
    val appointmentDateTime: String,
    val createdBy: String
) {
    fun toDomain() = AppModel(
        recordId = recordId,
        id = id,
        name = name,
        firstName = firstName,
        lastName = lastName,
        phone = phone,
        email = email,
        address = address,
        doctorName = doctorName,
        specialty = specialty,
        appointmentDateTime = appointmentDateTime,
        createdBy = createdBy
    )
}

fun AppModel.toEntity() = AppEntity(
    recordId = if (recordId.isNotEmpty()) recordId else id,
    id = id,
    name = name,
    firstName = firstName,
    lastName = lastName,
    phone = phone,
    email = email,
    address = address,
    doctorName = doctorName,
    specialty = specialty,
    appointmentDateTime = appointmentDateTime,
    createdBy = createdBy
)
