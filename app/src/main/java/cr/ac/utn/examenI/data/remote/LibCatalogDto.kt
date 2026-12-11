package cr.ac.utn.examenI.data.remote

data class BranchDto(val id: String = "", val name: String = "", val maxLoanDays: Int = 0)

data class LibCatalogDto(
    val branches: List<BranchDto>? = null
)
