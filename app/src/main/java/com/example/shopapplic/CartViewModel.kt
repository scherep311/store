package com.example.shopapplic

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class CartViewModel : ViewModel() {
    private val _cartItems = MutableLiveData<List<String>>(emptyList())
    val cartItems: LiveData<List<String>> = _cartItems

    fun addToCart(productId: String) {
        val currentList = _cartItems.value?.toMutableList() ?: mutableListOf()
        currentList.add(productId)
        _cartItems.value = currentList
    }

    fun clearCart() {
        _cartItems.value = emptyList()
    }
}