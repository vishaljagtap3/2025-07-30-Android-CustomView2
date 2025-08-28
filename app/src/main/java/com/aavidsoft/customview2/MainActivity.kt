package com.aavidsoft.customview2

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.aavidsoft.customview2.databinding.ActivityMainBinding


class MainActivity : AppCompatActivity() {

    private lateinit var products: ArrayList<Product>
    private lateinit var binding : ActivityMainBinding
    private lateinit var productsAdapter : ProductsAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        initData()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        initViews()

    }

    private fun initViews() {
        binding.recyclerViewProducts.layoutManager =
            LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false)

        productsAdapter = ProductsAdapter(products)
        binding.recyclerViewProducts.adapter = productsAdapter
    }

    private fun initData() {
        products = ArrayList<Product>();
        products.add(Product(1, "Laptop", R.drawable.img1, 1000))
        products.add(Product(1, "Laptop", R.drawable.img1, 1000))
        products.add(Product(2, "Smartphone", R.drawable.img2, 800))
        products.add(Product(3, "Tablet", R.drawable.img3, 600))
        products.add(Product(4, "Smartwatch", R.drawable.img4, 300))
        products.add(Product(5, "Headphones", R.drawable.img5, 150))
        products.add(Product(6, "Bluetooth Speaker", R.drawable.img6, 200))

        products.add(Product(7, "Camera", R.drawable.img1, 1200))
        products.add(Product(8, "Printer", R.drawable.img2, 400))
        products.add(Product(9, "Keyboard", R.drawable.img3, 80))
        products.add(Product(10, "Mouse", R.drawable.img4, 50))
        products.add(Product(11, "Monitor", R.drawable.img5, 250))
        products.add(Product(12, "External Hard Drive", R.drawable.img6, 180))

        products.add(Product(13, "Gaming Console", R.drawable.img1, 500))
        products.add(Product(14, "VR Headset", R.drawable.img2, 700))
        products.add(Product(15, "Router", R.drawable.img3, 120))
        products.add(Product(16, "Projector", R.drawable.img4, 450))
        products.add(Product(17, "Microphone", R.drawable.img5, 100))
        products.add(Product(18, "Webcam", R.drawable.img6, 90))

        products.add(Product(19, "Smart TV", R.drawable.img1, 1300))
        products.add(Product(20, "Fitness Tracker", R.drawable.img2, 200))
        products.add(Product(21, "E-Reader", R.drawable.img3, 250))
        products.add(Product(22, "Portable Charger", R.drawable.img4, 60))
        products.add(Product(23, "Drone", R.drawable.img5, 900))
        products.add(Product(24, "3D Printer", R.drawable.img6, 1500))

        products.add(Product(25, "Coffee Maker", R.drawable.img1, 120))
        products.add(Product(26, "Air Purifier", R.drawable.img2, 220))
        products.add(Product(27, "Smart Light", R.drawable.img3, 40))
        products.add(Product(28, "Washing Machine", R.drawable.img4, 700))
        products.add(Product(29, "Refrigerator", R.drawable.img5, 1100))
        products.add(Product(30, "Microwave Oven", R.drawable.img6, 350))
        products.add(Product(31, "Electric Kettle", R.drawable.img1, 50))

    }
}