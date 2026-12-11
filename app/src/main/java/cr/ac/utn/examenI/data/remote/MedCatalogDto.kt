package cr.ac.utn.examenI.data.remote

data class DrugDto(val id: String = "", val name: String = "")

data class MedCatalogDto(
    val drugs: List<DrugDto>? = null
)
