package com.example.kostpintar;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import java.util.ArrayList;
import java.util.List;

public class KostRepository implements KostDataSource {
    private DatabaseHelper dbHelper;

    public KostRepository(Context context) {
        this.dbHelper = new DatabaseHelper(context);
    }

    @Override
    public void tambahData(Penghuni p) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(DatabaseHelper.COL_NAMA, p.getNama());
        values.put(DatabaseHelper.COL_KAMAR, p.getKamar());
        values.put(DatabaseHelper.COL_STATUS, p.getStatus());
        db.insert(DatabaseHelper.TABEL, null, values);
        db.close();
    }

    @Override
    public List<Penghuni> ambilSemuaData() {
        List<Penghuni> list = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + DatabaseHelper.TABEL, null);

        if (cursor.moveToFirst()) {
            do {
                list.add(new Penghuni(
                        cursor.getInt(0),
                        cursor.getString(1),
                        cursor.getString(2),
                        cursor.getString(3)
                ));
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return list;
    }

    @Override
    public void updateData(Penghuni p) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(DatabaseHelper.COL_NAMA, p.getNama());
        values.put(DatabaseHelper.COL_KAMAR, p.getKamar());
        values.put(DatabaseHelper.COL_STATUS, p.getStatus());

        db.update(DatabaseHelper.TABEL, values, DatabaseHelper.COL_ID + " = ?",
                new String[]{String.valueOf(p.getId())});
        db.close();
    }

    @Override
    public void hapusData(int id) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        db.delete(DatabaseHelper.TABEL, DatabaseHelper.COL_ID + " = ?",
                new String[]{String.valueOf(id)});
        db.close();
    }
}