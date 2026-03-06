
package com.example.meds.db.dao

import DatabaseHelper
import android.content.ContentValues
import android.content.Context
import android.util.Patterns

import com.example.meds.model.User

class UserDao(private val context: Context) {
    private val db = DatabaseHelper(context).writableDatabase
    private val dbHelper = DatabaseHelper(context)

    fun register(fullName: String,email:String, username:String, password:String,phone: String): Result<Unit> {
        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) return Result.failure(IllegalArgumentException("Invalid email"))
        if (username.isBlank() || password.length < 4) return Result.failure(IllegalArgumentException("Username or password too short"))
        val cv = ContentValues().apply {
            put("fullName", fullName);put("email", email); put("username", username); put("password", password);  put("phone", phone)
        }
        return try {
            db.insertOrThrow("users", null, cv)
            Result.success(Unit)
        } catch (e: Exception) { Result.failure(e) }
    }


    fun login(username: String, password: String): Result<User> {
        val db = dbHelper.readableDatabase

        val cursor = db.rawQuery(
            "SELECT * FROM users WHERE username=? AND password=?",
            arrayOf(username, password)
        )

        return if (cursor.moveToFirst()) {
            val user = User(
                id = cursor.getLong(cursor.getColumnIndexOrThrow("id")),

                email = cursor.getString(cursor.getColumnIndexOrThrow("email")),
                username = cursor.getString(cursor.getColumnIndexOrThrow("username")),
                password = cursor.getString(cursor.getColumnIndexOrThrow("password")),
                 phone = cursor.getString(cursor.getColumnIndexOrThrow("phone")),
                fullName = cursor.getString(cursor.getColumnIndexOrThrow("fullName")),


            )
            cursor.close()
            Result.success(user)
        } else {
            cursor.close()
            Result.failure(Exception("Invalid username or password"))
        }
    }
    fun getUserByUsername(username: String): User? {
        val dbHelper = DatabaseHelper(context)
        val db = dbHelper.readableDatabase
        val cursor = db.rawQuery("SELECT * FROM users WHERE username=?", arrayOf(username))
        var user: User? = null
        if (cursor.moveToFirst()) {

            val id = cursor.getLong(cursor.getColumnIndexOrThrow("id"))
            val fullName = cursor.getString(cursor.getColumnIndexOrThrow("fullName"))
            val email = cursor.getString(cursor.getColumnIndexOrThrow("email"))
            val uname = cursor.getString(cursor.getColumnIndexOrThrow("username"))
            val pass = cursor.getString(cursor.getColumnIndexOrThrow("password"))
            val phone = cursor.getString(cursor.getColumnIndexOrThrow("phone"))

            user = User(
                id = id,
                fullName = fullName,
                email = email,
                username = uname,
                password = pass,
                phone = phone)
        }
        cursor.close()
        db.close()
        return user
    }

}
