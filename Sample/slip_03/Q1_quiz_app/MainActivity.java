package com.example.practicals;

import android.os.Bundle;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    // question, 4 options, index of the one right option (0-3)
    String[] questions = {
            "Which language is officially used for Android development along with Kotlin?",
            "Which file declares all activities of an Android app?",
            "Which component is used to show a scrollable list?",
            "What is the full form of APK?",
            "Which method is called first in the Activity life cycle?"
    };
    String[][] options = {
            {"Java", "Swift", "C#", "Ruby"},
            {"build.gradle", "AndroidManifest.xml", "strings.xml", "MainActivity.java"},
            {"TextView", "Button", "ListView", "ImageView"},
            {"Android Package Kit", "Android Program Key", "Application Process Kit", "Android Package Key"},
            {"onStart()", "onResume()", "onCreate()", "onRestart()"}
    };
    int[] answers = {0, 1, 2, 0, 2};

    int current = 0, score = 0;

    TextView tvQuestion, tvResult;
    RadioGroup rgOptions;
    RadioButton[] rb = new RadioButton[4];
    Button btnNext;

    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvQuestion = findViewById(R.id.tvQuestion);
        tvResult = findViewById(R.id.tvResult);
        rgOptions = findViewById(R.id.rgOptions);
        rb[0] = findViewById(R.id.rb1);
        rb[1] = findViewById(R.id.rb2);
        rb[2] = findViewById(R.id.rb3);
        rb[3] = findViewById(R.id.rb4);
        btnNext = findViewById(R.id.btnNext);

        loadQuestion();

        btnNext.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                int checkedId = rgOptions.getCheckedRadioButtonId();
                if (checkedId == -1) {
                    Toast.makeText(MainActivity.this, "Select an option", Toast.LENGTH_SHORT).show();
                    return;
                }
                int selected = -1;
                for (int i = 0; i < 4; i++) {
                    if (rb[i].getId() == checkedId) selected = i;
                }
                if (selected == answers[current]) score++;

                current++;
                if (current < questions.length) {
                    loadQuestion();
                } else {
                    showResult();
                }
            }
        });
    }

    private void loadQuestion() {
        rgOptions.clearCheck();
        tvQuestion.setText((current + 1) + ". " + questions[current]);
        for (int i = 0; i < 4; i++) rb[i].setText(options[current][i]);
        btnNext.setText(current == questions.length - 1 ? "Finish" : "Next");
    }

    private void showResult() {
        tvQuestion.setVisibility(View.GONE);
        rgOptions.setVisibility(View.GONE);
        btnNext.setVisibility(View.GONE);
        tvResult.setVisibility(View.VISIBLE);
        tvResult.setText("Quiz Finished!\n\nCorrect answers: " + score +
                " out of " + questions.length);
    }
}
