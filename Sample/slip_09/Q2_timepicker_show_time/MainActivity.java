package com.example.practicals;

import android.app.TimePickerDialog;
import android.os.Bundle;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Calendar;

public class MainActivity extends AppCompatActivity {
    TimePicker timePicker;
    Button btnShow, btnDialog;
    TextView tvTime;

    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        timePicker = findViewById(R.id.timePicker);
        btnShow = findViewById(R.id.btnShow);
        btnDialog = findViewById(R.id.btnDialog);
        tvTime = findViewById(R.id.tvTime);

        // TimePicker widget -> TextView
        btnShow.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                int hour = timePicker.getHour();       // 0-23 (API 23+)
                int min = timePicker.getMinute();
                tvTime.setText("Selected Time: " + format(hour, min));
            }
        });

        // Optional: TimePickerDialog -> TextView
        btnDialog.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                Calendar c = Calendar.getInstance();
                new TimePickerDialog(MainActivity.this,
                        new TimePickerDialog.OnTimeSetListener() {
                            @Override public void onTimeSet(TimePicker view, int hour, int min) {
                                tvTime.setText("Selected Time: " + format(hour, min));
                            }
                        },
                        c.get(Calendar.HOUR_OF_DAY), c.get(Calendar.MINUTE), false).show();
            }
        });
    }

    // 24h -> 12h with AM/PM
    private String format(int hour, int min) {
        String ampm = hour >= 12 ? "PM" : "AM";
        int h12 = hour % 12;
        if (h12 == 0) h12 = 12;
        return String.format("%02d:%02d %s", h12, min, ampm);
    }
}
