package cr.ac.utn.examenI.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import cr.ac.utn.examenI.domain.model.*

// 1. App
@Entity(tableName = "tbl_appointments")
data class AppEntity(
    @PrimaryKey val recordId: String,
    val id: String,
    val name: String,
    val firstName: String,
    val lastName: String,
    val phone: Int,
    val email: String,
    val address: String,
    val doctorName: String,
    val specialty: String,
    val appointmentDateTime: String,
    val createdBy: String
) {
    fun toDomain() = AppModel(
        recordId = recordId,
        id = id,
        name = name,
        firstName = firstName,
        lastName = lastName,
        phone = phone,
        email = email,
        address = address,
        doctorName = doctorName,
        specialty = specialty,
        appointmentDateTime = appointmentDateTime,
        createdBy = createdBy
    )
}
fun AppModel.toEntity() = AppEntity(
    recordId = if (recordId.isNotEmpty()) recordId else id,
    id = id,
    name = name,
    firstName = firstName,
    lastName = lastName,
    phone = phone,
    email = email,
    address = address,
    doctorName = doctorName,
    specialty = specialty,
    appointmentDateTime = appointmentDateTime,
    createdBy = createdBy
)

// 2. Bid
@Entity(tableName = "tbl_bids")
data class BidEntity(
    @PrimaryKey val recordId: String,
    val id: String,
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
    val bidDateTime: String,
    val createdBy: String
) {
    fun toDomain() = BidModel(
        recordId = recordId,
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
        bidDateTime = bidDateTime,
        createdBy = createdBy
    )
}
fun BidModel.toEntity() = BidEntity(
    recordId = if (recordId.isNotEmpty()) recordId else id,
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
    bidDateTime = bidDateTime,
    createdBy = createdBy
)

// 3. Cli
@Entity(tableName = "tbl_clients")
data class CliEntity(
    @PrimaryKey val recordId: String,
    val id: String,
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
    val services: String,
    val createdBy: String
) {
    fun toDomain() = CliModel(
        recordId = recordId,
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
        services = services,
        createdBy = createdBy
    )
}
fun CliModel.toEntity() = CliEntity(
    recordId = if (recordId.isNotEmpty()) recordId else id,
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
    services = services,
    createdBy = createdBy
)

// 4. Dash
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

// 5. Ens
@Entity(tableName = "tbl_insurance_policies")
data class EnsEntity(
    @PrimaryKey val recordId: String,
    val id: String,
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
    val expirationDate: String,
    val createdBy: String
) {
    fun toDomain() = EnsModel(
        recordId = recordId,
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
        expirationDate = expirationDate,
        createdBy = createdBy
    )
}
fun EnsModel.toEntity() = EnsEntity(
    recordId = if (recordId.isNotEmpty()) recordId else id,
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
    expirationDate = expirationDate,
    createdBy = createdBy
)

// 6. Eve
@Entity(tableName = "tbl_events")
data class EveEntity(
    @PrimaryKey val recordId: String,
    val id: String,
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
    val eventDateTime: String,
    val province: String,
    val canton: String,
    val district: String,
    val createdBy: String
) {
    fun toDomain() = EveModel(
        recordId = recordId,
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
        eventDateTime = eventDateTime,
        province = province,
        canton = canton,
        district = district,
        createdBy = createdBy
    )
}
fun EveModel.toEntity() = EveEntity(
    recordId = if (recordId.isNotEmpty()) recordId else id,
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
    eventDateTime = eventDateTime,
    province = province,
    canton = canton,
    district = district,
    createdBy = createdBy
)

// 7. Exch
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

// 8. Fli
@Entity(tableName = "tbl_flights")
data class FliEntity(
    @PrimaryKey val recordId: String,
    val id: String,
    val name: String,
    val firstName: String,
    val lastName: String,
    val phone: Int,
    val email: String,
    val address: String,
    val originCountry: String,
    val destCountry: String,
    val flightNumber: String,
    val flightDateTime: String,
    val createdBy: String
) {
    fun toDomain() = FliModel(
        recordId = recordId,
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
        flightDateTime = flightDateTime,
        createdBy = createdBy
    )
}
fun FliModel.toEntity() = FliEntity(
    recordId = if (recordId.isNotEmpty()) recordId else id,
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
    flightDateTime = flightDateTime,
    createdBy = createdBy
)

// 9. Inv
@Entity(tableName = "tbl_inventory")
data class InvEntity(
    @PrimaryKey val recordId: String,
    val id: String,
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
    val entryDateTime: String,
    val createdBy: String
) {
    fun toDomain() = InvModel(
        recordId = recordId,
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
        entryDateTime = entryDateTime,
        createdBy = createdBy
    )
}
fun InvModel.toEntity() = InvEntity(
    recordId = if (recordId.isNotEmpty()) recordId else id,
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
    entryDateTime = entryDateTime,
    createdBy = createdBy
)

// 10. Lib
@Entity(tableName = "tbl_books")
data class LibEntity(
    @PrimaryKey val recordId: String,
    val id: String,
    val name: String,
    val firstName: String,
    val lastName: String,
    val phone: Int,
    val email: String,
    val address: String,
    val reservedBooks: String,
    val branch: String,
    val reservationDateTime: String,
    val returnDateTime: String,
    val createdBy: String
) {
    fun toDomain() = LibModel(
        recordId = recordId,
        id = id,
        name = name,
        firstName = firstName,
        lastName = lastName,
        phone = phone,
        email = email,
        address = address,
        reservedBooks = reservedBooks,
        branch = branch,
        reservationDateTime = reservationDateTime,
        returnDateTime = returnDateTime,
        createdBy = createdBy
    )
}
fun LibModel.toEntity() = LibEntity(
    recordId = if (recordId.isNotEmpty()) recordId else id,
    id = id,
    name = name,
    firstName = firstName,
    lastName = lastName,
    phone = phone,
    email = email,
    address = address,
    reservedBooks = reservedBooks,
    branch = branch,
    reservationDateTime = reservationDateTime,
    returnDateTime = returnDateTime,
    createdBy = createdBy
)

// 11. Lic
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

// 12. Mark
@Entity(tableName = "tbl_marketing")
data class MarkEntity(
    @PrimaryKey val recordId: String,
    val id: String,
    val name: String,
    val firstName: String,
    val lastName: String,
    val phone: Int,
    val email: String,
    val address: String,
    val campaignName: String,
    val targetAudience: String,
    val budget: Double,
    val channel: String,
    val startDate: String,
    val endDate: String,
    val createdBy: String
) {
    fun toDomain() = MarkModel(
        recordId = recordId,
        id = id,
        name = name,
        firstName = firstName,
        lastName = lastName,
        phone = phone,
        email = email,
        address = address,
        campaignName = campaignName,
        targetAudience = targetAudience,
        budget = budget,
        channel = channel,
        startDate = startDate,
        endDate = endDate,
        createdBy = createdBy
    )
}
fun MarkModel.toEntity() = MarkEntity(
    recordId = if (recordId.isNotEmpty()) recordId else id,
    id = id,
    name = name,
    firstName = firstName,
    lastName = lastName,
    phone = phone,
    email = email,
    address = address,
    campaignName = campaignName,
    targetAudience = targetAudience,
    budget = budget,
    channel = channel,
    startDate = startDate,
    endDate = endDate,
    createdBy = createdBy
)

// 13. Med
@Entity(tableName = "tbl_medications")
data class MedEntity(
    @PrimaryKey val recordId: String,
    val id: String,
    val name: String,
    val firstName: String,
    val lastName: String,
    val phone: Int,
    val email: String,
    val address: String,
    val doctor: String,
    val medications: String,
    val instructions: String,
    val prescriptionDate: String,
    val createdBy: String
) {
    fun toDomain() = MedModel(
        recordId = recordId,
        id = id,
        name = name,
        firstName = firstName,
        lastName = lastName,
        phone = phone,
        email = email,
        address = address,
        doctor = doctor,
        medications = medications,
        instructions = instructions,
        prescriptionDate = prescriptionDate,
        createdBy = createdBy
    )
}
fun MedModel.toEntity() = MedEntity(
    recordId = if (recordId.isNotEmpty()) recordId else id,
    id = id,
    name = name,
    firstName = firstName,
    lastName = lastName,
    phone = phone,
    email = email,
    address = address,
    doctor = doctor,
    medications = medications,
    instructions = instructions,
    prescriptionDate = prescriptionDate,
    createdBy = createdBy
)

// 14. Notif
@Entity(tableName = "tbl_notifications")
data class NotifEntity(
    @PrimaryKey val recordId: String,
    val id: String,
    val name: String,
    val firstName: String,
    val lastName: String,
    val phone: Int,
    val email: String,
    val address: String,
    val title: String,
    val message: String,
    val channel: String,
    val priority: String,
    val read: Boolean,
    val sentDateTime: String,
    val createdBy: String
) {
    fun toDomain() = NotifModel(
        recordId = recordId,
        id = id,
        name = name,
        firstName = firstName,
        lastName = lastName,
        phone = phone,
        email = email,
        address = address,
        title = title,
        message = message,
        channel = channel,
        priority = priority,
        read = read,
        sentDateTime = sentDateTime,
        createdBy = createdBy
    )
}
fun NotifModel.toEntity() = NotifEntity(
    recordId = if (recordId.isNotEmpty()) recordId else id,
    id = id,
    name = name,
    firstName = firstName,
    lastName = lastName,
    phone = phone,
    email = email,
    address = address,
    title = title,
    message = message,
    channel = channel,
    priority = priority,
    read = read,
    sentDateTime = sentDateTime,
    createdBy = createdBy
)

// 15. Pay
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

// 16. Payen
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

// 17. Pha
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

// 18. Prod
@Entity(tableName = "tbl_product_orders")
data class ProdEntity(
    @PrimaryKey val recordId: String,
    val id: String,
    val name: String,
    val firstName: String,
    val lastName: String,
    val phone: Int,
    val email: String,
    val address: String,
    val orderNumber: String,
    val productName: String,
    val category: String,
    val quantity: Int,
    val totalAmount: Double,
    val status: String,
    val orderDate: String,
    val createdBy: String
) {
    fun toDomain() = ProdModel(
        recordId = recordId,
        id = id,
        name = name,
        firstName = firstName,
        lastName = lastName,
        phone = phone,
        email = email,
        address = address,
        orderNumber = orderNumber,
        productName = productName,
        category = category,
        quantity = quantity,
        totalAmount = totalAmount,
        status = status,
        orderDate = orderDate,
        createdBy = createdBy
    )
}
fun ProdModel.toEntity() = ProdEntity(
    recordId = if (recordId.isNotEmpty()) recordId else id,
    id = id,
    name = name,
    firstName = firstName,
    lastName = lastName,
    phone = phone,
    email = email,
    address = address,
    orderNumber = orderNumber,
    productName = productName,
    category = category,
    quantity = quantity,
    totalAmount = totalAmount,
    status = status,
    orderDate = orderDate,
    createdBy = createdBy
)

// 19. Recru
@Entity(tableName = "tbl_recruitment")
data class RecruEntity(
    @PrimaryKey val recordId: String,
    val id: String,
    val name: String,
    val firstName: String,
    val lastName: String,
    val phone: Int,
    val email: String,
    val address: String,
    val positionApplied: String,
    val yearsExperience: Int,
    val degree: String,
    val status: String,
    val interviewDate: String,
    val createdBy: String
) {
    fun toDomain() = RecruModel(
        recordId = recordId,
        id = id,
        name = name,
        firstName = firstName,
        lastName = lastName,
        phone = phone,
        email = email,
        address = address,
        positionApplied = positionApplied,
        yearsExperience = yearsExperience,
        degree = degree,
        status = status,
        interviewDate = interviewDate,
        createdBy = createdBy
    )
}
fun RecruModel.toEntity() = RecruEntity(
    recordId = if (recordId.isNotEmpty()) recordId else id,
    id = id,
    name = name,
    firstName = firstName,
    lastName = lastName,
    phone = phone,
    email = email,
    address = address,
    positionApplied = positionApplied,
    yearsExperience = yearsExperience,
    degree = degree,
    status = status,
    interviewDate = interviewDate,
    createdBy = createdBy
)

// 20. Recy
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

// 21. Rent
@Entity(tableName = "tbl_rentals")
data class RentEntity(
    @PrimaryKey val recordId: String,
    val id: String,
    val name: String,
    val firstName: String,
    val lastName: String,
    val phone: Int,
    val email: String,
    val address: String,
    val propertyAddress: String,
    val province: String,
    val canton: String,
    val district: String,
    val monthlyRent: Double,
    val deposit: Double,
    val contractMonths: Int,
    val startDate: String,
    val createdBy: String
) {
    fun toDomain() = RentModel(
        recordId = recordId,
        id = id,
        name = name,
        firstName = firstName,
        lastName = lastName,
        phone = phone,
        email = email,
        address = address,
        propertyAddress = propertyAddress,
        province = province,
        canton = canton,
        district = district,
        monthlyRent = monthlyRent,
        deposit = deposit,
        contractMonths = contractMonths,
        startDate = startDate,
        createdBy = createdBy
    )
}
fun RentModel.toEntity() = RentEntity(
    recordId = if (recordId.isNotEmpty()) recordId else id,
    id = id,
    name = name,
    firstName = firstName,
    lastName = lastName,
    phone = phone,
    email = email,
    address = address,
    propertyAddress = propertyAddress,
    province = province,
    canton = canton,
    district = district,
    monthlyRent = monthlyRent,
    deposit = deposit,
    contractMonths = contractMonths,
    startDate = startDate,
    createdBy = createdBy
)

// 22. Ship
@Entity(tableName = "tbl_shipping")
data class ShipEntity(
    @PrimaryKey val recordId: String,
    val id: String,
    val name: String,
    val firstName: String,
    val lastName: String,
    val phone: Int,
    val email: String,
    val address: String,
    val trackingNumber: String,
    val province: String,
    val canton: String,
    val district: String,
    val weightKg: Double,
    val shippingCost: Double,
    val status: String,
    val estimatedDelivery: String,
    val createdBy: String
) {
    fun toDomain() = ShipModel(
        recordId = recordId,
        id = id,
        name = name,
        firstName = firstName,
        lastName = lastName,
        phone = phone,
        email = email,
        address = address,
        trackingNumber = trackingNumber,
        province = province,
        canton = canton,
        district = district,
        weightKg = weightKg,
        shippingCost = shippingCost,
        status = status,
        estimatedDelivery = estimatedDelivery,
        createdBy = createdBy
    )
}
fun ShipModel.toEntity() = ShipEntity(
    recordId = if (recordId.isNotEmpty()) recordId else id,
    id = id,
    name = name,
    firstName = firstName,
    lastName = lastName,
    phone = phone,
    email = email,
    address = address,
    trackingNumber = trackingNumber,
    province = province,
    canton = canton,
    district = district,
    weightKg = weightKg,
    shippingCost = shippingCost,
    status = status,
    estimatedDelivery = estimatedDelivery,
    createdBy = createdBy
)

// 23. Sin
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

// 24. Train
@Entity(tableName = "tbl_training")
data class TrainEntity(
    @PrimaryKey val recordId: String,
    val id: String,
    val name: String,
    val firstName: String,
    val lastName: String,
    val phone: Int,
    val email: String,
    val address: String,
    val courseName: String,
    val instructor: String,
    val hours: Int,
    val grade: Double,
    val status: String,
    val completionDate: String,
    val createdBy: String
) {
    fun toDomain() = TrainModel(
        recordId = recordId,
        id = id,
        name = name,
        firstName = firstName,
        lastName = lastName,
        phone = phone,
        email = email,
        address = address,
        courseName = courseName,
        instructor = instructor,
        hours = hours,
        grade = grade,
        status = status,
        completionDate = completionDate,
        createdBy = createdBy
    )
}
fun TrainModel.toEntity() = TrainEntity(
    recordId = if (recordId.isNotEmpty()) recordId else id,
    id = id,
    name = name,
    firstName = firstName,
    lastName = lastName,
    phone = phone,
    email = email,
    address = address,
    courseName = courseName,
    instructor = instructor,
    hours = hours,
    grade = grade,
    status = status,
    completionDate = completionDate,
    createdBy = createdBy
)

// 25. Vac
@Entity(tableName = "tbl_vaccines")
data class VacEntity(
    @PrimaryKey val recordId: String,
    val id: String,
    val name: String,
    val firstName: String,
    val lastName: String,
    val phone: Int,
    val email: String,
    val address: String,
    val vaccineName: String,
    val doseNumber: Int,
    val manufacturer: String,
    val batchNumber: String,
    val nextDoseDate: String,
    val applicationDate: String,
    val createdBy: String
) {
    fun toDomain() = VacModel(
        recordId = recordId,
        id = id,
        name = name,
        firstName = firstName,
        lastName = lastName,
        phone = phone,
        email = email,
        address = address,
        vaccineName = vaccineName,
        doseNumber = doseNumber,
        manufacturer = manufacturer,
        batchNumber = batchNumber,
        nextDoseDate = nextDoseDate,
        applicationDate = applicationDate,
        createdBy = createdBy
    )
}
fun VacModel.toEntity() = VacEntity(
    recordId = if (recordId.isNotEmpty()) recordId else id,
    id = id,
    name = name,
    firstName = firstName,
    lastName = lastName,
    phone = phone,
    email = email,
    address = address,
    vaccineName = vaccineName,
    doseNumber = doseNumber,
    manufacturer = manufacturer,
    batchNumber = batchNumber,
    nextDoseDate = nextDoseDate,
    applicationDate = applicationDate,
    createdBy = createdBy
)

// 26. Veh
@Entity(tableName = "tbl_vehicles")
data class VehEntity(
    @PrimaryKey val recordId: String,
    val id: String,
    val name: String,
    val firstName: String,
    val lastName: String,
    val phone: Int,
    val email: String,
    val address: String,
    val plateNumber: String,
    val model: String,
    val batteryCapacityKwh: Double,
    val rangeKm: Int,
    val status: String,
    val lastMaintenanceDate: String,
    val createdBy: String
) {
    fun toDomain() = VehModel(
        recordId = recordId,
        id = id,
        name = name,
        firstName = firstName,
        lastName = lastName,
        phone = phone,
        email = email,
        address = address,
        plateNumber = plateNumber,
        model = model,
        batteryCapacityKwh = batteryCapacityKwh,
        rangeKm = rangeKm,
        status = status,
        lastMaintenanceDate = lastMaintenanceDate,
        createdBy = createdBy
    )
}
fun VehModel.toEntity() = VehEntity(
    recordId = if (recordId.isNotEmpty()) recordId else id,
    id = id,
    name = name,
    firstName = firstName,
    lastName = lastName,
    phone = phone,
    email = email,
    address = address,
    plateNumber = plateNumber,
    model = model,
    batteryCapacityKwh = batteryCapacityKwh,
    rangeKm = rangeKm,
    status = status,
    lastMaintenanceDate = lastMaintenanceDate,
    createdBy = createdBy
)

// 27. Wat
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
