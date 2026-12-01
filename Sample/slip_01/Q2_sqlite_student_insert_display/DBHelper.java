package com.example.practicals;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DBHelper extends SQLiteOpenHelper {
    public static final String DB_NAME = "college.db";
    public static final String TABLE = "Student";

    public DBHelper(Context context) {
        super(context, DB_NAME, null, 1);
    }

    @Override public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE " + TABLE + " (Rollno INTEGER PRIMARY KEY, " +
                "Name TEXT, Class TEXT, Contact TEXT)");
    }

    @Override public void onUpgrade(SQLiteDatabase db, int oldV, int newV) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE);
        onCreate(db);
    }

    public boolean insertStudent(int rollno, String name, String cls, String contact) {
        ContentValues cv = new ContentValues();
        cv.put("Rollno", rollno);
        cv.put("Name", name);
        cv.put("Class", cls);
        cv.put("Contact", contact);
        return getWritableDatabase().insert(TABLE, null, cv) != -1;
    }

    public Cursor getAllStudents() {
        return getReadableDatabase().rawQuery("SELECT * FROM " + TABLE, null);
    }
}
