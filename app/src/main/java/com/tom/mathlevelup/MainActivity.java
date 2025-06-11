package com.tom.mathlevelup;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;

import com.tom.mathlevelup.controller.QuizManager;


public class MainActivity extends AppCompatActivity{

    private TextView questionText, feedbackText;
    private EditText answerInput;
    private Button submitBtn;
    private Button nextLevelBtn;
    private Button explainBtn;
    private Button backBtn;

    private QuizManager quizManager;
    @Override
    protected void onCreate(Bundle saveInstanceState){
        super.onCreate(saveInstanceState);
        setContentView(R.layout.activity_main);

        questionText = findViewById(R.id.questionText);
        feedbackText = findViewById(R.id.feedbackText);
        answerInput = findViewById(R.id.answerInput);
        submitBtn = findViewById(R.id.submitBtn);
        nextLevelBtn = findViewById(R.id.nextLevelBtn);
        explainBtn = findViewById(R.id.explainBtn);
        backBtn = findViewById(R.id.backBtn);

        quizManager = new QuizManager();
        quizManager.level01();
        questionText.setText(quizManager.getCurrentQuestion().getText());

        backBtn.setOnClickListener(v ->{
            Intent intent = new Intent(MainActivity.this,HomeActivity.class);
            startActivity(intent);
            finish();
        });

        explainBtn.setOnClickListener(v->{
            Intent intent = new Intent(MainActivity.this, ExplanationActivity.class);
            intent.putExtra("EXPLANATION", quizManager.getExplanation());
            intent.putExtra("QUESTION", quizManager.getCurrentQuestion().getText());
            startActivity(intent);
        });

        submitBtn.setOnClickListener(v -> checkAnswer());
        nextLevelBtn.setOnClickListener(v->{
            Toast.makeText(this,"Next level not ready yet!",Toast.LENGTH_SHORT).show();
        });
    }

    /**
     * This method clears up the Your answer field
     * when user answered incorrectly
     */
    private void showTryAgainState(){

        feedbackText.setText("Opps!"+quizManager.getExplanation());
        answerInput.setText(""); //Clear the answer
        answerInput.setHint("Try again"); //Change the hint
        explainBtn.setVisibility(View.VISIBLE); //Show explanation option

    }
    private void checkAnswer(){
        String userInput = answerInput.getText().toString().trim();

        if(userInput.isEmpty()){
            feedbackText.setText("Please enter an answer.");
            return;
        }

        int userAnswer = Integer.parseInt(userInput);
        if (quizManager.checkAnswer(userAnswer)){
           feedbackText.setText("Correct! Press Next to continue.");
           submitBtn.setEnabled(false);
           nextLevelBtn.setVisibility(View.VISIBLE);
           explainBtn.setVisibility(View.GONE);

           //Optional: reset hint
           //answerInput.setHint("Your answer");

        }else {
            showTryAgainState();
        }


    }




}
