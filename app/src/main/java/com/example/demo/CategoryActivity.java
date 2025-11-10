package com.example.demo;

import android.os.Bundle;
import android.util.Log;
import android.widget.ListAdapter;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.demo.Adapter.CatAdapter;
import com.example.demo.DAO.CatDAO;
import com.example.demo.DTO.CatDTO;
import com.example.demo.R;

import java.util.ArrayList;

public class CategoryActivity extends AppCompatActivity {
    RecyclerView rcCategory;
    ArrayList<CatDTO> list;
    CatAdapter adapter;
    CatDAO catDAO;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_category);

        rcCategory = findViewById(R.id.rc_category);
        rcCategory.setLayoutManager(new LinearLayoutManager(this));

        catDAO = new CatDAO(this);
        list = catDAO.getAllCat();

        Log.d("CategoryActivity", "Số danh mục: " + list.size());

        adapter = new CatAdapter(this, list);
        rcCategory.setAdapter(adapter);
    }
}
