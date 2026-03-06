
package com.example.meds.ui

import DatabaseHelper
import android.content.Intent
import android.os.Bundle
import android.widget.RadioButton
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.meds.databinding.ActivityCheckoutBinding
import com.example.meds.db.dao.CartDao
import com.example.meds.ui.adapters.CartAdapter

class CheckoutActivity : AppCompatActivity() {
    private lateinit var b: ActivityCheckoutBinding
    private lateinit var cartDao: CartDao
    private lateinit var db: DatabaseHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        b = ActivityCheckoutBinding.inflate(layoutInflater)
        setContentView(b.root)

        cartDao = CartDao(this)
        db = DatabaseHelper(this)

        b.recycler.layoutManager = LinearLayoutManager(this)
        b.recycler.adapter = CartAdapter(
            onQtyChange = { id, q -> cartDao.setQty(id, q); refreshTotals() },
            onRemove = { id -> cartDao.remove(id); refreshAll() }
        )
        refreshAll()

        b.btnPay.setOnClickListener {
            val name = b.etName.text.toString().trim()
            val address = b.etAddress.text.toString().trim()
            val phone = b.etPhone.text.toString().trim()

            if (name.isEmpty() || address.isEmpty() || phone.isEmpty()) {
                Toast.makeText(this, "Please fill all details", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            val sharedPrefs = getSharedPreferences("USER_SESSION", MODE_PRIVATE)
            val username = sharedPrefs.getString("USERNAME", "Guest") ?: "Guest"

            val db = DatabaseHelper(this)
            val items = cartDao.items()
            for (item in items) {
                db.insertOrder(
                    username = username,
                    medicineName = item.name,
                    quantity = item.quantity,
                    totalPrice = item.price * item.quantity,
                    customerName = name,
                    customerAddress = address,
                    customerPhone = phone
                )

            }


            val intent = Intent(this, BillingActivity::class.java).apply {
                putExtra("NAME", name)
                putExtra("ADDRESS", address)
                putExtra("PHONE", phone)
                putExtra("TOTAL", cartDao.total())
                putExtra("ITEMS", cartDao.count())
            }
            startActivity(intent)
        }
    }

    private fun refreshAll() {
        (b.recycler.adapter as CartAdapter).submit(cartDao.items())
        refreshTotals()
    }
    private fun refreshTotals() {
        b.tvSubtotal.text = "Subtotal: ₹%.2f".format(cartDao.total())
        b.tvItems.text = "Items: ${cartDao.count()}"
    }
}
