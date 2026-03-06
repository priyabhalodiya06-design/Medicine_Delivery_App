
package com.example.meds.ui

import DatabaseHelper
import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.core.widget.addTextChangedListener
import androidx.appcompat.app.ActionBarDrawerToggle
import com.example.meds.R
import com.example.meds.databinding.ActivityHomeBinding
import com.example.meds.model.CategoryType
import com.example.meds.model.Medicine
import com.example.meds.ui.adapter.MedicineAdapter
import com.example.meds.ui.adapters.CategoryAdapter

class HomeActivity : AppCompatActivity() {
    private lateinit var b: ActivityHomeBinding
    private lateinit var db: DatabaseHelper
    private lateinit var medicineAdapter: MedicineAdapter
    private lateinit var allMedicines: List<Medicine>
    private lateinit var username: String

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        b = ActivityHomeBinding.inflate(layoutInflater)
        setContentView(b.root)

            setSupportActionBar(b.toolbar)
        supportActionBar?.setDisplayShowTitleEnabled(false)

        b.tvAppName.text = "QuickMedicare"
        b.tvAppTagline.text = "Your health, our priority"

        username = intent.getStringExtra("username") ?: "User"
        b.tvWelcome.text = "Hello"
        b.tvUsername.text = username

        val drawerToggle = ActionBarDrawerToggle(
            this,
            b.drawerLayout,
            b.toolbar,
            R.string.navigation_drawer_open,
            R.string.navigation_drawer_close
        )
        b.drawerLayout.addDrawerListener(drawerToggle)
        drawerToggle.syncState()

        b.navView.setNavigationItemSelectedListener { menuItem ->
            when (menuItem.itemId) {
                R.id.nav_home -> {
                    b.drawerLayout.closeDrawers()
                }
                R.id.nav_profile -> {
                    val intent = Intent(this, ProfileActivity::class.java)
                    intent.putExtra("username", username)
                    startActivity(intent)
                }
                R.id.nav_logout -> {
                    val intent = Intent(this, LoginActivity::class.java)
                    intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                    startActivity(intent)
                    finish()
                }
            }
            true
        }

        db = DatabaseHelper(this)
        allMedicines = db.getMedicinesByCategory(CategoryType.ALL)

        val cats = listOf(
            CategoryType.ALL,
            CategoryType.PAINKILLER,
            CategoryType.COLD,
            CategoryType.FLU_RELIEF,
            CategoryType.SKINCARE,
            CategoryType.ALLERGY,
            CategoryType.VITAMINS
        )
        b.recycler.layoutManager = LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        b.recycler.adapter = CategoryAdapter(cats) { cat ->
            filterMedicines(cat)
        }

        b.recyclerMedicines.layoutManager = GridLayoutManager(this, 2)
        medicineAdapter = MedicineAdapter(allMedicines) { medicine ->
            val intent = Intent(this, MedicineDetailActivity::class.java)
            intent.putExtra("medicineId", medicine.id)
            startActivity(intent)
        }
        b.recyclerMedicines.adapter = medicineAdapter


        b.etSearch.addTextChangedListener { query ->
            val text = query.toString()
            if (text.isEmpty()) {
                medicineAdapter.updateList(allMedicines)
            } else {
                val filtered = allMedicines.filter {
                    it.name.contains(text, ignoreCase = true) ||
                            it.description.contains(text, ignoreCase = true)
                }
                medicineAdapter.updateList(filtered)
            }
        }

        b.btnCart.setOnClickListener {
            startActivity(Intent(this, CheckoutActivity::class.java))
        }
    }


    override fun onResume() {
        super.onResume()
        loadMedicines()
    }

    private fun loadMedicines() {
        allMedicines = db.getMedicinesByCategory(CategoryType.ALL) // reload from DB
        medicineAdapter.updateData(allMedicines)  // ✅ refresh RecyclerView
    }


    private fun filterMedicines(cat: CategoryType) {
        val filtered = db.getMedicinesByCategory(cat)
        medicineAdapter.updateList(filtered)
    }
}

