package com.example.shopapplic

import android.content.Context
import android.content.SharedPreferences
import org.json.JSONArray
import org.json.JSONException

object ReviewRepository {
    private const val PREFS_NAME = "product_reviews"
    private lateinit var sharedPreferences: SharedPreferences

    fun init(context: Context) {
        sharedPreferences = context.applicationContext.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
    }

    fun saveReview(productId: String, review: String) {
        val reviews = getReviews(productId)
        reviews.add(review)

        val jsonArray = JSONArray(reviews)
        val editor = sharedPreferences.edit()
        editor.putString(productId, jsonArray.toString())
        editor.apply()
    }

    fun getReviews(productId: String): MutableList<String> {
        val reviewsString = sharedPreferences.getString(productId, "[]")
        val reviews = mutableListOf<String>()

        try {
            val jsonArray = JSONArray(reviewsString)
            for (i in 0 until jsonArray.length()) {
                reviews.add(jsonArray.getString(i))
            }
        } catch (e: JSONException) {
            // Если ошибка парсинга, возвращаем пустой список
        }

        return reviews
    }
}