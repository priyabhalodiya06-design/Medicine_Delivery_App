package com.example.meds.ui

import DatabaseHelper
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.meds.R
import com.example.meds.databinding.ActivityMedicineDetailBinding
import com.example.meds.model.Medicine
import com.example.meds.util.ImageUtils

class MedicineDetailActivity : AppCompatActivity() {
    private lateinit var b: ActivityMedicineDetailBinding
    private lateinit var db: DatabaseHelper
    var quantity = 1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        b = ActivityMedicineDetailBinding.inflate(layoutInflater)
        setContentView(b.root)

        db = DatabaseHelper(this)

        val medicineId = intent.getLongExtra("medicineId", -1)


        if (medicineId == -1L) {
            Toast.makeText(this, "Invalid medicine!", Toast.LENGTH_SHORT).show()
            finish()
            return
        }

        val medicine: Medicine? = db.getMedicineById(medicineId)

        if (medicine == null) {
            Toast.makeText(this, "Medicine not found!", Toast.LENGTH_SHORT).show()
            finish()
            return
        }

        b.tvName.text = medicine.name
        b.tvDesc.text = medicine.description
        b.tvPrice.text = "₹${medicine.price}"

        val resId = ImageUtils.getImageResId(this, medicine.imageKey)
        if (resId != 0) {
            b.imgMedicine.setImageResource(resId)
        } else {
            b.imgMedicine.setImageResource(R.drawable.placeholder)
        }

        b.btnIncrease.setOnClickListener {
            quantity++
            b.tvQuantity.text = quantity.toString()
        }

        b.btnDecrease.setOnClickListener {
            if (quantity > 1) {
                quantity--
                b.tvQuantity.text = quantity.toString()
            }
        }

        b.btnAddToCart.setOnClickListener {
            db.addToCart(medicine, quantity)
            Toast.makeText(this, "Added to cart", Toast.LENGTH_SHORT).show()
        }
    }
}
