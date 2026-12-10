package cr.ac.utn.examenI.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import cr.ac.utn.examenI.domain.model.RecruModel

@Entity(tableName = "tbl_recruitment")
data class RecruEntity(
    @PrimaryKey val recordId: String,
    val id: String,
    val name: String,
    val firstName: String,
    val lastName: String,
    val phone: Int,
    val email: String,
    val address: String,
    val positionApplied: String,
    val yearsExperience: Int,
    val degree: String,
    val status: String,
    val interviewDate: String,
    val createdBy: String
) {
    fun toDomain() = RecruModel(
        recordId = recordId,
        id = id,
        name = name,
        firstName = firstName,
        lastName = lastName,
        phone = phone,
        email = email,
        address = address,
        positionApplied = positionApplied,
        yearsExperience = yearsExperience,
        degree = degree,
        status = status,
        interviewDate = interviewDate,
        createdBy = createdBy
    )
}

fun RecruModel.toEntity() = RecruEntity(
    recordId = if (recordId.isNotEmpty()) recordId else id,
    id = id,
    name = name,
    firstName = firstName,
    lastName = lastName,
    phone = phone,
    email = email,
    address = address,
    positionApplied = positionApplied,
    yearsExperience = yearsExperience,
    degree = degree,
    status = status,
    interviewDate = interviewDate,
    createdBy = createdBy
)
