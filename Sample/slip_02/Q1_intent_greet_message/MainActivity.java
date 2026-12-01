package com.example.practicals;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    EditText etPerson, etGreet;
    Button btnSend;

    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etPerson = findViewById(R.id.etPerson);
        etGreet = findViewById(R.id.etGreet);
        btnSend = findViewById(R.id.btnSend);

        btnSend.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                String person = etPerson.getText().toString().trim();
                String greet = etGreet.getText().toString().trim();
                if (person.isEmpty() || greet.isEmpty()) {
                    Toast.makeText(MainActivity.this, "Enter name and greet message",
                            Toast.LENGTH_SHORT).show();
                    return;
                }
                Intent i = new Intent(MainActivity.this, SecondActivity.class);
                i.putExtra("person", person);
                i.putExtra("greet", greet);
                startActivity(i);
            }
        });
    }
}
