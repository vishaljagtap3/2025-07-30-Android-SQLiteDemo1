package com.aavidsoft.sqlitedemo1

import android.app.Activity
import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase

class DBUtil(
    context: Context
) {
    private val db: SQLiteDatabase =
        context.openOrCreateDatabase("db_products", Activity.MODE_PRIVATE, null)

    fun setUpDatabase() {
        db.execSQL(
            "CREATE TABLE products (\n" +
                    "    id INTEGER PRIMARY KEY AUTOINCREMENT,\n" +
                    "    name TEXT NOT NULL,\n" +
                    "    price REAL NOT NULL,\n" +
                    "    quantity INTEGER DEFAULT 0,\n" +
                    "    created_at DATETIME DEFAULT CURRENT_TIMESTAMP\n" +
                    ")"
        )

        db.execSQL(
            "CREATE TABLE customers (\n" +
                    "    id INTEGER PRIMARY KEY AUTOINCREMENT,\n" +
                    "    name TEXT NOT NULL,\n" +
                    "    email TEXT UNIQUE NOT NULL,\n" +
                    "    phone TEXT,\n" +
                    "    created_at DATETIME DEFAULT CURRENT_TIMESTAMP\n" +
                    ");"
        )
    }

    fun addProduct(product: Product): Boolean {
        val values = ContentValues()
        values.put("name", product.name)
        values.put("price", product.price)
        values.put("quantity", product.quantity)

        //db.insert("products", "discount, is_available", values);
        val rowNum = db.insert("products", null, values);
        return rowNum >= 0
    }

    fun fetchProducts(): ArrayList<Product> {
       /* val cursor = db.query(
            "products",
            arrayOf("id", "name", "price", "quantity", "created_at"),
            "price > ? and price < ?",
            arrayOf("100", "200"),
            "category",
            "sum(price) > 4000",
            "id"
        );*/

        val cursor = db.query(
            "products",
            arrayOf("id", "name", "price", "quantity", "created_at"),
            null,
            null,
            null,
            null,
            "price desc"
        );

        //cursor.columnNames

        val products = ArrayList<Product>()
        while (cursor.moveToNext()) {
            products.add(
                Product(
                    cursor.getInt(0),
                    cursor.getString(1),
                    cursor.getDouble(2),
                    cursor.getInt(3),
                    cursor.getString(4)
                )
            );
        }
        cursor.close()
        return products;
    }
}