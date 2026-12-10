package cr.ac.utn.examenI.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import cr.ac.utn.examenI.domain.model.TrainModel

@Entity(tableName = "tbl_training")
data class TrainEntity(
    @PrimaryKey val recordId: String,
    val id: String,
    val name: String,
    val firstName: String,
    val lastName: String,
    val phone: Int,
    val email: String,
    val address: String,
    val courseName: String,
    val instructor: String,
    val hours: Int,
    val grade: Double,
    val status: String,
    val completionDate: String,
    val createdBy: String
) {
    fun toDomain() = TrainModel(
        recordId = recordId,
        id = id,
        name = name,
        firstName = firstName,
        lastName = lastName,
        phone = phone,
        email = email,
        address = address,
        courseName = courseName,
        instructor = instructor,
        hours = hours,
        grade = grade,
        status = status,
        completionDate = completionDate,
        createdBy = createdBy
    )
}

fun TrainModel.toEntity() = TrainEntity(
    recordId = if (recordId.isNotEmpty()) recordId else id,
    id = id,
    name = name,
    firstName = firstName,
    lastName = lastName,
    phone = phone,
    email = email,
    address = address,
    courseName = courseName,
    instructor = instructor,
    hours = hours,
    grade = grade,
    status = status,
    completionDate = completionDate,
    createdBy = createdBy
)
