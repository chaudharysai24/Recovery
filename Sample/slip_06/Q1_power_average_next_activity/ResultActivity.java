package com.example.practicals;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class ResultActivity extends AppCompatActivity {
    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result);

        Intent i = getIntent();
        double n1 = i.getDoubleExtra("n1", 0);
        double n2 = i.getDoubleExtra("n2", 0);
        double power = i.getDoubleExtra("power", 0);
        double average = i.getDoubleExtra("average", 0);

        TextView tv = findViewById(R.id.tvResult);
        tv.setText("Numbers: " + n1 + " and " + n2 + "\n\n" +
                   "Power (" + n1 + " ^ " + n2 + ") = " + power + "\n\n" +
                   "Average = " + average);
    }
}
