
package com.example.meds.ui.adapters


import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.meds.databinding.ItemCategoryBinding
import com.example.meds.model.CategoryType


class CategoryAdapter(
    private val data: List<CategoryType>,
    private val onClick: (CategoryType) -> Unit
) : RecyclerView.Adapter<CategoryAdapter.VH>() {

    class VH(val b: ItemCategoryBinding) : RecyclerView.ViewHolder(b.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val b = ItemCategoryBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return VH(b)
    }
    override fun onBindViewHolder(holder: VH, position: Int) {
        val item = data[position]
        holder.b.tvTitle.text = item.title
        val resId = holder.itemView.resources.getIdentifier(
            when(item){
                CategoryType.ALL -> "ic_all"
                CategoryType.PAINKILLER->"ic_painkiller"
                CategoryType.COLD->"ic_cold"
                CategoryType.FLU_RELIEF->"ic_flu"
                CategoryType.SKINCARE->"ic_skincare"
                CategoryType.ALLERGY->"ic_allergy"
                CategoryType.VITAMINS->"ic_vitamins"
            },"drawable", holder.itemView.context.packageName)
        holder.b.root.setBackgroundResource(resId)
        holder.b.root.setOnClickListener { onClick(item) }

    }
    override fun getItemCount() = data.size
}
