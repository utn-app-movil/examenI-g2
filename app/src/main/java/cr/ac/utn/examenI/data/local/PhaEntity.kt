package cr.ac.utn.examenI.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import cr.ac.utn.examenI.domain.model.PhaModel

@Entity(tableName = "tbl_pharmacy_sales")
data class PhaEntity(
    @PrimaryKey val recordId: String,
    val id: String,
    val name: String,
    val firstName: String,
    val lastName: String,
    val phone: Int,
    val email: String,
    val address: String,
    val medicineCode: String,
    val medicineName: String,
    val quantity: Int,
    val unitPrice: Double,
    val totalPrice: Double,
    val saleDateTime: String,
    val createdBy: String
) {
    fun toDomain() = PhaModel(
        recordId = recordId,
        id = id,
        name = name,
        firstName = firstName,
        lastName = lastName,
        phone = phone,
        email = email,
        address = address,
        medicineCode = medicineCode,
        medicineName = medicineName,
        quantity = quantity,
        unitPrice = unitPrice,
        totalPrice = totalPrice,
        saleDateTime = saleDateTime,
        createdBy = createdBy
    )
}

fun PhaModel.toEntity() = PhaEntity(
    recordId = if (recordId.isNotEmpty()) recordId else id,
    id = id,
    name = name,
    firstName = firstName,
    lastName = lastName,
    phone = phone,
    email = email,
    address = address,
    medicineCode = medicineCode,
    medicineName = medicineName,
    quantity = quantity,
    unitPrice = unitPrice,
    totalPrice = totalPrice,
    saleDateTime = saleDateTime,
    createdBy = createdBy
)
