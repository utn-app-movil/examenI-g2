package cr.ac.utn.examenI.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import cr.ac.utn.examenI.domain.model.SinModel

@Entity(tableName = "tbl_sinpe")
data class SinEntity(
    @PrimaryKey val recordId: String,
    val id: String,
    val name: String,
    val firstName: String,
    val lastName: String,
    val phone: Int,
    val email: String,
    val address: String,
    val targetPhone: Int,
    val amount: Double,
    val description: String,
    val bankSource: String,
    val transactionDate: String,
    val createdBy: String
) {
    fun toDomain() = SinModel(
        recordId = recordId,
        id = id,
        name = name,
        firstName = firstName,
        lastName = lastName,
        phone = phone,
        email = email,
        address = address,
        targetPhone = targetPhone,
        amount = amount,
        description = description,
        bankSource = bankSource,
        transactionDate = transactionDate,
        createdBy = createdBy
    )
}

fun SinModel.toEntity() = SinEntity(
    recordId = if (recordId.isNotEmpty()) recordId else id,
    id = id,
    name = name,
    firstName = firstName,
    lastName = lastName,
    phone = phone,
    email = email,
    address = address,
    targetPhone = targetPhone,
    amount = amount,
    description = description,
    bankSource = bankSource,
    transactionDate = transactionDate,
    createdBy = createdBy
)
