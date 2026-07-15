package com.example.different_test.ui;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.different_test.R;
import com.example.different_test.data.TestsData;
import com.example.different_test.models.Question;
import com.example.different_test.models.Test;

import java.util.List;

public class QuizActivity extends AppCompatActivity {

    private Test currentTest;
    private List<Question> questions;
    private int currentQuestionIndex = 0;
    private int score = 0;

    private TextView questionTextView;
    private RadioGroup radioGroup;
    private RadioButton radioButtonYes;
    private RadioButton radioButtonNo;
    private RadioButton radioButtonMiddle;
    private Button nextButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quiz);

        // Получаем данные из Intent
        Intent intent = getIntent();
        String testId = intent.getStringExtra("test_id");
        String testTitle = intent.getStringExtra("test_title");

        // Инициализируем views
        questionTextView = findViewById(R.id.questionTextView);
        radioGroup = findViewById(R.id.radioGroup);
        radioButtonYes = findViewById(R.id.radioButtonYes);
        radioButtonMiddle = findViewById(R.id.radioButtonYes2 );
        radioButtonNo = findViewById(R.id.radioButtonNo);
        nextButton = findViewById(R.id.nextButton);

        // Устанавливаем заголовок
        if (testTitle != null) {
            setTitle(testTitle);
        }

        // Получаем тест
        currentTest = findTestById(testId);
        if (currentTest != null) {
            questions = currentTest.getQuestions();
            loadQuestion();
        }

        nextButton.setOnClickListener(v -> handleNextQuestion());
    }

    private Test findTestById(String testId) {
        if (testId == null) return null;
        for (Test test : TestsData.getAllTests()) {
            if (test.getId().equals(testId)) {
                return test;
            }
        }
        return null;
    }

    private void loadQuestion() {
        if (currentQuestionIndex < questions.size()) {
            Question question = questions.get(currentQuestionIndex);
            questionTextView.setText((currentQuestionIndex + 1) + ". " + question.getText());
            radioButtonYes.setText("Это моё второе я");
            radioButtonMiddle.setText("Бывает, но редко");
            radioButtonNo.setText("Это абсолютно не про меня");
            radioButtonYes.setChecked(false);
            radioButtonNo.setChecked(false);
            radioButtonMiddle.setChecked(false);
            radioGroup.clearCheck();
        } else {
            showResults();
        }
    }

    private void handleNextQuestion() {
        int checkedId = radioGroup.getCheckedRadioButtonId();
        if (checkedId == -1) {
            // Не выбран ответ
            return;
        }

        Question question = questions.get(currentQuestionIndex);
        if (checkedId == R.id.radioButtonYes) {
            score += 5;
        }

        if (checkedId == R.id.radioButtonNo) {
            score += 1;
        }
        if (checkedId == R.id.radioButtonYes2) {
            score += 3;
        }

        currentQuestionIndex++;

        if (currentQuestionIndex < questions.size()) {
            loadQuestion();
        } else {
            showResults();
        }
    }

    private void showResults() {
        Intent intent = new Intent(this, ResultActivity.class);
        intent.putExtra("test_name", currentTest.getTitle());
        intent.putExtra("max_score", questions.size() * 5); // Максимальный балл
        intent.putExtra("user_score", score);
        intent.putExtra("explanation", currentTest.getDescription());
        startActivity(intent);
        finish();
    }
}