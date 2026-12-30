package com.example.bloomnest

import android.os.Bundle
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.widget.Button
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class ShoppingCart : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_shopping_cart)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val cartItemsView = findViewById<LinearLayout>(R.id.cartItemList)
        val totalView = findViewById<TextView>(R.id.cartTotal)
        val checkoutButton = findViewById<Button>(R.id.cartCheckout)
        findViewById<Button>(R.id.cartBack).setOnClickListener { finish() }

        fun refreshCart() {
            val items = AppNavigation.cartItems(this)
            cartItemsView.removeAllViews()
            if (items.isEmpty()) {
                cartItemsView.addView(TextView(this).apply {
                    text = "Your cart is empty."
                    textSize = 18f
                    setTextColor(ContextCompat.getColor(this@ShoppingCart, R.color.black))
                })
            } else {
                items.forEach { (bouquet, quantity) ->
                    val card = LinearLayout(this).apply {
                        orientation = LinearLayout.HORIZONTAL
                        gravity = android.view.Gravity.CENTER_VERTICAL
                        setPadding(dp(12), dp(12), dp(12), dp(12))
                        background = GradientDrawable().apply {
                            setColor(ContextCompat.getColor(this@ShoppingCart, R.color.pink))
                            cornerRadius = dp(16).toFloat()
                        }
                    }
                    val image = ImageView(this).apply {
                        setImageResource(bouquet.imageRes)
                        contentDescription = "${bouquet.name} photo"
                        scaleType = ImageView.ScaleType.CENTER_CROP
                    }
                    card.addView(image, LinearLayout.LayoutParams(dp(96), dp(96)).apply {
                        marginEnd = dp(12)
                    })

                    val details = LinearLayout(this).apply {
                        orientation = LinearLayout.VERTICAL
                    }
                    details.addView(TextView(this).apply {
                        text = bouquet.name
                        textSize = 18f
                        setTypeface(typeface, Typeface.BOLD)
                        setTextColor(ContextCompat.getColor(this@ShoppingCart, R.color.black))
                    })
                    details.addView(TextView(this).apply {
                        text = "Qty: $quantity"
                        textSize = 15f
                        setTextColor(ContextCompat.getColor(this@ShoppingCart, R.color.black))
                    })
                    details.addView(TextView(this).apply {
                        text = "Rs.${"%,d".format(bouquet.price * quantity)}"
                        textSize = 17f
                        setTypeface(typeface, Typeface.BOLD)
                        setTextColor(ContextCompat.getColor(this@ShoppingCart, R.color.black))
                    })
                    card.addView(details, LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f))
                    cartItemsView.addView(card, LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT
                    ).apply {
                        bottomMargin = dp(12)
                    })
                }
            }
            totalView.text = "Total: Rs.${"%,d".format(AppNavigation.cartTotal(this))}"
            checkoutButton.isEnabled = items.isNotEmpty()
        }

        refreshCart()
        checkoutButton.setOnClickListener {
            AppNavigation.open(this, Checkout::class.java)
        }
        findViewById<Button>(R.id.cartContinue).setOnClickListener {
            AppNavigation.open(this, ProductDisplay1::class.java)
        }
        findViewById<Button>(R.id.cartClear).setOnClickListener {
            AppNavigation.clearCart(this)
            refreshCart()
            Toast.makeText(this, "Cart cleared", Toast.LENGTH_SHORT).show()
        }
    }

    private fun dp(value: Int): Int =
        (value * resources.displayMetrics.density).toInt()
}