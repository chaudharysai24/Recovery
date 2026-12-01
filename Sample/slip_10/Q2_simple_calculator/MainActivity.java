package com.example.practicals;

import android.os.Bundle;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity implements View.OnClickListener {

    EditText etDisplay;
    double firstNumber = 0;
    String operator = "";
    boolean startNewNumber = true;

    int[] buttonIds = {
            R.id.btn0, R.id.btn1, R.id.btn2, R.id.btn3, R.id.btn4,
            R.id.btn5, R.id.btn6, R.id.btn7, R.id.btn8, R.id.btn9,
            R.id.btnDot, R.id.btnAdd, R.id.btnSub, R.id.btnMul, R.id.btnDiv,
            R.id.btnEq, R.id.btnClear
    };

    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etDisplay = findViewById(R.id.etDisplay);
        for (int id : buttonIds) findViewById(id).setOnClickListener(this);
    }

    @Override public void onClick(View v) {
        String text = ((Button) v).getText().toString();
        int id = v.getId();

        if (id == R.id.btnClear) {
            etDisplay.setText("0");
            firstNumber = 0;
            operator = "";
            startNewNumber = true;

        } else if (id == R.id.btnAdd || id == R.id.btnSub ||
                   id == R.id.btnMul || id == R.id.btnDiv) {
            firstNumber = Double.parseDouble(etDisplay.getText().toString());
            operator = text;
            startNewNumber = true;

        } else if (id == R.id.btnEq) {
            if (operator.isEmpty()) return;
            double second = Double.parseDouble(etDisplay.getText().toString());
            double result = 0;
            switch (operator) {
                case "+": result = firstNumber + second; break;
                case "-": result = firstNumber - second; break;
                case "*": result = firstNumber * second; break;
                case "/":
                    if (second == 0) {
                        etDisplay.setText("Error");
                        operator = "";
                        startNewNumber = true;
                        return;
                    }
                    result = firstNumber / second;
                    break;
            }
            // show integers without ".0"
            if (result == (long) result) etDisplay.setText(String.valueOf((long) result));
            else etDisplay.setText(String.valueOf(result));
            operator = "";
            startNewNumber = true;

        } else {   // digit or decimal point
            if (startNewNumber) {
                etDisplay.setText(text.equals(".") ? "0." : text);
                startNewNumber = false;
            } else {
                if (text.equals(".") && etDisplay.getText().toString().contains(".")) return;
                etDisplay.append(text);
            }
        }
    }
}
