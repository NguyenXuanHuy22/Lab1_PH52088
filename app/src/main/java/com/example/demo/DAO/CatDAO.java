package com.example.demo.DAO;

import static android.content.ContentValues.TAG;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;


import com.example.demo.DTO.CatDTO;
import com.example.demo.DbHelper.MyDbHelper;

import java.util.ArrayList;

public class CatDAO {
    MyDbHelper dbHelper;
    SQLiteDatabase db;


    public CatDAO(Context context) {
        dbHelper = new MyDbHelper(context);
        db = dbHelper.getWritableDatabase();
    }

    // viết hàm thêm dữ liệu
    public int addCat(CatDTO catDTO) {
        ContentValues values = new ContentValues();
        values.put("name", catDTO.getName());
        return (int) db.insert("tb_cat", null, values);
        // nếu return về giá trị >0 thì chính là ID tự động tăng của bảng tb_cat
    }

    //-- cần viết thêm: hàm lấy danh sách, lấy 1 bản ghi, sửa, xoá
    public ArrayList<CatDTO> getAllCat() {
        ArrayList<CatDTO> list = new ArrayList<>();
        String sql = "SELECT * FROM tb_cat";
        Cursor cursor = db.rawQuery(sql, null);

        if (cursor != null) {
            if (cursor.moveToFirst()) {
                // Chỉ vào vòng lặp nếu có dữ liệu
                do {
                    int id = cursor.getInt(0);
                    String name = cursor.getString(1);

                    CatDTO catDTO = new CatDTO();
                    catDTO.setId(id);
                    catDTO.setName(name);

                    list.add(catDTO);
                } while (cursor.moveToNext());
            } else {
                Log.d(TAG, "getAllCat: Không có dữ liệu trong tb_cat");
            }

            cursor.close();
        } else {
            Log.d(TAG, "getAllCat: Cursor null");
        }

        return list;
    }

    // viết hàm lấy 1 bản ghi
    public CatDTO getCatById(int id) {
        CatDTO catDTO = null;
        String [] params = {String.valueOf(id)}; // tạo mảng tham số cho truy vấn
        String sql = "SELECT * FROM tb_cat WHERE id = ?"; // dấu ? dùng để ghép dữ liêu tham số vào câu lệnh sql
        Cursor cursor = db.rawQuery(sql, params);


        if (cursor != null && cursor.getCount() > 0) {
            cursor.moveToFirst();
            catDTO = new CatDTO();
            catDTO.setId(cursor.getInt(0));
            catDTO.setName(cursor.getString(1));
        }
        if (cursor != null) {
            cursor.close();
        }
        return catDTO;
    }

    // viet ham update
    public boolean updateRow (CatDTO catDTO) {
        ContentValues values = new ContentValues();

        values.put("name", catDTO.getName());

        String[] params = {String.valueOf(catDTO.getId())};

        return db.update("tb_cat", values, "id = ?", params) > 0;
    }


    //viet code xoá
    public boolean deleteRow (int id){
        String[] params = {String.valueOf(id)};
        return db.delete("tb_cat", "id = ?", params)>0;
    }

}
