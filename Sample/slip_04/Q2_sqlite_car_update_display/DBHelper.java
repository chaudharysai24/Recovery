package com.example.practicals;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DBHelper extends SQLiteOpenHelper {
    public static final String DB_NAME = "cars.db";
    public static final String TABLE = "car";

    public DBHelper(Context context) {
        super(context, DB_NAME, null, 1);
    }

    @Override public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE " + TABLE + " (carno INTEGER PRIMARY KEY, " +
                "name TEXT, model TEXT, colour TEXT)");
    }

    @Override public void onUpgrade(SQLiteDatabase db, int oldV, int newV) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE);
        onCreate(db);
    }

    public boolean insertCar(int carno, String name, String model, String colour) {
        ContentValues cv = new ContentValues();
        cv.put("carno", carno);
        cv.put("name", name);
        cv.put("model", model);
        cv.put("colour", colour);
        return getWritableDatabase().insert(TABLE, null, cv) != -1;
    }

    // Updates name and model of every car whose colour is blue
    public int updateBlueCars(String newName, String newModel) {
        ContentValues cv = new ContentValues();
        cv.put("name", newName);
        cv.put("model", newModel);
        return getWritableDatabase().update(TABLE, cv, "colour = ? COLLATE NOCASE", new String[]{"blue"});
    }

    public Cursor getAllCars() {
        return getReadableDatabase().rawQuery("SELECT * FROM " + TABLE, null);
    }
}
