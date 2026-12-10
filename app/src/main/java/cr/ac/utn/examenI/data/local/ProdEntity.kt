package cr.ac.utn.examenI.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import cr.ac.utn.examenI.domain.model.ProdModel

@Entity(tableName = "tbl_product_orders")
data class ProdEntity(
    @PrimaryKey val recordId: String,
    val id: String,
    val name: String,
    val firstName: String,
    val lastName: String,
    val phone: Int,
    val email: String,
    val address: String,
    val orderNumber: String,
    val productName: String,
    val category: String,
    val quantity: Int,
    val totalAmount: Double,
    val status: String,
    val orderDate: String,
    val createdBy: String
) {
    fun toDomain() = ProdModel(
        recordId = recordId,
        id = id,
        name = name,
        firstName = firstName,
        lastName = lastName,
        phone = phone,
        email = email,
        address = address,
        orderNumber = orderNumber,
        productName = productName,
        category = category,
        quantity = quantity,
        totalAmount = totalAmount,
        status = status,
        orderDate = orderDate,
        createdBy = createdBy
    )
}

fun ProdModel.toEntity() = ProdEntity(
    recordId = if (recordId.isNotEmpty()) recordId else id,
    id = id,
    name = name,
    firstName = firstName,
    lastName = lastName,
    phone = phone,
    email = email,
    address = address,
    orderNumber = orderNumber,
    productName = productName,
    category = category,
    quantity = quantity,
    totalAmount = totalAmount,
    status = status,
    orderDate = orderDate,
    createdBy = createdBy
)
