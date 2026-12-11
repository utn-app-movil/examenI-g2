package cr.ac.utn.examenI.data.remote

data class BrandDto(val id: String = "", val name: String = "")
data class VehicleTypeDto(val id: String = "", val name: String = "")

data class VehCatalogDto(
    val brands: List<BrandDto>? = null,
    val vehicleTypes: List<VehicleTypeDto>? = null
)
