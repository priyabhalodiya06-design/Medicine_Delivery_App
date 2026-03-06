package com.example.meds.ui.adapters


import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.meds.databinding.ItemCategoryWithMedicinesBinding
import com.example.meds.model.CategoryType
import com.example.meds.model.Medicine
import com.example.meds.ui.adapter.MedicineAdapter

//import com.example.meds.ui.adapter.MedicineAdapter
//import com.example.meds.ui.adapters.MedicineAdapter

data class CategoryWithMedicines(
    val category: CategoryType,
    val medicines: List<Medicine>
)

class CategoryWithMedicinesAdapter(
    private val categoriesWithMeds: List<CategoryWithMedicines>,
    private val onAddToCart: (Medicine) -> Unit
) : RecyclerView.Adapter<CategoryWithMedicinesAdapter.CategoryViewHolder>() {

    inner class CategoryViewHolder(val binding: ItemCategoryWithMedicinesBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CategoryViewHolder {
        val binding = ItemCategoryWithMedicinesBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return CategoryViewHolder(binding)
    }

    override fun onBindViewHolder(holder: CategoryViewHolder, position: Int) {
        val item = categoriesWithMeds[position]
        holder.binding.tvCategoryTitle.text = item.category.name.replace("_", " ")

        // Nested RecyclerView for medicines
        holder.binding.recyclerMedicines.layoutManager = GridLayoutManager(holder.itemView.context, 2)
        holder.binding.recyclerMedicines.adapter = MedicineAdapter(item.medicines, onAddToCart)
    }

    override fun getItemCount(): Int = categoriesWithMeds.size
}
