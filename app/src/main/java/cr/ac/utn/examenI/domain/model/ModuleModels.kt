package cr.ac.utn.examenI.domain.model

data class AppModel(
    override val id: String = "",
    override val name: String = "",
    override val firstName: String = "",
    override val lastName: String = "",
    override val phone: Int = 0,
    override val email: String = "",
    override val address: String = "",
    val doctorName: String = "",
    val specialty: String = "",
    val appointmentDateTime: String = ""
) : Person(id, name, firstName, lastName, phone, email, address) {
    override val fullName: String
        get() = "$name $firstName $lastName - Doctor: $doctorName ($specialty)".trim()
}

data class BidModel(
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
    val bidDateTime: String = ""
) : Person(id, name, firstName, lastName, phone, email, address) {
    override val fullName: String
        get() = "$name $firstName $lastName - Art: $articleCode (\$$bidAmount)".trim()
}

data class CliModel(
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
    val services: String = ""
) : Person(id, name, firstName, lastName, phone, email, address) {
    override val fullName: String
        get() = if (companyName.isNotEmpty()) "$companyName ($name $firstName)" else "$name $firstName $lastName"
}

data class DashModel(
    override val id: String = "",
    override val name: String = "",
    override val firstName: String = "",
    override val lastName: String = "",
    override val phone: Int = 0,
    override val email: String = "",
    override val address: String = "",
    val contributionsTotal: Double = 0.0,
    val month: Int = 1,
    val year: Int = 2025
) : Person(id, name, firstName, lastName, phone, email, address) {
    override val fullName: String
        get() = "$name $firstName $lastName - Total: \$$contributionsTotal ($month/$year)".trim()
}

data class EnsModel(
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
    val expirationDate: String = ""
) : Person(id, name, firstName, lastName, phone, email, address) {
    override val fullName: String
        get() = "$name $firstName $lastName - Póliza: $policyNum ($company)".trim()
}

data class EveModel(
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
    val eventDateTime: String = ""
) : Person(id, name, firstName, lastName, phone, email, address) {
    override val fullName: String
        get() = "$name $firstName $lastName - Evento: $eventType ($venue)".trim()
}

data class ExchModel(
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
    val exchangeDateTime: String = ""
) : Person(id, name, firstName, lastName, phone, email, address) {
    override val fullName: String
        get() = "$name $firstName $lastName - Cambio: $currencyType \$$amountToExchange".trim()
}

data class FliModel(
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
    val flightDateTime: String = ""
) : Person(id, name, firstName, lastName, phone, email, address) {
    override val fullName: String
        get() = "$name $firstName $lastName - Vuelo: $flightNumber ($originCountry -> $destCountry)".trim()
}

data class InvModel(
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
    val entryDateTime: String = ""
) : Person(id, name, firstName, lastName, phone, email, address) {
    override val fullName: String
        get() = "$productName ($productCode) - Cant: $quantity ($supplier)".trim()
}
