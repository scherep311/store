package com.example.shopapplic

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.shopapplic.R

class CartFragment : Fragment() {
    private lateinit var cartViewModel: CartViewModel
    private lateinit var cartAdapter: CartAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        return inflater.inflate(R.layout.fragment_cart, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        cartViewModel = ViewModelProvider(requireActivity())[CartViewModel::class.java]

        val recyclerView = view.findViewById<androidx.recyclerview.widget.RecyclerView>(R.id.recycler_view)
        recyclerView.layoutManager = LinearLayoutManager(context)
        cartAdapter = CartAdapter(emptyList())
        recyclerView.adapter = cartAdapter

        cartViewModel.cartItems.observe(viewLifecycleOwner) { cartItemIds ->
            val cartItems = cartItemIds.mapNotNull { productId ->
                ProductRepository.getProductById(productId)?.let { product ->
                    CartItem(product.id, product.name, product.price)
                }
            }
            cartAdapter.updateData(cartItems)
            updateTotalPrice(cartItems, view)
        }

        view.findViewById<View>(R.id.place_order_button).setOnClickListener {
            findNavController().navigate(R.id.action_cartFragment_to_checkoutFragment)
        }

        view.findViewById<View>(R.id.continue_shopping_button).setOnClickListener {
            findNavController().navigate(R.id.action_cartFragment_to_catalogFragment)
        }
    }

    private fun updateTotalPrice(cartItems: List<CartItem>, view: View) {
        val total = cartItems.sumOf { it.price }
        view.findViewById<TextView>(R.id.total_price).text =
            getString(R.string.total_price_format, total)
    }
}