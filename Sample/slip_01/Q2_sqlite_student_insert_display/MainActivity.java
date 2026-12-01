package com.example.practicals;

import android.database.Cursor;
import android.os.Bundle;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    EditText etRollno, etName, etClass, etContact;
    Button btnInsert, btnDisplay;
    TextView tvResult;
    DBHelper db;

    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etRollno = findViewById(R.id.etRollno);
        etName = findViewById(R.id.etName);
        etClass = findViewById(R.id.etClass);
        etContact = findViewById(R.id.etContact);
        btnInsert = findViewById(R.id.btnInsert);
        btnDisplay = findViewById(R.id.btnDisplay);
        tvResult = findViewById(R.id.tvResult);
        db = new DBHelper(this);

        btnInsert.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                String roll = etRollno.getText().toString().trim();
                String name = etName.getText().toString().trim();
                String cls = etClass.getText().toString().trim();
                String contact = etContact.getText().toString().trim();

                if (roll.isEmpty() || name.isEmpty() || cls.isEmpty() || contact.isEmpty()) {
                    Toast.makeText(MainActivity.this, "Fill all fields", Toast.LENGTH_SHORT).show();
                    return;
                }
                boolean ok = db.insertStudent(Integer.parseInt(roll), name, cls, contact);
                Toast.makeText(MainActivity.this,
                        ok ? "Record inserted" : "Insert failed (duplicate Rollno?)",
                        Toast.LENGTH_SHORT).show();
                if (ok) {
                    etRollno.setText(""); etName.setText("");
                    etClass.setText(""); etContact.setText("");
                }
            }
        });

        btnDisplay.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                Cursor c = db.getAllStudents();
                if (c.getCount() == 0) {
                    tvResult.setText("No records found");
                    c.close();
                    return;
                }
                StringBuilder sb = new StringBuilder();
                while (c.moveToNext()) {
                    sb.append("Rollno : ").append(c.getInt(0)).append("\n")
                      .append("Name   : ").append(c.getString(1)).append("\n")
                      .append("Class  : ").append(c.getString(2)).append("\n")
                      .append("Contact: ").append(c.getString(3)).append("\n\n");
                }
                c.close();
                tvResult.setText(sb.toString());
            }
        });
    }
}
