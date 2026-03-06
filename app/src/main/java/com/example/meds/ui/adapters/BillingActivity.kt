package com.example.meds.ui

import android.os.Bundle
import android.view.View
import android.widget.RadioButton
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.meds.databinding.ActivityBillBinding

class BillingActivity : AppCompatActivity() {
    private lateinit var b: ActivityBillBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        b = ActivityBillBinding.inflate(layoutInflater)
        setContentView(b.root)

        // Get data from checkout
        val name = intent.getStringExtra("NAME") ?: "N/A"
        val address = intent.getStringExtra("ADDRESS") ?: "N/A"
        val phone = intent.getStringExtra("PHONE") ?: "N/A"
        val total = intent.getDoubleExtra("TOTAL", 0.0)
        val items = intent.getIntExtra("ITEMS", 0)

        b.tvUserDetails.text = "Name: $name\nAddress: $address\nPhone: $phone\nItems: $items\nTotal: ₹%.2f".format(total)

        b.btnConfirm.setOnClickListener {
            val selectedId = b.rgPayment.checkedRadioButtonId
            if (selectedId == -1) {
                Toast.makeText(this, "Select a payment method", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            val method = findViewById<RadioButton>(selectedId).text

            val bill = """
                ====== Final Bill ======
                Name: $name
                Address: $address
                Phone: $phone
                Payment Method: $method

                Items: $items
                Total: ₹%.2f
                ========================
                Thank you for shopping!
            """.trimIndent().format(total)

            b.tvBill.visibility = View.VISIBLE
            b.tvBill.text = bill
        }
    }
}
