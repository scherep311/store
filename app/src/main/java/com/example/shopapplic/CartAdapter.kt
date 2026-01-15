package com.example.shopapplic

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

data class CartItem(
    val id: String,
    val name: String,
    val price: Double
)

class CartAdapter(private var items: List<CartItem>) :
    RecyclerView.Adapter<CartAdapter.CartViewHolder>() {

    fun updateData(newItems: List<CartItem>) {
        items = newItems
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CartViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_cart, parent, false)
        return CartViewHolder(view)
    }

    override fun onBindViewHolder(holder: CartViewHolder, position: Int) {
        holder.bind(items[position])
    }

    override fun getItemCount() = items.size

    inner class CartViewHolder(private val view: View) : RecyclerView.ViewHolder(view) {
        fun bind(item: CartItem) {
            view.findViewById<TextView>(R.id.name).text = item.name
            view.findViewById<TextView>(R.id.price).text =
                view.context.getString(R.string.price_format, item.price)
        }
    }
}