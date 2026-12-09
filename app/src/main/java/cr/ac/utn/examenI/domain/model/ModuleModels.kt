package cr.ac.utn.examenI.domain.model

// 1. App (Appointments)
data class AppModel(
    val recordId: String = "",
    override val id: String = "",
    override val name: String = "",
    override val firstName: String = "",
    override val lastName: String = "",
    override val phone: Int = 0,
    override val email: String = "",
    override val address: String = "",
    val doctorName: String = "",
    val specialty: String = "",
    val appointmentDateTime: String = "",
    val createdBy: String = ""
) : Person(id, name, firstName, lastName, phone, email, address) {
    override val fullName: String
        get() = "$name $firstName $lastName - Doctor: $doctorName ($specialty)".trim()
}

// 2. Bid (Subastas)
data class BidModel(
    val recordId: String = "",
    override val id: String = "",
    override val name: String = "",
    override val firstName: String = "",
    override val lastName: String = "",
    override val phone: Int = 0,
    override val email: String = "",
    override val address: String = "",
    val articleCode: String = "",
    val description: String = "",
    val bidAmount: Double = 0.0,
    val awarded: Boolean = false,
    val bidDateTime: String = "",
    val createdBy: String = ""
) : Person(id, name, firstName, lastName, phone, email, address) {
    override val fullName: String
        get() = "$name $firstName $lastName - Art: $articleCode (\$$bidAmount)".trim()
}

// 3. Cli (Clientes)
data class CliModel(
    val recordId: String = "",
    override val id: String = "",
    override val name: String = "",
    override val firstName: String = "",
    override val lastName: String = "",
    override val phone: Int = 0,
    override val email: String = "",
    override val address: String = "",
    val companyName: String = "",
    val corporateId: String = "",
    val province: String = "",
    val canton: String = "",
    val district: String = "",
    val services: String = "",
    val createdBy: String = ""
) : Person(id, name, firstName, lastName, phone, email, address) {
    override val fullName: String
        get() = if (companyName.isNotEmpty()) "$companyName ($name $firstName)" else "$name $firstName $lastName"
}

// 4. Dash (Dashboard)
data class DashModel(
    val recordId: String = "",
    override val id: String = "",
    override val name: String = "",
    override val firstName: String = "",
    override val lastName: String = "",
    override val phone: Int = 0,
    override val email: String = "",
    override val address: String = "",
    val contributionsTotal: Double = 0.0,
    val month: Int = 1,
    val year: Int = 2025,
    val createdBy: String = ""
) : Person(id, name, firstName, lastName, phone, email, address) {
    override val fullName: String
        get() = "$name $firstName $lastName - Total: \$$contributionsTotal ($month/$year)".trim()
}

// 5. Ens (Insurance Policies)
data class EnsModel(
    val recordId: String = "",
    override val id: String = "",
    override val name: String = "",
    override val firstName: String = "",
    override val lastName: String = "",
    override val phone: Int = 0,
    override val email: String = "",
    override val address: String = "",
    val policyNum: String = "",
    val company: String = "",
    val insuranceType: String = "",
    val premium: Double = 0.0,
    val startDate: String = "",
    val expirationDate: String = "",
    val createdBy: String = ""
) : Person(id, name, firstName, lastName, phone, email, address) {
    override val fullName: String
        get() = "$name $firstName $lastName - Póliza: $policyNum ($company)".trim()
}

// 6. Eve (Events)
data class EveModel(
    val recordId: String = "",
    override val id: String = "",
    override val name: String = "",
    override val firstName: String = "",
    override val lastName: String = "",
    override val phone: Int = 0,
    override val email: String = "",
    override val address: String = "",
    val institution: String = "",
    val venue: String = "",
    val seatNumber: String = "",
    val eventType: String = "",
    val eventDateTime: String = "",
    val province: String = "",
    val canton: String = "",
    val district: String = "",
    val createdBy: String = ""
) : Person(id, name, firstName, lastName, phone, email, address) {
    override val fullName: String
        get() = "$name $firstName $lastName - Evento: $eventType ($venue)".trim()
}

// 7. Exch (Exchanges)
data class ExchModel(
    val recordId: String = "",
    override val id: String = "",
    override val name: String = "",
    override val firstName: String = "",
    override val lastName: String = "",
    override val phone: Int = 0,
    override val email: String = "",
    override val address: String = "",
    val exchangeRate: Double = 0.0,
    val amountToExchange: Double = 0.0,
    val currencyType: String = "",
    val bank: String = "",
    val totalAmountToPay: Double = 0.0,
    val exchangeDateTime: String = "",
    val createdBy: String = ""
) : Person(id, name, firstName, lastName, phone, email, address) {
    override val fullName: String
        get() = "$name $firstName $lastName - Cambio: $currencyType \$$amountToExchange".trim()
}

// 8. Fli (Flights)
data class FliModel(
    val recordId: String = "",
    override val id: String = "",
    override val name: String = "",
    override val firstName: String = "",
    override val lastName: String = "",
    override val phone: Int = 0,
    override val email: String = "",
    override val address: String = "",
    val originCountry: String = "",
    val destCountry: String = "",
    val flightNumber: String = "",
    val flightDateTime: String = "",
    val createdBy: String = ""
) : Person(id, name, firstName, lastName, phone, email, address) {
    override val fullName: String
        get() = "$name $firstName $lastName - Vuelo: $flightNumber ($originCountry -> $destCountry)".trim()
}

// 9. Inv (Inventory)
data class InvModel(
    val recordId: String = "",
    override val id: String = "",
    override val name: String = "",
    override val firstName: String = "",
    override val lastName: String = "",
    override val phone: Int = 0,
    override val email: String = "",
    override val address: String = "",
    val productCode: String = "",
    val productName: String = "",
    val quantity: Int = 0,
    val supplier: String = "",
    val unitCost: Double = 0.0,
    val entryDateTime: String = "",
    val createdBy: String = ""
) : Person(id, name, firstName, lastName, phone, email, address) {
    override val fullName: String
        get() = "$productName ($productCode) - Cant: $quantity ($supplier)".trim()
}

// 10. Lib (Books)
data class LibModel(
    val recordId: String = "",
    override val id: String = "",
    override val name: String = "",
    override val firstName: String = "",
    override val lastName: String = "",
    override val phone: Int = 0,
    override val email: String = "",
    override val address: String = "",
    val reservedBooks: String = "",
    val branch: String = "",
    val reservationDateTime: String = "",
    val returnDateTime: String = "",
    val createdBy: String = ""
) : Person(id, name, firstName, lastName, phone, email, address) {
    override val fullName: String
        get() = "$name $firstName $lastName - Libros: $reservedBooks ($branch)".trim()
}

// 11. Lic (Driver Licenses)
data class LicModel(
    val recordId: String = "",
    override val id: String = "",
    override val name: String = "",
    override val firstName: String = "",
    override val lastName: String = "",
    override val phone: Int = 0,
    override val email: String = "",
    override val address: String = "",
    val licenseTypes: String = "",
    val issueDate: String = "",
    val expirationDate: String = "",
    val points: Int = 0,
    val active: Boolean = true,
    val createdBy: String = ""
) : Person(id, name, firstName, lastName, phone, email, address) {
    override val fullName: String
        get() = "$name $firstName $lastName - Licencias: $licenseTypes".trim()
}

// 12. Mark (Marketing)
data class MarkModel(
    val recordId: String = "",
    override val id: String = "",
    override val name: String = "",
    override val firstName: String = "",
    override val lastName: String = "",
    override val phone: Int = 0,
    override val email: String = "",
    override val address: String = "",
    val campaignName: String = "",
    val targetAudience: String = "",
    val budget: Double = 0.0,
    val channel: String = "",
    val startDate: String = "",
    val endDate: String = "",
    val createdBy: String = ""
) : Person(id, name, firstName, lastName, phone, email, address) {
    override val fullName: String
        get() = "$campaignName - Canal: $channel (\$$budget)".trim()
}

// 13. Med (Medications)
data class MedModel(
    val recordId: String = "",
    override val id: String = "",
    override val name: String = "",
    override val firstName: String = "",
    override val lastName: String = "",
    override val phone: Int = 0,
    override val email: String = "",
    override val address: String = "",
    val doctor: String = "",
    val medications: String = "",
    val instructions: String = "",
    val prescriptionDate: String = "",
    val createdBy: String = ""
) : Person(id, name, firstName, lastName, phone, email, address) {
    override val fullName: String
        get() = "$name $firstName $lastName - Meds: $medications ($doctor)".trim()
}

// 14. Notif (Notifications)
data class NotifModel(
    val recordId: String = "",
    override val id: String = "",
    override val name: String = "",
    override val firstName: String = "",
    override val lastName: String = "",
    override val phone: Int = 0,
    override val email: String = "",
    override val address: String = "",
    val title: String = "",
    val message: String = "",
    val channel: String = "",
    val priority: String = "",
    val read: Boolean = false,
    val sentDateTime: String = "",
    val createdBy: String = ""
) : Person(id, name, firstName, lastName, phone, email, address) {
    override val fullName: String
        get() = "[$priority] $title - $name $firstName".trim()
}

// 15. Pay (Payroll)
data class PayModel(
    val recordId: String = "",
    override val id: String = "",
    override val name: String = "",
    override val firstName: String = "",
    override val lastName: String = "",
    override val phone: Int = 0,
    override val email: String = "",
    override val address: String = "",
    val baseSalary: Double = 0.0,
    val overtimeHours: Double = 0.0,
    val deductions: Double = 0.0,
    val netSalary: Double = 0.0,
    val payPeriod: String = "",
    val createdBy: String = ""
) : Person(id, name, firstName, lastName, phone, email, address) {
    override val fullName: String
        get() = "$name $firstName $lastName - Neto: \$$netSalary ($payPeriod)".trim()
}

// 16. Payen (Insurance Payments)
data class PayenModel(
    val recordId: String = "",
    override val id: String = "",
    override val name: String = "",
    override val firstName: String = "",
    override val lastName: String = "",
    override val phone: Int = 0,
    override val email: String = "",
    override val address: String = "",
    val policyNumber: String = "",
    val amountPaid: Double = 0.0,
    val paymentMethod: String = "",
    val referenceNum: String = "",
    val paymentDate: String = "",
    val createdBy: String = ""
) : Person(id, name, firstName, lastName, phone, email, address) {
    override val fullName: String
        get() = "$name $firstName $lastName - Pago Póliza $policyNumber: \$$amountPaid".trim()
}

// 17. Pha (Pharmacy Sales)
data class PhaModel(
    val recordId: String = "",
    override val id: String = "",
    override val name: String = "",
    override val firstName: String = "",
    override val lastName: String = "",
    override val phone: Int = 0,
    override val email: String = "",
    override val address: String = "",
    val medicineCode: String = "",
    val medicineName: String = "",
    val quantity: Int = 0,
    val unitPrice: Double = 0.0,
    val totalPrice: Double = 0.0,
    val saleDateTime: String = "",
    val createdBy: String = ""
) : Person(id, name, firstName, lastName, phone, email, address) {
    override val fullName: String
        get() = "$medicineName ($quantity uds) - Total: \$$totalPrice".trim()
}

// 18. Prod (Product Orders)
data class ProdModel(
    val recordId: String = "",
    override val id: String = "",
    override val name: String = "",
    override val firstName: String = "",
    override val lastName: String = "",
    override val phone: Int = 0,
    override val email: String = "",
    override val address: String = "",
    val orderNumber: String = "",
    val productName: String = "",
    val category: String = "",
    val quantity: Int = 0,
    val totalAmount: Double = 0.0,
    val status: String = "",
    val orderDate: String = "",
    val createdBy: String = ""
) : Person(id, name, firstName, lastName, phone, email, address) {
    override val fullName: String
        get() = "Orden #$orderNumber - $productName (\$$totalAmount)".trim()
}

// 19. Recru (Recruitment)
data class RecruModel(
    val recordId: String = "",
    override val id: String = "",
    override val name: String = "",
    override val firstName: String = "",
    override val lastName: String = "",
    override val phone: Int = 0,
    override val email: String = "",
    override val address: String = "",
    val positionApplied: String = "",
    val yearsExperience: Int = 0,
    val degree: String = "",
    val status: String = "",
    val interviewDate: String = "",
    val createdBy: String = ""
) : Person(id, name, firstName, lastName, phone, email, address) {
    override val fullName: String
        get() = "$name $firstName $lastName - Posición: $positionApplied ($status)".trim()
}

// 20. Recy (Recycling)
data class RecyModel(
    val recordId: String = "",
    override val id: String = "",
    override val name: String = "",
    override val firstName: String = "",
    override val lastName: String = "",
    override val phone: Int = 0,
    override val email: String = "",
    override val address: String = "",
    val materialType: String = "",
    val weightKg: Double = 0.0,
    val pricePerKg: Double = 0.0,
    val totalPaid: Double = 0.0,
    val recycleDate: String = "",
    val createdBy: String = ""
) : Person(id, name, firstName, lastName, phone, email, address) {
    override val fullName: String
        get() = "$materialType (${weightKg}kg) - Pago: \$$totalPaid".trim()
}

// 21. Rent (Rentals)
data class RentModel(
    val recordId: String = "",
    override val id: String = "",
    override val name: String = "",
    override val firstName: String = "",
    override val lastName: String = "",
    override val phone: Int = 0,
    override val email: String = "",
    override val address: String = "",
    val propertyAddress: String = "",
    val province: String = "",
    val canton: String = "",
    val district: String = "",
    val monthlyRent: Double = 0.0,
    val deposit: Double = 0.0,
    val contractMonths: Int = 0,
    val startDate: String = "",
    val createdBy: String = ""
) : Person(id, name, firstName, lastName, phone, email, address) {
    override val fullName: String
        get() = "$name $firstName $lastName - Alquiler: \$$monthlyRent/mes ($province)".trim()
}

// 22. Ship (Shipping)
data class ShipModel(
    val recordId: String = "",
    override val id: String = "",
    override val name: String = "",
    override val firstName: String = "",
    override val lastName: String = "",
    override val phone: Int = 0,
    override val email: String = "",
    override val address: String = "",
    val trackingNumber: String = "",
    val province: String = "",
    val canton: String = "",
    val district: String = "",
    val weightKg: Double = 0.0,
    val shippingCost: Double = 0.0,
    val status: String = "",
    val estimatedDelivery: String = "",
    val createdBy: String = ""
) : Person(id, name, firstName, lastName, phone, email, address) {
    override val fullName: String
        get() = "Envío #$trackingNumber - $status ($province)".trim()
}

// 23. Sin (Sinpe Movil)
data class SinModel(
    val recordId: String = "",
    override val id: String = "",
    override val name: String = "",
    override val firstName: String = "",
    override val lastName: String = "",
    override val phone: Int = 0,
    override val email: String = "",
    override val address: String = "",
    val targetPhone: Int = 0,
    val amount: Double = 0.0,
    val description: String = "",
    val bankSource: String = "",
    val transactionDate: String = "",
    val createdBy: String = ""
) : Person(id, name, firstName, lastName, phone, email, address) {
    override val fullName: String
        get() = "Sinpe a $targetPhone: \$$amount ($description)".trim()
}

// 24. Train (Training)
data class TrainModel(
    val recordId: String = "",
    override val id: String = "",
    override val name: String = "",
    override val firstName: String = "",
    override val lastName: String = "",
    override val phone: Int = 0,
    override val email: String = "",
    override val address: String = "",
    val courseName: String = "",
    val instructor: String = "",
    val hours: Int = 0,
    val grade: Double = 0.0,
    val status: String = "",
    val completionDate: String = "",
    val createdBy: String = ""
) : Person(id, name, firstName, lastName, phone, email, address) {
    override val fullName: String
        get() = "$name $firstName - Curso: $courseName ($status)".trim()
}

// 25. Vac (Vaccines)
data class VacModel(
    val recordId: String = "",
    override val id: String = "",
    override val name: String = "",
    override val firstName: String = "",
    override val lastName: String = "",
    override val phone: Int = 0,
    override val email: String = "",
    override val address: String = "",
    val vaccineName: String = "",
    val doseNumber: Int = 1,
    val manufacturer: String = "",
    val batchNumber: String = "",
    val nextDoseDate: String = "",
    val applicationDate: String = "",
    val createdBy: String = ""
) : Person(id, name, firstName, lastName, phone, email, address) {
    override val fullName: String
        get() = "$name $firstName - Vacuna: $vaccineName (Dosis #$doseNumber)".trim()
}

// 26. Veh (Electric Vehicles)
data class VehModel(
    val recordId: String = "",
    override val id: String = "",
    override val name: String = "",
    override val firstName: String = "",
    override val lastName: String = "",
    override val phone: Int = 0,
    override val email: String = "",
    override val address: String = "",
    val plateNumber: String = "",
    val model: String = "",
    val batteryCapacityKwh: Double = 0.0,
    val rangeKm: Int = 0,
    val status: String = "",
    val lastMaintenanceDate: String = "",
    val createdBy: String = ""
) : Person(id, name, firstName, lastName, phone, email, address) {
    override val fullName: String
        get() = "Placa: $plateNumber - Modelo: $model ($status)".trim()
}

// 27. Wat (Water Meter)
data class WatModel(
    val recordId: String = "",
    override val id: String = "",
    override val name: String = "",
    override val firstName: String = "",
    override val lastName: String = "",
    override val phone: Int = 0,
    override val email: String = "",
    override val address: String = "",
    val meterNumber: String = "",
    val province: String = "",
    val canton: String = "",
    val district: String = "",
    val previousReading: Double = 0.0,
    val currentReading: Double = 0.0,
    val consumptionM3: Double = 0.0,
    val totalAmount: Double = 0.0,
    val readingDate: String = "",
    val createdBy: String = ""
) : Person(id, name, firstName, lastName, phone, email, address) {
    override val fullName: String
        get() = "Medidor #$meterNumber - Consumo: ${consumptionM3}m³ (\$$totalAmount)".trim()
}
