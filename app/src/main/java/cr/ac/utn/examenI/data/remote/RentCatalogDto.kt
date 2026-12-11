package cr.ac.utn.examenI.data.remote

data class PropertyDto(val code: String = "", val name: String = "", val province: String = "", val canton: String = "", val district: String = "", val type: String = "")

data class RentCatalogDto(
    val provinces: List<ProvinceDto>? = null,
    val cantons: List<CantonDto>? = null,
    val districts: List<DistrictDto>? = null,
    val properties: List<PropertyDto>? = null
)
