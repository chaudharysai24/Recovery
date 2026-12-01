package com.example.practicals;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DBHelper extends SQLiteOpenHelper {
    public static final String DB_NAME = "register.db";
    public static final String TABLE = "register";

    public DBHelper(Context context) {
        super(context, DB_NAME, null, 1);
    }

    @Override public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE " + TABLE + " (regno INTEGER PRIMARY KEY, " +
                "name TEXT, mobile TEXT)");
    }

    @Override public void onUpgrade(SQLiteDatabase db, int oldV, int newV) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE);
        onCreate(db);
    }

    public boolean addRecord(int regno, String name, String mobile) {
        ContentValues cv = new ContentValues();
        cv.put("regno", regno);
        cv.put("name", name);
        cv.put("mobile", mobile);
        return getWritableDatabase().insert(TABLE, null, cv) != -1;
    }

    public boolean editRecord(int regno, String name, String mobile) {
        ContentValues cv = new ContentValues();
        cv.put("name", name);
        cv.put("mobile", mobile);
        return getWritableDatabase().update(TABLE, cv, "regno = ?",
                new String[]{String.valueOf(regno)}) > 0;
    }

    public boolean deleteRecord(int regno) {
        return getWritableDatabase().delete(TABLE, "regno = ?",
                new String[]{String.valueOf(regno)}) > 0;
    }

    public Cursor getAllRecords() {
        return getReadableDatabase().rawQuery("SELECT * FROM " + TABLE, null);
    }
}
