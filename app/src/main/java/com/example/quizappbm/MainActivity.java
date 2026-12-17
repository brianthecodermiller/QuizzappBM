package com.example.quizappbm;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    // 1. Declare our variables
    TextView questionNumber, questionText;
    Button nextButton, trueButton, falseButton;
    int score;
    int questionNum;
    Question currentq;
    Question[] questions;
    String username;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        username = getIntent().getStringExtra("USERNAME");
        if (username == null || username.isEmpty()) {
            username = "Anonymous";
        }

        // 2. Initialize UI elements
        questionNumber = findViewById(R.id.questionNumber);
        questionText = findViewById(R.id.questionText);
        nextButton = findViewById(R.id.nextButton);
        trueButton = findViewById(R.id.trueButton);
        falseButton = findViewById(R.id.falseButton);

        score = 0;
        questionNum = 0;

        // 3. Initialize questions array using strings.xml prompts
        questions = new Question[]{
                new Question(getString(R.string.q1_prompt), true),
                new Question(getString(R.string.q2_prompt), true),
                new Question(getString(R.string.q3_prompt), false),
                new Question(getString(R.string.q4_prompt), true),
                new Question(getString(R.string.q5_prompt), false),
                new Question(getString(R.string.q6_prompt), true),
                new Question(getString(R.string.q7_prompt), true),
                new Question(getString(R.string.q8_prompt), true),
                new Question(getString(R.string.q9_prompt), false)
        };

        // Display the initial question
        updateQuestion();

        // Handle True button click
        trueButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                checkAnswer(true);
            }
        });

        // Handle False button click
        falseButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                checkAnswer(false);
            }
        });

        // Handle Next button click
        nextButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                questionNum++;
                if (questionNum < questions.length) {
                    updateQuestion();
                } else {
                    Intent intent = new Intent(MainActivity.this, ScoreActivity.class);
                    intent.putExtra("Score", score);
                    intent.putExtra("USERNAME", username);
                    startActivity(intent);
                    finish();
                }
            }
        });
    }

    private void updateQuestion() {
        currentq = questions[questionNum];
        questionText.setText(currentq.getText());
        questionNumber.setText("Question " + (questionNum + 1) + " of " + questions.length);
    }

    private void checkAnswer(boolean userSelection) {
        boolean correctAnswer = currentq.getcorrectAnswer();
        if (userSelection == correctAnswer) {
            score++;
            Toast.makeText(MainActivity.this, "Correct!", Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(MainActivity.this, "Wrong!", Toast.LENGTH_SHORT).show();
        }
    }
}
