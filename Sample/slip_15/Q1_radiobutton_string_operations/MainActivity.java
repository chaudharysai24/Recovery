package com.example.practicals;

import android.os.Bundle;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    EditText etString, etOutput;
    RadioGroup rgOps;
    Button btnClick;

    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etString = findViewById(R.id.etString);
        etOutput = findViewById(R.id.etOutput);
        rgOps = findViewById(R.id.rgOps);
        btnClick = findViewById(R.id.btnClick);

        btnClick.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                String s = etString.getText().toString();
                if (s.isEmpty()) {
                    Toast.makeText(MainActivity.this, "Enter a string", Toast.LENGTH_SHORT).show();
                    return;
                }
                int checked = rgOps.getCheckedRadioButtonId();
                if (checked == -1) {
                    Toast.makeText(MainActivity.this, "Select an operation", Toast.LENGTH_SHORT).show();
                    return;
                }

                if (checked == R.id.rbUpper) {
                    etOutput.setText(s.toUpperCase());
                } else if (checked == R.id.rbLower) {
                    etOutput.setText(s.toLowerCase());
                } else if (checked == R.id.rbRight5) {
                    // last 5 characters (whole string if shorter than 5)
                    etOutput.setText(s.length() <= 5 ? s : s.substring(s.length() - 5));
                } else if (checked == R.id.rbLeft5) {
                    // first 5 characters (whole string if shorter than 5)
                    etOutput.setText(s.length() <= 5 ? s : s.substring(0, 5));
                }
            }
        });
    }
}
