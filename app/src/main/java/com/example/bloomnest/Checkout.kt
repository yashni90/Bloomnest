package com.example.bloomnest

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Checkout : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_checkout)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val items = AppNavigation.cartItems(this)
        findViewById<TextView>(R.id.checkoutSummary).text = if (items.isEmpty()) {
            "Your cart is empty."
        } else {
            items.joinToString("\n\n") { (bouquet, quantity) ->
                "$quantity × ${bouquet.name} — Rs.${"%,d".format(bouquet.price * quantity)}"
            }
        }
        findViewById<TextView>(R.id.checkoutTotal).text =
            "Total: Rs.${"%,d".format(AppNavigation.cartTotal(this))}"
        val placeOrder = findViewById<Button>(R.id.placeOrder)
        placeOrder.isEnabled = items.isNotEmpty()
        placeOrder.setOnClickListener {
            AppNavigation.clearCart(this)
            Toast.makeText(this, "Order placed successfully", Toast.LENGTH_LONG).show()
            AppNavigation.open(this, ProductDisplay1::class.java)
            finish()
        }
    }
}