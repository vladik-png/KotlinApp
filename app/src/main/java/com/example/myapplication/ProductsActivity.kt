package com.example.myapplication

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class ProductsActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_products)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val recycleView = findViewById<RecyclerView>(R.id.rvProducts)

        val productList = listOf(
            Product(1, "тіліфон", "потужний ", "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcQf0PYWbs3GdQvHKb0z1yGINtDn41-jZ8Tcgg&s"),
            Product(2, "капутер", "хайповий", "https://compik.pro/content/images/18/62x78l80nn0/hutsul-ryzen-5-2600-rx-580-8gb-16gb-3200mhz-ssd-500gb-22734461790689.webp"),
            Product(3, "коркі у вуха", "імба", "https://shop.yasno.com.ua/uploads/stock/item_image/1674/468886478.webp")

        )

        val adapter = ProductAdapter(productList)

        recycleView.apply {
            this.adapter = adapter
            this.layoutManager = LinearLayoutManager(this@ProductsActivity)
            setHasFixedSize(true)
        }
    }
}