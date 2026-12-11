package cr.ac.utn.examenI.data.remote

data class TargetCompanyDto(val id: String = "", val name: String = "")

data class ProdCatalogDto(
    val targetCompanies: List<TargetCompanyDto>? = null
)
