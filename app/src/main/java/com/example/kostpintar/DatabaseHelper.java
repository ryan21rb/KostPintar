package com.example.kostpintar;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {

    public static final String NAMA_DB = "KostPintar.db";
    public static final int VERSI = 1;

    // Nama Tabel & Kolom
    public static final String TABEL = "tabel_kost";
    public static final String COL_ID = "id";
    public static final String COL_NAMA = "nama";
    public static final String COL_KAMAR = "kamar";
    public static final String COL_STATUS = "status";

    public DatabaseHelper(Context context) {
        super(context, NAMA_DB, null, VERSI);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String SQL = "CREATE TABLE " + TABEL + " (" +
                COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_NAMA + " TEXT, " +
                COL_KAMAR + " TEXT, " +
                COL_STATUS + " TEXT)";
        db.execSQL(SQL);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABEL);
        onCreate(db);
    }
}