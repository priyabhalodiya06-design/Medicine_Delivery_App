package com.example.meds.ui.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.meds.R
import com.example.meds.databinding.ItemOrdersBinding
import com.example.meds.model.Order

class OrdersAdapter(
    private val orders: List<Order>,
    private val onClick: (Order) -> Unit
) : RecyclerView.Adapter<OrdersAdapter.OrderVH>() {

    inner class OrderVH(val view: View) : RecyclerView.ViewHolder(view) {
        fun bind(order: Order) {
            view.findViewById<TextView>(R.id.tvOrderTitle).text =
                "${order.medicineName} x${order.quantity}"
            view.findViewById<TextView>(R.id.tvOrderPrice).text =
                "₹${order.totalPrice}"
            view.findViewById<TextView>(R.id.tvOrderCustomer).text =
                "Customer: ${order.customerName}\n${order.customerPhone}"
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): OrderVH {
        val v = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_orders, parent, false)
        return OrderVH(v)
    }

    override fun onBindViewHolder(holder: OrderVH, position: Int) {
        holder.bind(orders[position])
    }

    override fun getItemCount() = orders.size
}
