package com.example.practicals;

import android.database.Cursor;
import android.os.Bundle;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    EditText etCarNo, etName, etModel, etColour;
    Button btnInsert, btnUpdate, btnDisplay;
    TextView tvResult;
    DBHelper db;

    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etCarNo = findViewById(R.id.etCarNo);
        etName = findViewById(R.id.etName);
        etModel = findViewById(R.id.etModel);
        etColour = findViewById(R.id.etColour);
        btnInsert = findViewById(R.id.btnInsert);
        btnUpdate = findViewById(R.id.btnUpdate);
        btnDisplay = findViewById(R.id.btnDisplay);
        tvResult = findViewById(R.id.tvResult);
        db = new DBHelper(this);

        btnInsert.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                String no = etCarNo.getText().toString().trim();
                String name = etName.getText().toString().trim();
                String model = etModel.getText().toString().trim();
                String colour = etColour.getText().toString().trim();
                if (no.isEmpty() || name.isEmpty() || model.isEmpty() || colour.isEmpty()) {
                    Toast.makeText(MainActivity.this, "Fill all fields", Toast.LENGTH_SHORT).show();
                    return;
                }
                boolean ok = db.insertCar(Integer.parseInt(no), name, model, colour);
                Toast.makeText(MainActivity.this,
                        ok ? "Car inserted" : "Insert failed (duplicate carno?)",
                        Toast.LENGTH_SHORT).show();
            }
        });

        // Uses the Name and Model boxes as the NEW values for all blue cars
        btnUpdate.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                String name = etName.getText().toString().trim();
                String model = etModel.getText().toString().trim();
                if (name.isEmpty() || model.isEmpty()) {
                    Toast.makeText(MainActivity.this, "Enter new Name and Model", Toast.LENGTH_SHORT).show();
                    return;
                }
                int rows = db.updateBlueCars(name, model);
                Toast.makeText(MainActivity.this, rows + " blue car(s) updated", Toast.LENGTH_SHORT).show();
            }
        });

        btnDisplay.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                Cursor c = db.getAllCars();
                if (c.getCount() == 0) {
                    tvResult.setText("No records found");
                    c.close();
                    return;
                }
                StringBuilder sb = new StringBuilder();
                while (c.moveToNext()) {
                    sb.append("Car No : ").append(c.getInt(0)).append("\n")
                      .append("Name   : ").append(c.getString(1)).append("\n")
                      .append("Model  : ").append(c.getString(2)).append("\n")
                      .append("Colour : ").append(c.getString(3)).append("\n\n");
                }
                c.close();
                tvResult.setText(sb.toString());
            }
        });
    }
}
