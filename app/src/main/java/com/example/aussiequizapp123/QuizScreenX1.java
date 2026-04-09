package com.example.aussiequizapp123;

import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.os.Bundle;
import android.widget.*;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;

public class QuizScreenX1 extends AppCompatActivity {

    TextView txtQuestion, txtProgress;
    RadioGroup radioGroup;
    RadioButton opt1, opt2, opt3, opt4;
    Button btnSubmit;
    ProgressBar progressBar;

    int currentQuestion = 0;
    int score = 0;


    String[] questions = {
            "Who is the Prime Minister of Australia (2024)?",
            "How many states are in Australia?",
            "What is the capital of Australia?"
    };

    String[][] options = {
            {"Anthony Albanese", "Scott Morrison", "Kevin Rudd", "Malcolm Turnbull"},
            {"4", "5", "6", "7"},
            {"Sydney", "Melbourne", "Canberra", "Brisbane"}
    };

    int[] answers = {0, 2, 2};

    @Override
    protected void onCreate(Bundle savedInstanceState) {


        SharedPreferences prefs = getSharedPreferences("settings", MODE_PRIVATE);
        boolean isDark = prefs.getBoolean("darkMode", false);


        if (isDark) {
            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES);
        } else {
            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);
        }

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quiz_screen_x1);


        txtQuestion = findViewById(R.id.txtQuestion);
        txtProgress = findViewById(R.id.txtProgress);
        radioGroup = findViewById(R.id.radioGroup);
        opt1 = findViewById(R.id.opt1);
        opt2 = findViewById(R.id.opt2);
        opt3 = findViewById(R.id.opt3);
        opt4 = findViewById(R.id.opt4);
        btnSubmit = findViewById(R.id.btnSubmit);
        progressBar = findViewById(R.id.progressBar);


        loadQuestion();


        btnSubmit.setOnClickListener(v -> checkAnswer());
    }


    void loadQuestion() {
        radioGroup.clearCheck();

        // Reset option colors
        opt1.setBackgroundColor(Color.TRANSPARENT);
        opt2.setBackgroundColor(Color.TRANSPARENT);
        opt3.setBackgroundColor(Color.TRANSPARENT);
        opt4.setBackgroundColor(Color.TRANSPARENT);

        txtQuestion.setText(questions[currentQuestion]);
        txtProgress.setText((currentQuestion + 1) + "/" + questions.length + " Questions");

        opt1.setText(options[currentQuestion][0]);
        opt2.setText(options[currentQuestion][1]);
        opt3.setText(options[currentQuestion][2]);
        opt4.setText(options[currentQuestion][3]);

        progressBar.setProgress(currentQuestion + 1);
    }


    void checkAnswer() {
        int selectedId = radioGroup.getCheckedRadioButtonId();
        if (selectedId == -1) return;

        RadioButton selected = findViewById(selectedId);
        int selectedIndex = radioGroup.indexOfChild(selected);

        if (selectedIndex == answers[currentQuestion]) {
            selected.setBackgroundColor(Color.GREEN);
            score++;
        } else {
            selected.setBackgroundColor(Color.RED);

            RadioButton correct =
                    (RadioButton) radioGroup.getChildAt(answers[currentQuestion]);
            correct.setBackgroundColor(Color.GREEN);
        }

        radioGroup.setEnabled(false);


        btnSubmit.setText("Next");
        btnSubmit.setOnClickListener(v -> nextQuestion());
    }


    void nextQuestion() {
        currentQuestion++;

        if (currentQuestion < questions.length) {

            radioGroup.setEnabled(true);
            btnSubmit.setText("Submit");
            btnSubmit.setOnClickListener(v -> checkAnswer());

            loadQuestion();

        } else {
            Intent intent = new Intent(QuizScreenX1.this, ResultScreenX1.class);
            intent.putExtra("score", score);
            startActivity(intent);
        }
    }
}