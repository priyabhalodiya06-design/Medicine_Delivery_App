
package com.example.meds.ui.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.meds.databinding.ItemCartBinding
import com.example.meds.model.CartItem

class CartAdapter(
    private val onQtyChange: (Long, Int) -> Unit,
    private val onRemove: (Long) -> Unit
) : RecyclerView.Adapter<CartAdapter.VH>() {

    private val data = mutableListOf<CartItem>()

    fun submit(items: List<CartItem>) {
        data.clear(); data.addAll(items); notifyDataSetChanged()
    }

    class VH(val b: ItemCartBinding) : RecyclerView.ViewHolder(b.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val b = ItemCartBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return VH(b)
    }
    override fun onBindViewHolder(holder: VH, position: Int) {
        val item = data[position]
        holder.b.tvName.text = item.name
        holder.b.tvPrice.text = "₹%.2f".format(item.price)
        holder.b.tvQty.text = item.quantity.toString()
        holder.b.tvLineTotal.text = "₹%.2f".format(item.lineTotal())

        holder.b.btnDecrease.setOnClickListener {
            val q = (item.quantity - 1).coerceAtLeast(1)
            item.quantity = q
            holder.b.tvQty.text = q.toString()
            holder.b.tvLineTotal.text = "₹%.2f".format(item.lineTotal())
            onQtyChange(item.medicineId, q)
        }
        holder.b.btnIncrease.setOnClickListener {
            val q = item.quantity + 1
            item.quantity = q
            holder.b.tvQty.text = q.toString()
            holder.b.tvLineTotal.text = "₹%.2f".format(item.lineTotal())
            onQtyChange(item.medicineId, q)
        }
        holder.b.btnRemove.setOnClickListener { onRemove(item.medicineId) }
    }
    override fun getItemCount() = data.size
}
