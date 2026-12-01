package com.example.practicals;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;

/**
 * Displays a different image depending on the date (day of week).
 * Today's image is shown at start; "Pick Date" lets the user choose any date.
 * Built-in Android icons are used so the project runs as-is.
 * To use your own pictures: put them in res/drawable and replace the ids below.
 */
public class MainActivity extends AppCompatActivity {

    // index 0 = Sunday ... 6 = Saturday
    int[] dayImages = {
            android.R.drawable.ic_menu_day,          // Sunday
            android.R.drawable.ic_menu_agenda,       // Monday
            android.R.drawable.ic_menu_camera,       // Tuesday
            android.R.drawable.ic_menu_compass,      // Wednesday
            android.R.drawable.ic_menu_gallery,      // Thursday
            android.R.drawable.ic_menu_myplaces,     // Friday
            android.R.drawable.ic_menu_slideshow     // Saturday
    };
    String[] dayNames = {"Sunday", "Monday", "Tuesday", "Wednesday",
                         "Thursday", "Friday", "Saturday"};

    ImageView imgDay;
    TextView tvDate;
    Button btnPick;

    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        imgDay = findViewById(R.id.imgDay);
        tvDate = findViewById(R.id.tvDate);
        btnPick = findViewById(R.id.btnPick);

        showImageFor(Calendar.getInstance());        // today

        btnPick.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                Calendar c = Calendar.getInstance();
                new DatePickerDialog(MainActivity.this,
                        new DatePickerDialog.OnDateSetListener() {
                            @Override public void onDateSet(DatePicker view, int y, int m, int d) {
                                Calendar chosen = Calendar.getInstance();
                                chosen.set(y, m, d);
                                showImageFor(chosen);
                            }
                        },
                        c.get(Calendar.YEAR), c.get(Calendar.MONTH), c.get(Calendar.DAY_OF_MONTH)).show();
            }
        });
    }

    private void showImageFor(Calendar cal) {
        int dow = cal.get(Calendar.DAY_OF_WEEK) - 1;   // Calendar: Sunday = 1
        imgDay.setImageResource(dayImages[dow]);
        String date = new SimpleDateFormat("dd MMM yyyy", Locale.getDefault()).format(cal.getTime());
        tvDate.setText(date + "  (" + dayNames[dow] + ")");
    }
}
