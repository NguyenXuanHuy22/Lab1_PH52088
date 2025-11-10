package com.example.demo

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.demo.Adapter.CatAdapter
import com.example.demo.DAO.CatDAO
import com.example.demo.DTO.CatDTO

class MainActivity : AppCompatActivity() {

    // Khai báo biến
    private lateinit var rc_cat: RecyclerView
    private lateinit var list: ArrayList<CatDTO>
    private lateinit var adapter: CatAdapter
    private lateinit var catDAO: CatDAO
    private lateinit var btnProduct: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        // Ánh xạ view
        rc_cat = findViewById(R.id.rc_cat)
        btnProduct = findViewById(R.id.btnProduct)

        // Khởi tạo DAO
        catDAO = CatDAO(this)

        // Lấy dữ liệu từ database
        list = catDAO.getAllCat()

        // Khởi tạo adapter
        adapter = CatAdapter(this, list)

        // Thiết lập LayoutManager cho RecyclerView
        rc_cat.layoutManager = LinearLayoutManager(this)

        // Gắn adapter vào RecyclerView
        rc_cat.adapter = adapter

        btnProduct.setOnClickListener {
            val intent = Intent(this, ProductActivity::class.java)
            startActivity(intent)
        }
    }
}