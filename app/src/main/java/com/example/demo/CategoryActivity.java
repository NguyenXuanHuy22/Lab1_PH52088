package com.example.demo;

import android.os.Bundle;
import android.widget.ListAdapter;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.demo.Adapter.CatAdapter;
import com.example.demo.DAO.CatDAO;
import com.example.demo.DTO.CatDTO;
import com.example.demo.R;

import java.util.ArrayList;

public class CategoryActivity extends AppCompatActivity {
    ListView lvCategory;
    ArrayList<CatDTO> list;
    CatAdapter adapter;
    CatDAO catDAO;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_category);

        lvCategory = findViewById(R.id.lvCategory);
        catDAO = new CatDAO(this);

        list = catDAO.getAllCat();
        adapter = new CatAdapter(this, list);
        lvCategory.setAdapter((ListAdapter) adapter);
    }
}
