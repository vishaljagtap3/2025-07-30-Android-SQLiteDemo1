package com.aavidsoft.sqlitedemo1

data class Product(
    val id : Int,
    var name : String,
    var price : Double,
    var quantity : Int,
    var createdAt : String?
)