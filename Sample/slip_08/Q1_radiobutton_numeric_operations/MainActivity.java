package com.example.practicals;

import android.os.Bundle;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    EditText etNo, etAns;
    RadioGroup rgOps;
    Button btnClick;

    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etNo = findViewById(R.id.etNo);
        etAns = findViewById(R.id.etAns);
        rgOps = findViewById(R.id.rgOps);
        btnClick = findViewById(R.id.btnClick);

        btnClick.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                String s = etNo.getText().toString().trim();
                if (s.isEmpty()) {
                    Toast.makeText(MainActivity.this, "Enter a number", Toast.LENGTH_SHORT).show();
                    return;
                }
                int checked = rgOps.getCheckedRadioButtonId();
                if (checked == -1) {
                    Toast.makeText(MainActivity.this, "Select an operation", Toast.LENGTH_SHORT).show();
                    return;
                }
                long n = Long.parseLong(s);

                if (checked == R.id.rbOddEven) {
                    etAns.setText(n % 2 == 0 ? "No is Even" : "No is Odd");

                } else if (checked == R.id.rbPosNeg) {
                    if (n > 0) etAns.setText("No is Positive");
                    else if (n < 0) etAns.setText("No is Negative");
                    else etAns.setText("No is Zero");

                } else if (checked == R.id.rbSquare) {
                    etAns.setText("Square = " + (n * n));

                } else if (checked == R.id.rbFactorial) {
                    if (n < 0 || n > 20) {
                        etAns.setText("Enter 0 to 20");
                        return;
                    }
                    long f = 1;
                    for (int i = 2; i <= n; i++) f *= i;
                    etAns.setText("Factorial = " + f);
                }
            }
        });
    }
}
