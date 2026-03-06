
package com.example.meds.model

enum class CategoryType(val title: String) {
    ALL("all"),
    PAINKILLER("Painkiller"),
    COLD("Cold"),
    FLU_RELIEF("Flu & Relief"),
    SKINCARE("Skincare"),
    ALLERGY("Allergy"),
    VITAMINS("Vitamins");


    companion object {
        fun fromTitle(t: String): CategoryType? = values().firstOrNull { it.title == t }
    }
}

data class Medicine(
    val id: Long = 0,
    val name: String,
    val description: String,
    val price: Double,
    val imageKey: String,
    val category: CategoryType
)

data class CartItem(
    val id: Long = 0,
    val medicineId: Long,
    val name: String,
    var quantity: Int,
    val price: Double
) {
    fun lineTotal(): Double = quantity * price
}

data class User(
    val id: Long = 0,
    val fullName: String="",
    val email: String,
    val username: String,
    val password: String,
    val phone: String=""
)
data class Order(
    val id: Int,
    val medicineName: String,

    val quantity: Int,
    val totalPrice: Double,
    val customerName: String,
    val customerPhone: String
)
data class Customer(
    val id: Int,
    val name: String,
    val address: String,
    val phone: String
)


