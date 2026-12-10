package cr.ac.utn.examenI.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import cr.ac.utn.examenI.domain.model.RecyModel

@Entity(tableName = "tbl_recycling")
data class RecyEntity(
    @PrimaryKey val recordId: String,
    val id: String,
    val name: String,
    val firstName: String,
    val lastName: String,
    val phone: Int,
    val email: String,
    val address: String,
    val materialType: String,
    val weightKg: Double,
    val pricePerKg: Double,
    val totalPaid: Double,
    val recycleDate: String,
    val createdBy: String
) {
    fun toDomain() = RecyModel(
        recordId = recordId,
        id = id,
        name = name,
        firstName = firstName,
        lastName = lastName,
        phone = phone,
        email = email,
        address = address,
        materialType = materialType,
        weightKg = weightKg,
        pricePerKg = pricePerKg,
        totalPaid = totalPaid,
        recycleDate = recycleDate,
        createdBy = createdBy
    )
}

fun RecyModel.toEntity() = RecyEntity(
    recordId = if (recordId.isNotEmpty()) recordId else id,
    id = id,
    name = name,
    firstName = firstName,
    lastName = lastName,
    phone = phone,
    email = email,
    address = address,
    materialType = materialType,
    weightKg = weightKg,
    pricePerKg = pricePerKg,
    totalPaid = totalPaid,
    recycleDate = recycleDate,
    createdBy = createdBy
)
