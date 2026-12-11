package cr.ac.utn.examenI.data.remote

data class PriorityDto(val id: Int = 0, val name: String = "")

data class NotifCatalogDto(
    val priorities: List<PriorityDto>? = null
)
