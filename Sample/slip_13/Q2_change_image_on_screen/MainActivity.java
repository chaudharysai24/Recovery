package com.example.practicals;

import android.os.Bundle;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    ImageView imageView;
    Button btnChange;
    int current = 0;

    // Built-in icons so the project runs as-is.
    // To use your own pictures: put them in res/drawable and replace with R.drawable.xxx
    int[] images = {
            android.R.drawable.ic_menu_camera,
            android.R.drawable.ic_menu_gallery,
            android.R.drawable.ic_menu_compass,
            android.R.drawable.ic_menu_myplaces,
            android.R.drawable.ic_menu_slideshow
    };

    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        imageView = findViewById(R.id.imageView);
        btnChange = findViewById(R.id.btnChange);
        imageView.setImageResource(images[current]);

        btnChange.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                current = (current + 1) % images.length;   // next image, loop back to first
                imageView.setImageResource(images[current]);
            }
        });
    }
}
