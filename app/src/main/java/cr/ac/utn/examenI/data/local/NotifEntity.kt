package cr.ac.utn.examenI.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import cr.ac.utn.examenI.domain.model.NotifModel

@Entity(tableName = "tbl_notifications")
data class NotifEntity(
    @PrimaryKey val recordId: String,
    val id: String,
    val name: String,
    val firstName: String,
    val lastName: String,
    val phone: Int,
    val email: String,
    val address: String,
    val title: String,
    val message: String,
    val channel: String,
    val priority: String,
    val read: Boolean,
    val sentDateTime: String,
    val createdBy: String
) {
    fun toDomain() = NotifModel(
        recordId = recordId,
        id = id,
        name = name,
        firstName = firstName,
        lastName = lastName,
        phone = phone,
        email = email,
        address = address,
        title = title,
        message = message,
        channel = channel,
        priority = priority,
        read = read,
        sentDateTime = sentDateTime,
        createdBy = createdBy
    )
}

fun NotifModel.toEntity() = NotifEntity(
    recordId = if (recordId.isNotEmpty()) recordId else id,
    id = id,
    name = name,
    firstName = firstName,
    lastName = lastName,
    phone = phone,
    email = email,
    address = address,
    title = title,
    message = message,
    channel = channel,
    priority = priority,
    read = read,
    sentDateTime = sentDateTime,
    createdBy = createdBy
)
