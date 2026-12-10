package cr.ac.utn.examenI.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import cr.ac.utn.examenI.domain.model.WatModel

@Entity(tableName = "tbl_water_readings")
data class WatEntity(
    @PrimaryKey val recordId: String,
    val id: String,
    val name: String,
    val firstName: String,
    val lastName: String,
    val phone: Int,
    val email: String,
    val address: String,
    val meterNumber: String,
    val province: String,
    val canton: String,
    val district: String,
    val previousReading: Double,
    val currentReading: Double,
    val consumptionM3: Double,
    val totalAmount: Double,
    val readingDate: String,
    val createdBy: String
) {
    fun toDomain() = WatModel(
        recordId = recordId,
        id = id,
        name = name,
        firstName = firstName,
        lastName = lastName,
        phone = phone,
        email = email,
        address = address,
        meterNumber = meterNumber,
        province = province,
        canton = canton,
        district = district,
        previousReading = previousReading,
        currentReading = currentReading,
        consumptionM3 = consumptionM3,
        totalAmount = totalAmount,
        readingDate = readingDate,
        createdBy = createdBy
    )
}

fun WatModel.toEntity() = WatEntity(
    recordId = if (recordId.isNotEmpty()) recordId else id,
    id = id,
    name = name,
    firstName = firstName,
    lastName = lastName,
    phone = phone,
    email = email,
    address = address,
    meterNumber = meterNumber,
    province = province,
    canton = canton,
    district = district,
    previousReading = previousReading,
    currentReading = currentReading,
    consumptionM3 = consumptionM3,
    totalAmount = totalAmount,
    readingDate = readingDate,
    createdBy = createdBy
)
