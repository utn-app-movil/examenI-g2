package cr.ac.utn.examenI.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import cr.ac.utn.examenI.domain.model.LicModel

@Entity(tableName = "tbl_licenses")
data class LicEntity(
    @PrimaryKey val recordId: String,
    val id: String,
    val name: String,
    val firstName: String,
    val lastName: String,
    val phone: Int,
    val email: String,
    val address: String,
    val licenseTypes: String,
    val issueDate: String,
    val expirationDate: String,
    val points: Int,
    val active: Boolean,
    val createdBy: String
) {
    fun toDomain() = LicModel(
        recordId = recordId,
        id = id,
        name = name,
        firstName = firstName,
        lastName = lastName,
        phone = phone,
        email = email,
        address = address,
        licenseTypes = licenseTypes,
        issueDate = issueDate,
        expirationDate = expirationDate,
        points = points,
        active = active,
        createdBy = createdBy
    )
}

fun LicModel.toEntity() = LicEntity(
    recordId = if (recordId.isNotEmpty()) recordId else id,
    id = id,
    name = name,
    firstName = firstName,
    lastName = lastName,
    phone = phone,
    email = email,
    address = address,
    licenseTypes = licenseTypes,
    issueDate = issueDate,
    expirationDate = expirationDate,
    points = points,
    active = active,
    createdBy = createdBy
)
