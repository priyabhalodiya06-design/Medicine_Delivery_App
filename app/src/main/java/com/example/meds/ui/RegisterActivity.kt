
package com.example.meds.ui

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.meds.databinding.ActivityRegisterBinding
import com.example.meds.db.dao.UserDao

class RegisterActivity : AppCompatActivity() {
    private lateinit var b: ActivityRegisterBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        b = ActivityRegisterBinding.inflate(layoutInflater)
        setContentView(b.root)

        b.btnRegister.setOnClickListener {
            val dao = UserDao(this)
            dao.register(
            b.etFullName.text.toString().trim(),
                b.etEmail.text.toString().trim(),
                b.etUsername.text.toString().trim(),
                b.etPassword.text.toString(),
               b.etPhone.text.toString().trim()


            ).onSuccess {
                Toast.makeText(this, "Registered! Please login.", Toast.LENGTH_SHORT).show()
                finish()
            }.onFailure { Toast.makeText(this, it.message, Toast.LENGTH_SHORT).show() }
        }
    }
}                                                                               
