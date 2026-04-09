package com.example.aussiequizapp123;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;

public class ResultScreenX1 extends AppCompatActivity {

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
        setContentView(R.layout.activity_result_screen_x1);

        // Link XML elements
        TextView txtResult = findViewById(R.id.txtResult);
        Button btnRestart = findViewById(R.id.btnRestart);
        Button btnFinish = findViewById(R.id.btnFinish);

        int score = getIntent().getIntExtra("score", 0);

        txtResult.setText("You scored " + score + " out of 3");

        btnRestart.setOnClickListener(v -> {
            Intent intent = new Intent(ResultScreenX1.this, MainActivity.class);
            startActivity(intent);
            finish();
        });

        btnFinish.setOnClickListener(v -> finishAffinity());
    }
}