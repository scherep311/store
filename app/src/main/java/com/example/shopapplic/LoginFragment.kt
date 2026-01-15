package com.example.shopapplic

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.shopapplic.R

class LoginFragment : Fragment() {
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        return inflater.inflate(R.layout.fragment_login, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        view.findViewById<View>(R.id.login_button).setOnClickListener {
            val email = view.findViewById<android.widget.EditText>(R.id.email_edit_text).text.toString().trim()
            val password = view.findViewById<android.widget.EditText>(R.id.password_edit_text).text.toString().trim()

            if (email == "user@mail.ru" && password == "12345") {
                findNavController().navigate(R.id.action_loginFragment_to_catalogFragment)
            } else {
                Toast.makeText(context, "Неверный логин или пароль", Toast.LENGTH_SHORT).show()
            }
        }
    }
}