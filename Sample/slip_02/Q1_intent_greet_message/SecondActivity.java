package com.example.practicals;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class SecondActivity extends AppCompatActivity {
    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        Intent i = getIntent();
        String person = i.getStringExtra("person");
        String greet = i.getStringExtra("greet");

        TextView tv = findViewById(R.id.tvGreeting);
        tv.setText(greet + ", " + person + "!");
    }
}
