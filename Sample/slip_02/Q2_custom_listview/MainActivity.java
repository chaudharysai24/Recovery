package com.example.practicals;

import android.os.Bundle;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    ListView listView;
    Button btnAdd;
    ArrayList<ItemModel> list = new ArrayList<>();
    CustomAdapter adapter;

    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        listView = findViewById(R.id.listView);
        btnAdd = findViewById(R.id.btnAdd);

        for (int i = 1; i <= 6; i++) {
            list.add(new ItemModel("Item " + i, "Sub Item " + i));
        }
        adapter = new CustomAdapter(this, list);
        listView.setAdapter(adapter);

        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                Toast.makeText(MainActivity.this,
                        "You selected " + list.get(position).getTitle(), Toast.LENGTH_SHORT).show();
            }
        });

        btnAdd.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                int n = list.size() + 1;
                list.add(new ItemModel("Item " + n, "Sub Item " + n));
                adapter.notifyDataSetChanged();
                listView.setSelection(list.size() - 1);
            }
        });
    }
}
