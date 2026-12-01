package com.example.practicals;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    EditText etNum1, etNum2;
    Button btnCalculate;

    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etNum1 = findViewById(R.id.etNum1);
        etNum2 = findViewById(R.id.etNum2);
        btnCalculate = findViewById(R.id.btnCalculate);

        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                String s1 = etNum1.getText().toString().trim();
                String s2 = etNum2.getText().toString().trim();
                if (s1.isEmpty() || s2.isEmpty()) {
                    Toast.makeText(MainActivity.this, "Enter both numbers", Toast.LENGTH_SHORT).show();
                    return;
                }
                double n1 = Double.parseDouble(s1);
                double n2 = Double.parseDouble(s2);

                double power = Math.pow(n1, n2);     // n1 raised to n2
                double average = (n1 + n2) / 2;

                Intent i = new Intent(MainActivity.this, ResultActivity.class);
                i.putExtra("n1", n1);
                i.putExtra("n2", n2);
                i.putExtra("power", power);
                i.putExtra("average", average);
                startActivity(i);
            }
        });
    }
}
