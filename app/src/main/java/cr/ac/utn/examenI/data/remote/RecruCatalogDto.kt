package cr.ac.utn.examenI.data.remote

data class VacancyDto(val id: String = "", val name: String = "", val requiredDegree: String = "")
data class AcademicDegreeDto(val id: String = "", val name: String = "", val level: Int = 0)

data class RecruCatalogDto(
    val vacancies: List<VacancyDto>? = null,
    val academicDegrees: List<AcademicDegreeDto>? = null
)
