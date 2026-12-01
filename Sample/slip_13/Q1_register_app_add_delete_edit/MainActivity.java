package com.example.practicals;

import android.database.Cursor;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

/** Register app: options menu with Add, Edit, Delete and View All (SQLite). */
public class MainActivity extends AppCompatActivity {
    EditText etRegNo, etName, etMobile;
    TextView tvResult;
    DBHelper db;

    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etRegNo = findViewById(R.id.etRegNo);
        etName = findViewById(R.id.etName);
        etMobile = findViewById(R.id.etMobile);
        tvResult = findViewById(R.id.tvResult);
        db = new DBHelper(this);
    }

    @Override public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_main, menu);
        return true;
    }

    @Override public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();
        String regStr = etRegNo.getText().toString().trim();
        String name = etName.getText().toString().trim();
        String mobile = etMobile.getText().toString().trim();

        if (id == R.id.menu_view) {
            viewAll();
            return true;
        }
        if (regStr.isEmpty()) {
            toast("Enter registration number");
            return true;
        }
        int regno = Integer.parseInt(regStr);

        if (id == R.id.menu_delete) {
            toast(db.deleteRecord(regno) ? "Record deleted" : "Record not found");
            clear();
            return true;
        }

        if (name.isEmpty() || mobile.isEmpty()) {
            toast("Enter name and mobile");
            return true;
        }

        if (id == R.id.menu_add) {
            toast(db.addRecord(regno, name, mobile) ? "Record added" : "Add failed (duplicate reg no?)");
            clear();
        } else if (id == R.id.menu_edit) {
            toast(db.editRecord(regno, name, mobile) ? "Record updated" : "Record not found");
            clear();
        }
        return true;
    }

    private void viewAll() {
        Cursor c = db.getAllRecords();
        if (c.getCount() == 0) {
            tvResult.setText("No records found");
            c.close();
            return;
        }
        StringBuilder sb = new StringBuilder();
        while (c.moveToNext()) {
            sb.append("Reg No : ").append(c.getInt(0)).append("\n")
              .append("Name   : ").append(c.getString(1)).append("\n")
              .append("Mobile : ").append(c.getString(2)).append("\n\n");
        }
        c.close();
        tvResult.setText(sb.toString());
    }

    private void clear() {
        etRegNo.setText("");
        etName.setText("");
        etMobile.setText("");
    }

    private void toast(String msg) {
        Toast.makeText(this, msg, Toast.LENGTH_SHORT).show();
    }
}
