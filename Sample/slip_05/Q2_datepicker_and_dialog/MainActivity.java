package com.example.practicals;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Calendar;

public class MainActivity extends AppCompatActivity {
    DatePicker datePicker;
    Button btnShowDialog;
    TextView tvDate;

    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        datePicker = findViewById(R.id.datePicker);
        btnShowDialog = findViewById(R.id.btnShowDialog);
        tvDate = findViewById(R.id.tvDate);

        // 1) DatePicker widget: show the date picked (month is 0-based, so +1)
        Calendar cal = Calendar.getInstance();
        datePicker.init(cal.get(Calendar.YEAR), cal.get(Calendar.MONTH),
                cal.get(Calendar.DAY_OF_MONTH),
                new DatePicker.OnDateChangedListener() {
                    @Override public void onDateChanged(DatePicker view, int year, int month, int day) {
                        Toast.makeText(MainActivity.this,
                                "Day: " + day + " Month: " + (month + 1) + " Year: " + year,
                                Toast.LENGTH_SHORT).show();
                    }
                });

        // 2) DatePickerDialog
        btnShowDialog.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                Calendar c = Calendar.getInstance();
                DatePickerDialog dialog = new DatePickerDialog(MainActivity.this,
                        new DatePickerDialog.OnDateSetListener() {
                            @Override public void onDateSet(DatePicker view, int year, int month, int day) {
                                tvDate.setText("Selected date: " + day + "/" + (month + 1) + "/" + year);
                            }
                        },
                        c.get(Calendar.YEAR), c.get(Calendar.MONTH), c.get(Calendar.DAY_OF_MONTH));
                dialog.show();
            }
        });
    }
}
