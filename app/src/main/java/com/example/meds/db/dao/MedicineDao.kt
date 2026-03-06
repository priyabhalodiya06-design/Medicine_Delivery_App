
package com.example.meds.db.dao

import DatabaseHelper
import android.content.Context

import com.example.meds.model.CategoryType
import com.example.meds.model.Medicine

class MedicineDao(ctx: Context) {
    private val db = DatabaseHelper(ctx).readableDatabase

    fun byCategory(category: CategoryType): List<Medicine> {
        val list = mutableListOf<Medicine>()
        db.rawQuery("SELECT id,name,description,price,imageKey,category FROM medicines WHERE category=?", arrayOf(category.title)).use { c ->
            while (c.moveToNext()) {
                list.add(
                    Medicine(
                        id = c.getLong(0),
                        name = c.getString(1),
                        description = c.getString(2),
                        price = c.getDouble(3),
                        imageKey = c.getString(4),
                        category = CategoryType.fromTitle(c.getString(5)) ?: CategoryType.PAINKILLER
                    )
                )
            }
        }
        return list
    }

    fun findById(id: Long): Medicine? {
        db.rawQuery("SELECT id,name,description,price,imageKey,category FROM medicines WHERE id=?", arrayOf(id.toString())).use { c ->
            if (c.moveToFirst()) {
                return Medicine(
                    id = c.getLong(0),
                    name = c.getString(1),
                    description = c.getString(2),
                    price = c.getDouble(3),
                    imageKey = c.getString(4),
                    category = CategoryType.fromTitle(c.getString(5)) ?: CategoryType.PAINKILLER
                )
            }
        }
        return null
    }
}
