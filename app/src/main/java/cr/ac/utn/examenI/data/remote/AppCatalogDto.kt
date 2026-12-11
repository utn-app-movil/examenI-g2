package cr.ac.utn.examenI.data.remote

data class SpecialtyDto(val id: String = "", val name: String = "")
data class DoctorDto(val id: String = "", val name: String = "", val specialtyId: String = "", val specialty: String = "")

data class AppCatalogDto(
    val specialties: List<SpecialtyDto>? = null,
    val doctors: List<DoctorDto>? = null
)
