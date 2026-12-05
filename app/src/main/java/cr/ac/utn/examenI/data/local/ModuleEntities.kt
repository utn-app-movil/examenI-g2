package cr.ac.utn.examenI.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import cr.ac.utn.examenI.domain.model.AppModel
import cr.ac.utn.examenI.domain.model.BidModel
import cr.ac.utn.examenI.domain.model.CliModel
import cr.ac.utn.examenI.domain.model.DashModel
import cr.ac.utn.examenI.domain.model.EnsModel
import cr.ac.utn.examenI.domain.model.EveModel
import cr.ac.utn.examenI.domain.model.ExchModel
import cr.ac.utn.examenI.domain.model.FliModel
import cr.ac.utn.examenI.domain.model.InvModel

@Entity(tableName = "tbl_appointments")
data class AppEntity(
    @PrimaryKey val id: String,
    val name: String,
    val firstName: String,
    val lastName: String,
    val phone: Int,
    val email: String,
    val address: String,
    val doctorName: String,
    val specialty: String,
    val appointmentDateTime: String
) {
    fun toDomain() = AppModel(
        id = id,
        name = name,
        firstName = firstName,
        lastName = lastName,
        phone = phone,
        email = email,
        address = address,
        doctorName = doctorName,
        specialty = specialty,
        appointmentDateTime = appointmentDateTime
    )
}

fun AppModel.toEntity() = AppEntity(
    id = id,
    name = name,
    firstName = firstName,
    lastName = lastName,
    phone = phone,
    email = email,
    address = address,
    doctorName = doctorName,
    specialty = specialty,
    appointmentDateTime = appointmentDateTime
)

@Entity(tableName = "tbl_bids")
data class BidEntity(
    @PrimaryKey val id: String,
    val name: String,
    val firstName: String,
    val lastName: String,
    val phone: Int,
    val email: String,
    val address: String,
    val articleCode: String,
    val description: String,
    val bidAmount: Double,
    val awarded: Boolean,
    val bidDateTime: String
) {
    fun toDomain() = BidModel(
        id = id,
        name = name,
        firstName = firstName,
        lastName = lastName,
        phone = phone,
        email = email,
        address = address,
        articleCode = articleCode,
        description = description,
        bidAmount = bidAmount,
        awarded = awarded,
        bidDateTime = bidDateTime
    )
}

fun BidModel.toEntity() = BidEntity(
    id = id,
    name = name,
    firstName = firstName,
    lastName = lastName,
    phone = phone,
    email = email,
    address = address,
    articleCode = articleCode,
    description = description,
    bidAmount = bidAmount,
    awarded = awarded,
    bidDateTime = bidDateTime
)

@Entity(tableName = "tbl_clients")
data class CliEntity(
    @PrimaryKey val id: String,
    val name: String,
    val firstName: String,
    val lastName: String,
    val phone: Int,
    val email: String,
    val address: String,
    val companyName: String,
    val corporateId: String,
    val province: String,
    val canton: String,
    val district: String,
    val services: String
) {
    fun toDomain() = CliModel(
        id = id,
        name = name,
        firstName = firstName,
        lastName = lastName,
        phone = phone,
        email = email,
        address = address,
        companyName = companyName,
        corporateId = corporateId,
        province = province,
        canton = canton,
        district = district,
        services = services
    )
}

fun CliModel.toEntity() = CliEntity(
    id = id,
    name = name,
    firstName = firstName,
    lastName = lastName,
    phone = phone,
    email = email,
    address = address,
    companyName = companyName,
    corporateId = corporateId,
    province = province,
    canton = canton,
    district = district,
    services = services
)

@Entity(tableName = "tbl_dashboard")
data class DashEntity(
    @PrimaryKey val id: String,
    val name: String,
    val firstName: String,
    val lastName: String,
    val phone: Int,
    val email: String,
    val address: String,
    val contributionsTotal: Double,
    val month: Int,
    val year: Int
) {
    fun toDomain() = DashModel(
        id = id,
        name = name,
        firstName = firstName,
        lastName = lastName,
        phone = phone,
        email = email,
        address = address,
        contributionsTotal = contributionsTotal,
        month = month,
        year = year
    )
}

fun DashModel.toEntity() = DashEntity(
    id = id,
    name = name,
    firstName = firstName,
    lastName = lastName,
    phone = phone,
    email = email,
    address = address,
    contributionsTotal = contributionsTotal,
    month = month,
    year = year
)

@Entity(tableName = "tbl_insurance_policies")
data class EnsEntity(
    @PrimaryKey val id: String,
    val name: String,
    val firstName: String,
    val lastName: String,
    val phone: Int,
    val email: String,
    val address: String,
    val policyNum: String,
    val company: String,
    val insuranceType: String,
    val premium: Double,
    val startDate: String,
    val expirationDate: String
) {
    fun toDomain() = EnsModel(
        id = id,
        name = name,
        firstName = firstName,
        lastName = lastName,
        phone = phone,
        email = email,
        address = address,
        policyNum = policyNum,
        company = company,
        insuranceType = insuranceType,
        premium = premium,
        startDate = startDate,
        expirationDate = expirationDate
    )
}

fun EnsModel.toEntity() = EnsEntity(
    id = id,
    name = name,
    firstName = firstName,
    lastName = lastName,
    phone = phone,
    email = email,
    address = address,
    policyNum = policyNum,
    company = company,
    insuranceType = insuranceType,
    premium = premium,
    startDate = startDate,
    expirationDate = expirationDate
)

@Entity(tableName = "tbl_events")
data class EveEntity(
    @PrimaryKey val id: String,
    val name: String,
    val firstName: String,
    val lastName: String,
    val phone: Int,
    val email: String,
    val address: String,
    val institution: String,
    val venue: String,
    val seatNumber: String,
    val eventType: String,
    val eventDateTime: String
) {
    fun toDomain() = EveModel(
        id = id,
        name = name,
        firstName = firstName,
        lastName = lastName,
        phone = phone,
        email = email,
        address = address,
        institution = institution,
        venue = venue,
        seatNumber = seatNumber,
        eventType = eventType,
        eventDateTime = eventDateTime
    )
}

fun EveModel.toEntity() = EveEntity(
    id = id,
    name = name,
    firstName = firstName,
    lastName = lastName,
    phone = phone,
    email = email,
    address = address,
    institution = institution,
    venue = venue,
    seatNumber = seatNumber,
    eventType = eventType,
    eventDateTime = eventDateTime
)

@Entity(tableName = "tbl_exchanges")
data class ExchEntity(
    @PrimaryKey val id: String,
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
    val exchangeDateTime: String
) {
    fun toDomain() = ExchModel(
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
        exchangeDateTime = exchangeDateTime
    )
}

fun ExchModel.toEntity() = ExchEntity(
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
    exchangeDateTime = exchangeDateTime
)

@Entity(tableName = "tbl_flights")
data class FliEntity(
    @PrimaryKey val id: String,
    val name: String,
    val firstName: String,
    val lastName: String,
    val phone: Int,
    val email: String,
    val address: String,
    val originCountry: String,
    val destCountry: String,
    val flightNumber: String,
    val flightDateTime: String
) {
    fun toDomain() = FliModel(
        id = id,
        name = name,
        firstName = firstName,
        lastName = lastName,
        phone = phone,
        email = email,
        address = address,
        originCountry = originCountry,
        destCountry = destCountry,
        flightNumber = flightNumber,
        flightDateTime = flightDateTime
    )
}

fun FliModel.toEntity() = FliEntity(
    id = id,
    name = name,
    firstName = firstName,
    lastName = lastName,
    phone = phone,
    email = email,
    address = address,
    originCountry = originCountry,
    destCountry = destCountry,
    flightNumber = flightNumber,
    flightDateTime = flightDateTime
)

@Entity(tableName = "tbl_inventory")
data class InvEntity(
    @PrimaryKey val id: String,
    val name: String,
    val firstName: String,
    val lastName: String,
    val phone: Int,
    val email: String,
    val address: String,
    val productCode: String,
    val productName: String,
    val quantity: Int,
    val supplier: String,
    val unitCost: Double,
    val entryDateTime: String
) {
    fun toDomain() = InvModel(
        id = id,
        name = name,
        firstName = firstName,
        lastName = lastName,
        phone = phone,
        email = email,
        address = address,
        productCode = productCode,
        productName = productName,
        quantity = quantity,
        supplier = supplier,
        unitCost = unitCost,
        entryDateTime = entryDateTime
    )
}

fun InvModel.toEntity() = InvEntity(
    id = id,
    name = name,
    firstName = firstName,
    lastName = lastName,
    phone = phone,
    email = email,
    address = address,
    productCode = productCode,
    productName = productName,
    quantity = quantity,
    supplier = supplier,
    unitCost = unitCost,
    entryDateTime = entryDateTime
)
