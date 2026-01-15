package com.example.shopapplic

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.fragment.findNavController
import com.example.shopapplic.R

class CheckoutFragment : Fragment() {
    private lateinit var cartViewModel: CartViewModel

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        return inflater.inflate(R.layout.fragment_checkout, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        cartViewModel = ViewModelProvider(requireActivity())[CartViewModel::class.java]

        view.findViewById<View>(R.id.confirm_button).setOnClickListener {
            val address = view.findViewById<android.widget.EditText>(R.id.address).text.toString().trim()
            val phone = view.findViewById<android.widget.EditText>(R.id.phone).text.toString().trim()

            if (address.isEmpty() || phone.isEmpty()) {
                Toast.makeText(context, "Заполните все поля", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            cartViewModel.clearCart()
            Toast.makeText(context, "Заказ оформлен!", Toast.LENGTH_SHORT).show()
            findNavController().navigate(R.id.action_checkoutFragment_to_catalogFragment)
        }
    }
}