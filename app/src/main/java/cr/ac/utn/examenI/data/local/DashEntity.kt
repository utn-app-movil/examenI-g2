package cr.ac.utn.examenI.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import cr.ac.utn.examenI.domain.model.DashModel

@Entity(tableName = "tbl_dashboard")
data class DashEntity(
    @PrimaryKey val recordId: String,
    val id: String,
    val name: String,
    val firstName: String,
    val lastName: String,
    val phone: Int,
    val email: String,
    val address: String,
    val contributionsTotal: Double,
    val month: Int,
    val year: Int,
    val createdBy: String
) {
    fun toDomain() = DashModel(
        recordId = recordId,
        id = id,
        name = name,
        firstName = firstName,
        lastName = lastName,
        phone = phone,
        email = email,
        address = address,
        contributionsTotal = contributionsTotal,
        month = month,
        year = year,
        createdBy = createdBy
    )
}

fun DashModel.toEntity() = DashEntity(
    recordId = if (recordId.isNotEmpty()) recordId else id,
    id = id,
    name = name,
    firstName = firstName,
    lastName = lastName,
    phone = phone,
    email = email,
    address = address,
    contributionsTotal = contributionsTotal,
    month = month,
    year = year,
    createdBy = createdBy
)
