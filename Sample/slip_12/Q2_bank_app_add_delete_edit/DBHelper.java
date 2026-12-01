package com.example.practicals;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DBHelper extends SQLiteOpenHelper {
    public static final String DB_NAME = "bank.db";
    public static final String TABLE = "account";

    public DBHelper(Context context) {
        super(context, DB_NAME, null, 1);
    }

    @Override public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE " + TABLE + " (accno INTEGER PRIMARY KEY, " +
                "name TEXT, balance REAL)");
    }

    @Override public void onUpgrade(SQLiteDatabase db, int oldV, int newV) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE);
        onCreate(db);
    }

    public boolean addAccount(int accno, String name, double balance) {
        ContentValues cv = new ContentValues();
        cv.put("accno", accno);
        cv.put("name", name);
        cv.put("balance", balance);
        return getWritableDatabase().insert(TABLE, null, cv) != -1;
    }

    public boolean editAccount(int accno, String name, double balance) {
        ContentValues cv = new ContentValues();
        cv.put("name", name);
        cv.put("balance", balance);
        return getWritableDatabase().update(TABLE, cv, "accno = ?",
                new String[]{String.valueOf(accno)}) > 0;
    }

    public boolean deleteAccount(int accno) {
        return getWritableDatabase().delete(TABLE, "accno = ?",
                new String[]{String.valueOf(accno)}) > 0;
    }

    public Cursor getAllAccounts() {
        return getReadableDatabase().rawQuery("SELECT * FROM " + TABLE, null);
    }
}
