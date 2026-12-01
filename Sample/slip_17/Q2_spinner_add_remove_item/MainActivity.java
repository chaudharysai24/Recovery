package com.example.practicals;

import android.os.Bundle;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    EditText etItem;
    Button btnAdd, btnRemove;
    Spinner spinner;
    ArrayList<String> items = new ArrayList<>();
    ArrayAdapter<String> adapter;

    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etItem = findViewById(R.id.etItem);
        btnAdd = findViewById(R.id.btnAdd);
        btnRemove = findViewById(R.id.btnRemove);
        spinner = findViewById(R.id.spinner);

        adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, items);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(adapter);

        btnAdd.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                String item = etItem.getText().toString().trim();
                if (item.isEmpty()) {
                    Toast.makeText(MainActivity.this, "Enter an item", Toast.LENGTH_SHORT).show();
                    return;
                }
                if (items.contains(item)) {
                    Toast.makeText(MainActivity.this, "Item already exists", Toast.LENGTH_SHORT).show();
                    return;
                }
                items.add(item);
                adapter.notifyDataSetChanged();
                spinner.setSelection(items.size() - 1);
                Toast.makeText(MainActivity.this, item + " added", Toast.LENGTH_SHORT).show();
            }
        });

        btnRemove.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                String item = etItem.getText().toString().trim();
                if (items.remove(item)) {
                    adapter.notifyDataSetChanged();
                    Toast.makeText(MainActivity.this, item + " removed", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(MainActivity.this, "Item not found in spinner", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}
