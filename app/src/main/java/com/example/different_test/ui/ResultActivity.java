package com.example.different_test.ui;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.different_test.R;

public class ResultActivity extends AppCompatActivity {

    private TextView testNameTextView;
    private TextView scoreTextView;
    private TextView ratingTextView;
    private TextView explanationTextView;
    private Button backButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result);

        // Инициализируем views
        testNameTextView = findViewById(R.id.testNameTextView);
        scoreTextView = findViewById(R.id.scoreTextView);
        ratingTextView = findViewById(R.id.ratingTextView);
        explanationTextView = findViewById(R.id.explanationTextView);
        backButton = findViewById(R.id.backButton);

        // Получаем данные из Intent
        String testName = getIntent().getStringExtra("test_name");
        int maxScore = getIntent().getIntExtra("max_score", 0);
        int userScore = getIntent().getIntExtra("user_score", 0);
        String explanation = getIntent().getStringExtra("explanation");

        // Вычисляем рейтинг (от 0 до 5)
        double rating = 0;
        if (maxScore > 0) {
            rating = Math.round((userScore / (double) maxScore) * 5.0 * 10.0) / 10.0;
        }

        // Отображаем результаты
        testNameTextView.setText(testName);
        scoreTextView.setText("Ваш результат: " + userScore + " из " + maxScore);
        //ratingTextView.setText("Оценка: " + rating + " из 5");
        explanationTextView.setText(explanation);

        // Обработчик кнопки назад
        backButton.setOnClickListener(v -> finish());
    }
}