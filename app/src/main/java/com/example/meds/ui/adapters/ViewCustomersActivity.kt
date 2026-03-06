package com.example.meds.ui
import DatabaseHelper
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.meds.R
import com.example.meds.databinding.ActivityViewCustomersBinding
import com.example.meds.ui.adapters.CustomersAdapter

class ViewCustomersActivity : AppCompatActivity() {

    private lateinit var binding: ActivityViewCustomersBinding
    private lateinit var db: DatabaseHelper
    private lateinit var customersAdapter: CustomersAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityViewCustomersBinding.inflate(layoutInflater)
        setContentView(binding.root)


        db = DatabaseHelper(this)

        val users = db.getAllUsers()
        if (users.isEmpty()) {
            Toast.makeText(this, "No customers found", Toast.LENGTH_SHORT).show()
        }

        binding.recyclerCustomers.layoutManager = LinearLayoutManager(this)
        binding.recyclerCustomers.adapter = CustomersAdapter(users)
    }
}

