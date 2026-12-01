package com.example.practicals;

import android.database.Cursor;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

/** Bank app: options menu with Add, Edit, Delete and View All accounts (SQLite). */
public class MainActivity extends AppCompatActivity {
    EditText etAccNo, etName, etBalance;
    TextView tvResult;
    DBHelper db;

    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etAccNo = findViewById(R.id.etAccNo);
        etName = findViewById(R.id.etName);
        etBalance = findViewById(R.id.etBalance);
        tvResult = findViewById(R.id.tvResult);
        db = new DBHelper(this);
    }

    @Override public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_main, menu);
        return true;
    }

    @Override public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();
        String accStr = etAccNo.getText().toString().trim();
        String name = etName.getText().toString().trim();
        String balStr = etBalance.getText().toString().trim();

        if (id == R.id.menu_view) {
            viewAll();
            return true;
        }
        if (accStr.isEmpty()) {
            toast("Enter account number");
            return true;
        }
        int accno = Integer.parseInt(accStr);

        if (id == R.id.menu_delete) {
            toast(db.deleteAccount(accno) ? "Account deleted" : "Account not found");
            clear();
            return true;
        }

        // Add / Edit need name and balance too
        if (name.isEmpty() || balStr.isEmpty()) {
            toast("Enter name and balance");
            return true;
        }
        double balance = Double.parseDouble(balStr);

        if (id == R.id.menu_add) {
            toast(db.addAccount(accno, name, balance) ? "Account added" : "Add failed (duplicate account no?)");
            clear();
        } else if (id == R.id.menu_edit) {
            toast(db.editAccount(accno, name, balance) ? "Account updated" : "Account not found");
            clear();
        }
        return true;
    }

    private void viewAll() {
        Cursor c = db.getAllAccounts();
        if (c.getCount() == 0) {
            tvResult.setText("No accounts found");
            c.close();
            return;
        }
        StringBuilder sb = new StringBuilder();
        while (c.moveToNext()) {
            sb.append("Acc No  : ").append(c.getInt(0)).append("\n")
              .append("Name    : ").append(c.getString(1)).append("\n")
              .append("Balance : ").append(c.getDouble(2)).append("\n\n");
        }
        c.close();
        tvResult.setText(sb.toString());
    }

    private void clear() {
        etAccNo.setText("");
        etName.setText("");
        etBalance.setText("");
    }

    private void toast(String msg) {
        Toast.makeText(this, msg, Toast.LENGTH_SHORT).show();
    }
}
