package com.audy.myrestaurantrecyclerview

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    private val restaurants = listOf(
        Restaurant(
            name = "Warung Makan Sederhana",
            location = "Surakarta, Jawa Tengah",
            rating = 4.5,
            description = "Masakan rumahan dengan harga terjangkau dan suasana nyaman.",
            photo = R.drawable.warung_sederhana
        ),
        Restaurant(
            name = "Soto Pak Haji",
            location = "Karanganyar, Jawa Tengah",
            rating = 4.7,
            description = "Soto ayam kuah bening dengan sambal khas yang segar.",
            photo = R.drawable.soto_pak_haji
        ),
        Restaurant(
            name = "Sate Kambing Mas Joko",
            location = "Sukoharjo, Jawa Tengah",
            rating = 4.3,
            description = "Sate kambing empuk dengan bumbu kacang dan kecap manis.",
            photo = R.drawable.sate_kambing
        )
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val rvRestaurants = findViewById<RecyclerView>(R.id.rv_restaurants)
        rvRestaurants.layoutManager = LinearLayoutManager(this)
        rvRestaurants.adapter = RestaurantAdapter(restaurants) { restaurant ->
            val intent = Intent(this, DetailMenuActivity::class.java)
            intent.putExtra(DetailMenuActivity.EXTRA_NAME, restaurant.name)
            intent.putExtra(DetailMenuActivity.EXTRA_LOCATION, restaurant.location)
            intent.putExtra(DetailMenuActivity.EXTRA_DESCRIPTION, restaurant.description)
            intent.putExtra(DetailMenuActivity.EXTRA_PHOTO, restaurant.photo)
            startActivity(intent)
        }
    }
}