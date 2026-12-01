package com.example.practicals;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

/** Login without a database: credentials are hard-coded. */
public class MainActivity extends AppCompatActivity {
    // Demo credentials (change as needed)
    private static final String VALID_EMAIL = "mca@gmail.com";
    private static final String VALID_PASS = "android";

    EditText etEmail, etPassword;
    Button btnLogin;
    TextView tvSignUp;

    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        btnLogin = findViewById(R.id.btnLogin);
        tvSignUp = findViewById(R.id.tvSignUp);

        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                String email = etEmail.getText().toString().trim();
                String pass = etPassword.getText().toString().trim();

                if (email.equals(VALID_EMAIL) && pass.equals(VALID_PASS)) {
                    Toast.makeText(MainActivity.this,
                            "Login successful - going to next activity", Toast.LENGTH_SHORT).show();
                    Intent i = new Intent(MainActivity.this, NextActivity.class);
                    i.putExtra("email", email);
                    startActivity(i);
                } else {
                    Toast.makeText(MainActivity.this, "Invalid email or password", Toast.LENGTH_SHORT).show();
                }
            }
        });

        tvSignUp.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                Toast.makeText(MainActivity.this, "Sign up screen not part of this practical",
                        Toast.LENGTH_SHORT).show();
            }
        });
    }
}
