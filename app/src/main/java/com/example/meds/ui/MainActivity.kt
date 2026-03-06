package com.example.meds.ui

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import com.example.meds.R

class MainActivity :AppCompatActivity(){
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activiy_main)

        val Adminbtn = findViewById<Button>(R.id.adminbtn)
        val Custbtn = findViewById<Button>(R.id.custbtn)

        Adminbtn.setOnClickListener{
            intent = Intent(this,AdminLogin::class.java)
            startActivity(intent)
        }
        Custbtn.setOnClickListener{
            intent = Intent(this,LoginActivity::class.java)
            startActivity(intent)
        }
    }

}