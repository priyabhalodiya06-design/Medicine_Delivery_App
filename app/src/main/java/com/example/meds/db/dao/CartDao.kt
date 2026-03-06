
package com.example.meds.db.dao

import DatabaseHelper
import android.content.ContentValues
import android.content.Context

import com.example.meds.model.CartItem

class CartDao(ctx: Context) {
    private val db = DatabaseHelper(ctx).writableDatabase

    fun addOrInc(medicineId: Long, name: String, qty: Int, price: Double) {
        db.rawQuery("SELECT id,quantity FROM cart WHERE medicineId=?", arrayOf(medicineId.toString())).use { c ->
            if (c.moveToFirst()) {
                val id = c.getLong(0); val curQ = c.getInt(1)
                val cv = ContentValues().apply { put("quantity", curQ + qty) }
                db.update("cart", cv, "id=?", arrayOf(id.toString()))
            } else {
                val cv = ContentValues().apply {
                    put("medicineId", medicineId); put("name", name); put("quantity", qty); put("price", price)
                }
                db.insert("cart", null, cv)
            }
        }
    }

    fun setQty(medicineId: Long, qty: Int) {
        val q = qty.coerceAtLeast(1)
        val cv = ContentValues().apply { put("quantity", q) }
        db.update("cart", cv, "medicineId=?", arrayOf(medicineId.toString()))
    }

    fun remove(medicineId: Long) {
        db.delete("cart", "medicineId=?", arrayOf(medicineId.toString()))
    }

    fun clear() { db.delete("cart", null, null) }

    fun items(): List<CartItem> {
        val list = mutableListOf<CartItem>()
        db.rawQuery("SELECT id,medicineId,name,quantity,price FROM cart", null).use { c ->
            while (c.moveToNext()) {
                list.add(
                    CartItem(
                        id = c.getLong(0),
                        medicineId = c.getLong(1),
                        name = c.getString(2),
                        quantity = c.getInt(3),
                        price = c.getDouble(4)
                    )
                )
            }
        }
        return list
    }

    fun total(): Double {
        db.rawQuery("SELECT SUM(quantity*price) FROM cart", null).use { c ->
            return if (c.moveToFirst()) c.getDouble(0) else 0.0
        }
    }

    fun count(): Int {
        db.rawQuery("SELECT SUM(quantity) FROM cart", null).use { c ->
            return if (c.moveToFirst()) c.getInt(0) else 0
        }
    }
}
