package com.aavidsoft.sqlitedemo1

data class Product(
    val id : Int,
    var name : String,
    var price : Double,
    var quantity : Int,
    var createdAt : String?,
    var categoryId : Int = -1,
    var categoryTitle : String? = null
) {
    companion object {
        val COLUMN_PRICE = "price"
        val COLUMN_QUANTITY = "quantity"

        val TABLE_PRODUCTS = "products"
    }
}


data class PostProduct(
    var name : String,
    var price : Double,
    var quantity : Int,
    var categoryId : Int = -1
)