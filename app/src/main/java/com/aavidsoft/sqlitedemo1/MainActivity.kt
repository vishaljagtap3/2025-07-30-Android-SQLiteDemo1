package com.aavidsoft.sqlitedemo1

import android.os.Bundle
import android.util.Log
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    private lateinit var dbUtil: DBUtil

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        dbUtil = DBUtil(this)
        try {
            dbUtil.setUpDatabase()
        }
        catch (e : Exception) {
        }

        /*
        var isAdded = dbUtil.addProduct(
            Product(
                -1,
                "Laptop",
                1200.0,
                12,
                null
            )
        )
        Log.e("tag", "Record: ${isAdded}")

        isAdded = dbUtil.addProduct(
            Product(
                -1,
                "Android Phone",
                190.0,
                10,
                null
            )
        )
        Log.e("tag", "Record: ${isAdded}")
         */
       /* var products = dbUtil.fetchProducts();
        for(product in products) {
            Log.e("tag", product.toString())
        }

        val isUpdated = dbUtil.updateProductPriceAndQuantity(1, 123.34, 88)
        Log.e("tag", "Updated: $isUpdated")

        products = dbUtil.fetchProducts();
        for(product in products) {
            Log.e("tag", product.toString())
        }

        val isDeleted = dbUtil.deleteProduct(1)
        Log.e("tag", "Deleted: $isDeleted")

        products = dbUtil.fetchProducts();
        for(product in products) {
            Log.e("tag", product.toString())
        }*/

       /* dbUtil.addCategory("Laptops") //1
        dbUtil.addCategory("Android Phones") //2
        dbUtil.addCategory("Television") //3

        dbUtil.addProduct(
            PostProduct(
                "Macbook Pro",
                1200.3,
                20,
                1
            )
        )

        dbUtil.addProduct(
            PostProduct(
                "Asus RT",
                1240.2,
                10,
                1
            )
        )

        dbUtil.addProduct(
            PostProduct(
                "One Plus 14",
                880.9,
                30,
                2
            )
        )*/

        val products = dbUtil.fetchProductsNew()
        for(product in products) {
            Log.e("tag", product.toString())
        }


    }
}