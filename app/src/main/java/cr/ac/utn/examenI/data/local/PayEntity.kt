package cr.ac.utn.examenI.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import cr.ac.utn.examenI.domain.model.PayModel

@Entity(tableName = "tbl_payroll")
data class PayEntity(
    @PrimaryKey val recordId: String,
    val id: String,
    val name: String,
    val firstName: String,
    val lastName: String,
    val phone: Int,
    val email: String,
    val address: String,
    val baseSalary: Double,
    val overtimeHours: Double,
    val deductions: Double,
    val netSalary: Double,
    val payPeriod: String,
    val createdBy: String
) {
    fun toDomain() = PayModel(
        recordId = recordId,
        id = id,
        name = name,
        firstName = firstName,
        lastName = lastName,
        phone = phone,
        email = email,
        address = address,
        baseSalary = baseSalary,
        overtimeHours = overtimeHours,
        deductions = deductions,
        netSalary = netSalary,
        payPeriod = payPeriod,
        createdBy = createdBy
    )
}

fun PayModel.toEntity() = PayEntity(
    recordId = if (recordId.isNotEmpty()) recordId else id,
    id = id,
    name = name,
    firstName = firstName,
    lastName = lastName,
    phone = phone,
    email = email,
    address = address,
    baseSalary = baseSalary,
    overtimeHours = overtimeHours,
    deductions = deductions,
    netSalary = netSalary,
    payPeriod = payPeriod,
    createdBy = createdBy
)
