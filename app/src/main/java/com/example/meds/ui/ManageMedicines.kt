package com.example.meds.ui

import DatabaseHelper
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.meds.R
import com.example.meds.model.CategoryType


class ManageMedicines : AppCompatActivity(){
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.acivity_manage_medicines)



                val etName = findViewById<EditText>(R.id.etMedicineName)
                val etPrice = findViewById<EditText>(R.id.etMedicinePrice)
                val descet = findViewById<EditText>(R.id.etMedicineDesc)
                val spinnerCategory = findViewById<Spinner>(R.id.spinnerCategory)
                val btnAdd = findViewById<Button>(R.id.btnAddMedicine)

                val categories = arrayOf(
                    "Painkiller",
                    "Antibiotic",
                    "Cold",
                    "Flu",
                    "Skincare",
                    "Allergy",
                    "Vitamins"
                )

                val adapter = ArrayAdapter(
                    this,
                    android.R.layout.simple_spinner_item,
                    categories
                )
                adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
                spinnerCategory.adapter = adapter


                btnAdd.setOnClickListener {
                    val name = etName.text.toString()
                    val desc = descet.text.toString()
                    val price = etPrice.text.toString().toDoubleOrNull() ?: 0.0
                    val category = spinnerCategory.selectedItem.toString()

                    if (name.isEmpty() || price == 0.0) {
                        Toast.makeText(this, "Please enter valid details", Toast.LENGTH_SHORT).show()
                    } else {
                        val db = DatabaseHelper(this)
                        db.addMedicine(name, desc, "default.png", category, price)
                        Toast.makeText(this, "Medicine Added!", Toast.LENGTH_SHORT).show()
                        etName.text.clear()
                        descet.text.clear()
                        etPrice.text.clear()
                    }
                }
            }
        }


