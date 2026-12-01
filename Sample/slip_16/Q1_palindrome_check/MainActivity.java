package com.example.practicals;

import android.os.Bundle;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    EditText getnum;
    Button check;
    TextView lbldisplay;

    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        getnum = findViewById(R.id.getnum);
        check = findViewById(R.id.check);
        lbldisplay = findViewById(R.id.lbldisplay);

        check.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                String num = getnum.getText().toString().trim();
                if (num.isEmpty()) {
                    Toast.makeText(MainActivity.this, "Enter a number", Toast.LENGTH_SHORT).show();
                    return;
                }
                String reversed = new StringBuilder(num).reverse().toString();
                if (num.equals(reversed)) {
                    lbldisplay.setText(num + " is a Palindrome number");
                } else {
                    lbldisplay.setText(num + " is NOT a Palindrome number");
                }
            }
        });
    }
}
