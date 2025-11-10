package com.example.demo.DAO;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;

import com.example.demo.DTO.ProductDTO;
import com.example.demo.DbHelper.MyDbHelper;

import java.util.ArrayList;

public class ProductDAO {
    MyDbHelper dbHelper;
    SQLiteDatabase db;

    public ProductDAO(Context context) {
        dbHelper = new MyDbHelper(context);
        db = dbHelper.getWritableDatabase();
    }

    // Thêm sản phẩm
    public int addProduct(ProductDTO product) {
        ContentValues values = new ContentValues();
        values.put("name", product.getName());
        values.put("price", product.getPrice());
        values.put("id_cat", product.getId_cat());
        return (int) db.insert("tb_product", null, values);
    }

    //Lấy tất cả sản phẩm
    public ArrayList<ProductDTO> getAllProduct() {
        ArrayList<ProductDTO> list = new ArrayList<>();
        String sql = "SELECT * FROM tb_product";
        Cursor cursor = db.rawQuery(sql, null);

        if (cursor != null) {
            if (cursor.moveToFirst()) {
                do {
                    ProductDTO p = new ProductDTO();
                    p.setId(cursor.getInt(0));
                    p.setName(cursor.getString(1));
                    p.setPrice(cursor.getDouble(2));
                    p.setId_cat(cursor.getInt(3));
                    list.add(p);
                } while (cursor.moveToNext());
            } else {
                Log.d("ProductDAO", "Không có dữ liệu trong tb_product");
            }
            cursor.close();
        }

        return list;
    }

    //Lấy sản phẩm theo id
    public ProductDTO getProductById(int id) {
        ProductDTO p = null;
        String sql = "SELECT * FROM tb_product WHERE id = ?";
        Cursor cursor = db.rawQuery(sql, new String[]{String.valueOf(id)});
        if (cursor != null && cursor.moveToFirst()) {
            p = new ProductDTO();
            p.setId(cursor.getInt(0));
            p.setName(cursor.getString(1));
            p.setPrice(cursor.getDouble(2));
            p.setId_cat(cursor.getInt(3));
        }
        if (cursor != null) cursor.close();
        return p;
    }

    //Cập nhật sản phẩm
    public boolean updateProduct(ProductDTO product) {
        ContentValues values = new ContentValues();
        values.put("name", product.getName());
        values.put("price", product.getPrice());
        values.put("id_cat", product.getId_cat());
        String[] params = {String.valueOf(product.getId())};
        return db.update("tb_product", values, "id = ?", params) > 0;
    }

    //Xoá sản phẩm
    public boolean deleteProduct(int id) {
        String[] params = {String.valueOf(id)};
        return db.delete("tb_product", "id = ?", params) > 0;
    }
}
