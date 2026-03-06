
package com.example.meds.ui



import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
//import com.example.meds.adapter.MedicineAdapter
import com.example.meds.databinding.ActivityCategoryBinding
import com.example.meds.db.dao.MedicineDao
import com.example.meds.model.CategoryType
import com.example.meds.ui.adapter.MedicineAdapter

//import com.example.meds.ui.adapter.MedicineAdapter

class CategoryActivity : AppCompatActivity() {
    private lateinit var b: ActivityCategoryBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        b = ActivityCategoryBinding.inflate(layoutInflater)
        setContentView(b.root)

        val catTitle = intent.getStringExtra("category") ?: "Painkiller"
        title = catTitle
        val category = CategoryType.fromTitle(catTitle) ?: CategoryType.PAINKILLER

        val meds = MedicineDao(this).byCategory(category)
        b.recycler.layoutManager = LinearLayoutManager(this)
        b.recycler.adapter = MedicineAdapter(meds) { med ->
            startActivity(Intent(this, MedicineDetailActivity::class.java).putExtra("medId", med.id))
        }

        b.btnGoCart.setOnClickListener {
            startActivity(Intent(this, CheckoutActivity::class.java))
        }
    }
}
