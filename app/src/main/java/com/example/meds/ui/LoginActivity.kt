
package com.example.meds.ui

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.meds.databinding.ActivityLoginBinding
import com.example.meds.db.dao.UserDao

class LoginActivity : AppCompatActivity() {
    private lateinit var b: ActivityLoginBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        b = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(b.root)

        b.btnLogin.setOnClickListener {
            val u = b.etUsername.text.toString().trim()
            val p = b.etPassword.text.toString()
            val dao = UserDao(this)
            dao.login(u, p)
                .onSuccess { user ->
                    val intent = Intent(this, HomeActivity::class.java)
                    intent.putExtra("id", user.id)
                    intent.putExtra("username", user.username)
                    intent.putExtra("email", user.email)
                    intent.putExtra("phone", user.phone)
                    intent.putExtra("fullName", user.fullName)
                    startActivity(intent)
                    finish()
                }
                .onFailure {
                    Toast.makeText(this, it.message, Toast.LENGTH_SHORT).show()
                }




        }
        b.tvGoRegister.setOnClickListener {
            startActivity(Intent(this, RegisterActivity::class.java))
        }
    }
}

