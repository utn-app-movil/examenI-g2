package cr.ac.utn.examenI.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import cr.ac.utn.examenI.domain.model.PayenModel

@Entity(tableName = "tbl_policy_payments")
data class PayenEntity(
    @PrimaryKey val recordId: String,
    val id: String,
    val name: String,
    val firstName: String,
    val lastName: String,
    val phone: Int,
    val email: String,
    val address: String,
    val policyNumber: String,
    val amountPaid: Double,
    val paymentMethod: String,
    val referenceNum: String,
    val paymentDate: String,
    val createdBy: String
) {
    fun toDomain() = PayenModel(
        recordId = recordId,
        id = id,
        name = name,
        firstName = firstName,
        lastName = lastName,
        phone = phone,
        email = email,
        address = address,
        policyNumber = policyNumber,
        amountPaid = amountPaid,
        paymentMethod = paymentMethod,
        referenceNum = referenceNum,
        paymentDate = paymentDate,
        createdBy = createdBy
    )
}

fun PayenModel.toEntity() = PayenEntity(
    recordId = if (recordId.isNotEmpty()) recordId else id,
    id = id,
    name = name,
    firstName = firstName,
    lastName = lastName,
    phone = phone,
    email = email,
    address = address,
    policyNumber = policyNumber,
    amountPaid = amountPaid,
    paymentMethod = paymentMethod,
    referenceNum = referenceNum,
    paymentDate = paymentDate,
    createdBy = createdBy
)
