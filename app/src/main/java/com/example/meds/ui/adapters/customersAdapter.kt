package com.example.meds.ui.adapters
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.meds.R
import com.example.meds.model.Customer
import com.example.meds.model.User

class CustomersAdapter(private val customers: List<User>) :
    RecyclerView.Adapter<CustomersAdapter.CustomerVH>() {

    inner class CustomerVH(val view: View) : RecyclerView.ViewHolder(view) {
        fun bind(user: User) {
            view.findViewById<TextView>(R.id.tvCustomerName).text = user.fullName
            view.findViewById<TextView>(R.id.tvCustomerEmail).text = user.email
            view.findViewById<TextView>(R.id.tvCustomerPhone).text = user.phone
            view.findViewById<TextView>(R.id.tvCustomerUsername).text = user.username
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CustomerVH {
        val v = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_customer, parent, false)
        return CustomerVH(v)
    }

    override fun onBindViewHolder(holder: CustomerVH, position: Int) {
        holder.bind(customers[position])
    }

    override fun getItemCount() = customers.size
}
