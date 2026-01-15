package com.example.shopapplic

data class Product(
    val id: String,
    val name: String,
    val price: Double,
    val description: String
)

object ProductRepository {
    private val products = listOf(
        Product("1", "Смартфон X", 29999.0, "Флагманский смартфон с 120Гц дисплеем"),
        Product("2", "Беспроводные наушники", 5999.0, "Шумоподавление и 24ч автономии"),
        Product("3", "Умные часы", 12999.0, "Пульсометр и GPS-трекер"),
        Product("4", "Планшет Pro", 45999.0, "10-дюймовый дисплей и стилус в комплекте"),
        Product("5", "Портативная колонка", 3499.0, "Водонепроницаемый корпус и 15Вт мощности")
    )

    fun getProducts() = products
    fun getProductById(id: String) = products.find { it.id == id }
}