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
        //dbUtil.setUpDatabase()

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
        val products = dbUtil.fetchProducts();
        for(product in products) {
            Log.e("tag", product.toString())
        }

    }
}