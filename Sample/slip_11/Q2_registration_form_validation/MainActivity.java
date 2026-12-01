package com.example.practicals;

import android.os.Bundle;
import android.util.Patterns;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    EditText etName, etEmail, etPassword, etAge, etMobile;
    Button btnRegister;

    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etName = findViewById(R.id.etName);
        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        etAge = findViewById(R.id.etAge);
        etMobile = findViewById(R.id.etMobile);
        btnRegister = findViewById(R.id.btnRegister);

        btnRegister.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                if (validate()) {
                    Toast.makeText(MainActivity.this, "Registration Successful", Toast.LENGTH_LONG).show();
                }
            }
        });
    }

    private boolean validate() {
        String name = etName.getText().toString().trim();
        String email = etEmail.getText().toString().trim();
        String pass = etPassword.getText().toString();
        String age = etAge.getText().toString().trim();
        String mobile = etMobile.getText().toString().trim();

        if (name.isEmpty()) {
            etName.setError("Name is required");
            etName.requestFocus();
            return false;
        }
        if (!name.matches("[a-zA-Z ]+")) {
            etName.setError("Name must contain only letters");
            etName.requestFocus();
            return false;
        }
        if (email.isEmpty() || !Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            etEmail.setError("Enter a valid e-mail");
            etEmail.requestFocus();
            return false;
        }
        if (pass.length() < 6) {
            etPassword.setError("Password must be at least 6 characters");
            etPassword.requestFocus();
            return false;
        }
        if (age.isEmpty() || Integer.parseInt(age) < 1 || Integer.parseInt(age) > 120) {
            etAge.setError("Enter a valid age (1-120)");
            etAge.requestFocus();
            return false;
        }
        if (!mobile.matches("[6-9][0-9]{9}")) {
            etMobile.setError("Enter a valid 10 digit mobile number");
            etMobile.requestFocus();
            return false;
        }
        return true;
    }
}
