package com.example.geoquiiz;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private Button trueButton;
    private Button falseButton;
    private Button nextButton;
    private Button prevButton;
    private TextView questionTextView;
    private TextView scoreTextView;

    private static final String TAG = "MainActivity";
    private static final String KEY_INDEX = "index";
    private static final String KEY_SCORE = "score";
    private static final String KEY_ANSWERED = "answered_array";

    private Question[] questions = new Question[]{
            new Question(R.string.question_1, true),
            new Question(R.string.question_2, false),
            new Question(R.string.question_3, true),
            new Question(R.string.question_4, false),
            new Question(R.string.question_5, true),
            new Question(R.string.question_6, true),
            new Question(R.string.question_7, true),
            new Question(R.string.question_8, true),
            new Question(R.string.question_9, true),
            new Question(R.string.question_10, true)
    };

    private int currentIndex = 0;
    private int score = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        if (savedInstanceState != null) {
            currentIndex = savedInstanceState.getInt(KEY_INDEX, 0);
            score = savedInstanceState.getInt(KEY_SCORE, 0);
            boolean[] answeredArray = savedInstanceState.getBooleanArray(KEY_ANSWERED);
            if (answeredArray != null) {
                for (int i = 0; i < questions.length && i < answeredArray.length; i++) {
                    questions[i].setAnswered(answeredArray[i]);
                }
            }
        }

        questionTextView = findViewById(R.id.TextQuiz);
        scoreTextView = findViewById(R.id.textQuestionNumber);

        setupButtons();
        updateQuestion();
        updateScore();
    }

    @Override
    protected void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putInt(KEY_INDEX, currentIndex);
        outState.putInt(KEY_SCORE, score);
        boolean[] answeredArray = new boolean[questions.length];
        for (int i = 0; i < questions.length; i++) {
            answeredArray[i] = questions[i].isAnswered();
        }
        outState.putBooleanArray(KEY_ANSWERED, answeredArray);
    }

    public void setupButtons() {
        trueButton = findViewById(R.id.buttonTrue);
        falseButton = findViewById(R.id.buttonFalse);
        nextButton = findViewById(R.id.buttonNext);
        prevButton = findViewById(R.id.buttonPrev);

        trueButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                checkAnswer(true);
            }
        });

        falseButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                checkAnswer(false);
            }
        });

        nextButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                currentIndex = (currentIndex + 1) % questions.length;
                updateQuestion();
            }
        });

        prevButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                currentIndex = (currentIndex - 1 + questions.length) % questions.length;
                updateQuestion();
            }
        });
    }

    private void updateQuestion() {
        int questionResId = questions[currentIndex].getTestResultId();
        questionTextView.setText(questionResId);
        
        boolean isAnswered = questions[currentIndex].isAnswered();
        trueButton.setEnabled(!isAnswered);
        falseButton.setEnabled(!isAnswered);
    }

    private void checkAnswer(boolean userAnsweredTrue) {
        boolean correctAnswer = questions[currentIndex].getIsCorrect();

        questions[currentIndex].setAnswered(true);
        trueButton.setEnabled(false);
        falseButton.setEnabled(false);

        if (userAnsweredTrue == correctAnswer) {
            score++;
            Toast.makeText(this, R.string.toast_true, Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(this, R.string.toast_false, Toast.LENGTH_SHORT).show();
        }
        updateScore();
        
        checkAllAnswered();
    }

    private void updateScore() {
        scoreTextView.setText(getString(R.string.score_text, score));
    }


    private void checkAllAnswered() {
        boolean allAnswered = true;
        for (Question q : questions) {
            if (!q.isAnswered()) {
                allAnswered = false;
                break;
            }
        }
        if (allAnswered) {
            double percent = (double) score / questions.length * 100;
            String message = "Гру завершено! Результат: " + score + "/" + questions.length
                    + " (" + (int)percent + "%)";

            Toast.makeText(this, message, Toast.LENGTH_LONG).show();
        }
    }
}