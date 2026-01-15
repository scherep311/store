package com.example.shopapplic

import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.fragment.findNavController
import com.example.shopapplic.R

class ProductDetailsFragment : Fragment() {
    private lateinit var cartViewModel: CartViewModel

    override fun onAttach(context: Context) {
        super.onAttach(context)
        ReviewRepository.init(context)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        return inflater.inflate(R.layout.fragment_product_details, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        cartViewModel = ViewModelProvider(requireActivity())[CartViewModel::class.java]

        val productId = arguments?.getString("productId")
        val product = productId?.let { ProductRepository.getProductById(it) }

        if (product != null) {
            view.findViewById<TextView>(R.id.name).text = product.name
            view.findViewById<TextView>(R.id.price).text = getString(R.string.price_format, product.price)
            view.findViewById<TextView>(R.id.description).text = product.description
        }

        // Загружаем и отображаем отзывы
        val reviewsTextView = view.findViewById<TextView>(R.id.reviews_text_view)
        if (productId != null) {
            val reviews = ReviewRepository.getReviews(productId)
            if (reviews.isEmpty()) {
                reviewsTextView.text = "Пока нет отзывов"
            } else {
                reviewsTextView.text = reviews.joinToString("\n\n• ", prefix = "• ")
            }
        }

        view.findViewById<Button>(R.id.add_to_cart_button).setOnClickListener {
            productId?.let {
                cartViewModel.addToCart(it)
                Toast.makeText(context, "Добавлено в корзину", Toast.LENGTH_SHORT).show()
            }
        }

        view.findViewById<View>(R.id.cart_fab).setOnClickListener {
            findNavController().navigate(R.id.action_productDetailsFragment_to_cartFragment)
        }

        // Обработка отправки отзыва
        val reviewEditText = view.findViewById<EditText>(R.id.review_edit_text)
        val submitButton = view.findViewById<Button>(R.id.submit_review_button)

        submitButton.setOnClickListener {
            val reviewText = reviewEditText.text.toString().trim()
            if (reviewText.isNotEmpty() && productId != null) {
                ReviewRepository.saveReview(productId, reviewText)

                // Обновляем отображение отзывов
                val reviews = ReviewRepository.getReviews(productId)
                reviewsTextView.text = reviews.joinToString("\n\n• ", prefix = "• ")

                reviewEditText.text.clear()
                Toast.makeText(context, "Отзыв добавлен!", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(context, "Введите текст отзыва", Toast.LENGTH_SHORT).show()
            }
        }
    }
}