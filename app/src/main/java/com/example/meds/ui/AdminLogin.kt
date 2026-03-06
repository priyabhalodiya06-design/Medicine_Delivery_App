package com.example.meds.ui

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import com.example.meds.R


class AdminLogin : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.admin_login_activity)

        val pass = "admin123"
        val passEditText = findViewById<EditText>(R.id.adminPass)
        val Submit = findViewById<Button>(R.id.Submit)

        Submit.setOnClickListener{
            if(passEditText.text.toString() == pass){
                intent = Intent(this, AdminDashboardActivity::class.java)
                startActivity(intent)
                finish()
            }
            else{
                passEditText.error = "Wrong Password"
            }
        }

    }
}
