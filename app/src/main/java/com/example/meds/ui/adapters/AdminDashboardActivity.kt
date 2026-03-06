package com.example.meds.ui

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import com.example.meds.R

class AdminDashboardActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.admin_dashboard)

        val btnOrders = findViewById<Button>(R.id.btnOrders)
        val btnMedicines = findViewById<Button>(R.id.btnMedicines)
      //  val btnCustomers = findViewById<Button>(R.id.btnCustomers)

        btnMedicines.setOnClickListener {
            intent = Intent(this, ManageMedicines::class.java)
            startActivity(intent)
        }
        btnOrders.setOnClickListener {
            intent = Intent(this, ManageOrdersActivity::class.java)
            startActivity(intent)
        }
        btnOrders.setOnClickListener {
            intent = Intent(this, ViewCustomersActivity::class.java)
            startActivity(intent)
        }
    }
    }

