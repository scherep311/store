package com.example.shopapplic

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.shopapplic.R

class CatalogFragment : Fragment() {
    private lateinit var cartViewModel: CartViewModel

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        return inflater.inflate(R.layout.fragment_catalog, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        cartViewModel = ViewModelProvider(requireActivity())[CartViewModel::class.java]

        val recyclerView = view.findViewById<androidx.recyclerview.widget.RecyclerView>(R.id.recycler_view)
        val cartFab = view.findViewById<View>(R.id.cart_fab)
        val logoutButton = view.findViewById<View>(R.id.logout_button)

        cartFab.setOnClickListener {
            findNavController().navigate(R.id.action_catalogFragment_to_cartFragment)
        }

        logoutButton.setOnClickListener {
            cartViewModel.clearCart()
            findNavController().navigate(R.id.action_catalogFragment_to_loginFragment)
        }

        val products = ProductRepository.getProducts()
        recyclerView.layoutManager = LinearLayoutManager(context)
        recyclerView.adapter = ProductAdapter(products) { productId ->
            val bundle = Bundle()
            bundle.putString("productId", productId)
            findNavController().navigate(R.id.action_catalogFragment_to_productDetailsFragment, bundle)
        }
    }
}