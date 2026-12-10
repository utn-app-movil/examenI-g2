package cr.ac.utn.examenI.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import cr.ac.utn.examenI.domain.model.ExchModel

@Entity(tableName = "tbl_exchanges")
data class ExchEntity(
    @PrimaryKey val recordId: String,
    val id: String,
    val name: String,
    val firstName: String,
    val lastName: String,
    val phone: Int,
    val email: String,
    val address: String,
    val exchangeRate: Double,
    val amountToExchange: Double,
    val currencyType: String,
    val bank: String,
    val totalAmountToPay: Double,
    val exchangeDateTime: String,
    val createdBy: String
) {
    fun toDomain() = ExchModel(
        recordId = recordId,
        id = id,
        name = name,
        firstName = firstName,
        lastName = lastName,
        phone = phone,
        email = email,
        address = address,
        exchangeRate = exchangeRate,
        amountToExchange = amountToExchange,
        currencyType = currencyType,
        bank = bank,
        totalAmountToPay = totalAmountToPay,
        exchangeDateTime = exchangeDateTime,
        createdBy = createdBy
    )
}

fun ExchModel.toEntity() = ExchEntity(
    recordId = if (recordId.isNotEmpty()) recordId else id,
    id = id,
    name = name,
    firstName = firstName,
    lastName = lastName,
    phone = phone,
    email = email,
    address = address,
    exchangeRate = exchangeRate,
    amountToExchange = amountToExchange,
    currencyType = currencyType,
    bank = bank,
    totalAmountToPay = totalAmountToPay,
    exchangeDateTime = exchangeDateTime,
    createdBy = createdBy
)
