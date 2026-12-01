package com.example.practicals;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    EditText etNumber;
    Button btnFind;

    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etNumber = findViewById(R.id.etNumber);
        btnFind = findViewById(R.id.btnFind);

        btnFind.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                String s = etNumber.getText().toString().trim();
                if (s.isEmpty()) {
                    Toast.makeText(MainActivity.this, "Enter a number", Toast.LENGTH_SHORT).show();
                    return;
                }
                int n = Integer.parseInt(s);
                if (n > 20) {                                  // 21! overflows long
                    Toast.makeText(MainActivity.this, "Enter a number from 0 to 20", Toast.LENGTH_SHORT).show();
                    return;
                }
                long fact = 1;
                for (int i = 2; i <= n; i++) fact *= i;

                new AlertDialog.Builder(MainActivity.this)
                        .setTitle("Factorial Demo")
                        .setMessage("The Factorial of " + n + " = " + fact)
                        .setPositiveButton("Ok", null)
                        .setNegativeButton("Cancel", new DialogInterface.OnClickListener() {
                            @Override public void onClick(DialogInterface dialog, int which) {
                                dialog.dismiss();
                            }
                        })
                        .show();
            }
        });
    }
}
