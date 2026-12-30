package com.example.bloomnest

import android.app.Activity
import android.content.Context
import android.content.Intent
import android.widget.Toast

data class Bouquet(val id: String, val name: String, val price: Int, val imageRes: Int)

object AppNavigation {
    val bouquets = listOf(
        Bouquet("bouquet1", "Red Rose Bouquet", 50000, R.drawable.pd1),
        Bouquet("bouquet2", "Pretty Women Bouquet", 4000, R.drawable.dp2),
        Bouquet("bouquet3", "Rose Bouquet", 5000, R.drawable.pd3)
    )

    fun open(activity: Activity, destination: Class<out Activity>) {
        activity.startActivity(Intent(activity, destination))
    }

    fun addToCart(context: Context, bouquetId: String) {
        val bouquet = bouquets.firstOrNull { it.id == bouquetId }
            ?: throw IllegalArgumentException("Unknown bouquet: $bouquetId")
        val preferences = context.getSharedPreferences("shopping_cart", Context.MODE_PRIVATE)
        val count = preferences.getInt(bouquetId, 0)
        preferences.edit().putInt(bouquetId, count + 1).apply()
        Toast.makeText(context, "${bouquet.name} added to cart", Toast.LENGTH_SHORT).show()
    }

    fun cartItems(context: Context): List<Pair<Bouquet, Int>> {
        val preferences = context.getSharedPreferences("shopping_cart", Context.MODE_PRIVATE)
        return bouquets.mapNotNull { bouquet ->
            val quantity = preferences.getInt(bouquet.id, 0)
            if (quantity > 0) bouquet to quantity else null
        }
    }

    fun cartTotal(context: Context): Int =
        cartItems(context).sumOf { (bouquet, quantity) -> bouquet.price * quantity }

    fun clearCart(context: Context) {
        context.getSharedPreferences("shopping_cart", Context.MODE_PRIVATE)
            .edit()
            .clear()
            .apply()
    }
}
