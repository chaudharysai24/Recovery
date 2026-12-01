package com.example.practicals;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class NextActivity extends AppCompatActivity {
    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_next);

        String email = getIntent().getStringExtra("email");
        TextView tv = findViewById(R.id.tvWelcome);
        tv.setText("Welcome!\n" + email + "\n\nYou are now on the next activity.");
    }
}
