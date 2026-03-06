package com.example.meds.ui.adapter


import android.content.Intent
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.meds.R
import com.example.meds.databinding.ItemMedicineBinding
import com.example.meds.model.Medicine
import com.example.meds.ui.MedicineDetailActivity
import com.example.meds.util.ImageUtils

class MedicineAdapter(
    private var medicines: List<Medicine>,
    private val onItemClick: (Medicine) -> Unit
) : RecyclerView.Adapter<MedicineAdapter.MedicineViewHolder>() {
    inner class MedicineViewHolder(val binding: ItemMedicineBinding) :
        RecyclerView.ViewHolder(binding.root){
        fun bind(medicine: Medicine) {
            binding.tvName.text = medicine.name
            binding.tvPrice.text = "₹${medicine.price}"

            binding.root.setOnClickListener {
                val context = binding.root.context
                val intent = Intent(context, MedicineDetailActivity::class.java)
                intent.putExtra("medicineId", medicine.id)
                context.startActivity(intent)
            }
        }
        }


    override fun onBindViewHolder(holder: MedicineViewHolder, position: Int) {
        val medicine = medicines[position]

        holder.binding.tvName.text = medicine.name
        holder.binding.tvPrice.text = "₹${medicine.price}"

        val resId = ImageUtils.getImageResId(holder.itemView.context, medicine.imageKey)
        if (resId != 0) {
            holder.binding.imgMedicine.setImageResource(resId)
        } else {
            holder.binding.imgMedicine.setImageResource(R.drawable.placeholder) // fallback
        }

        holder.binding.root.setOnClickListener {
            onItemClick(medicine)
        }

    }
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MedicineViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        val binding = ItemMedicineBinding.inflate(inflater, parent, false)
        return MedicineViewHolder(binding)
    }




    override fun getItemCount(): Int = medicines.size

//

    fun updateData(newList: List<Medicine>) {
        medicines = newList
        notifyDataSetChanged()
    }



    fun updateList(newList: List<Medicine>) {
        medicines = newList
        notifyDataSetChanged()
    }
}
