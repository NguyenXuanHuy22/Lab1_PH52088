package com.example.demo.DbHelper;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

public class MyDbHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "my_database.db";
    private static final int DATABASE_VERSION = 1;

    public MyDbHelper(@Nullable Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // Bảng danh mục (category)
        String sqlCat = "CREATE TABLE tb_cat (" +
                "id INTEGER NOT NULL PRIMARY KEY AUTOINCREMENT, " +
                "name TEXT NOT NULL)";
        db.execSQL(sqlCat);

        // Bảng sản phẩm (product)
        String sqlProduct = "CREATE TABLE tb_product (" +
                "id INTEGER NOT NULL PRIMARY KEY AUTOINCREMENT, " +
                "name TEXT NOT NULL, " +
                "price REAL NOT NULL DEFAULT 0, " +
                "id_cat INTEGER, " +
                "CONSTRAINT fk_category FOREIGN KEY (id_cat) REFERENCES tb_cat(id))";
        db.execSQL(sqlProduct);

        // 🧩 Thêm dữ liệu mẫu cho tb_cat
        db.execSQL("INSERT INTO tb_cat(name) VALUES ('Đồ ăn'), ('Đồ uống'), ('Gia dụng')");

        // 🧩 Thêm dữ liệu mẫu cho tb_product
        db.execSQL("INSERT INTO tb_product(name, price, id_cat) VALUES " +
                "('Bánh mì', 15000, 1)," +
                "('Coca Cola', 12000, 2)," +
                "('Nước suối', 8000, 2)," +
                "('Nồi cơm điện', 850000, 3)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        if (oldVersion != newVersion) {
            db.execSQL("DROP TABLE IF EXISTS tb_product");
            db.execSQL("DROP TABLE IF EXISTS tb_cat");
            onCreate(db); // Tạo lại bảng khi nâng cấp
        }
    }
}
