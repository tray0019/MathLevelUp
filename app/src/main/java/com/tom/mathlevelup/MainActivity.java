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

import com.tom.mathlevelup.controller.MathHelper;
import com.tom.mathlevelup.controller.QuizManager;



public class MainActivity extends AppCompatActivity{

    private TextView questionText, feedbackText, title;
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
        title = findViewById(R.id.levelTitle);

        quizManager = new QuizManager();
        int level = getIntent().getIntExtra("LEVEL",1);
        if(level == 1){
            quizManager.level01A();
        } else if (level == 2) {
            quizManager.level01B();
        } else if (level == 3) {
            quizManager.level01C();
        } else if (level == 4) {
            quizManager.level01D();
        } else if (level == 5) {
            quizManager.level01E();
        } else if (level == 6) {
            quizManager.level01F();
        } else if (level == 7) {
            quizManager.level02();
        }

        else {
            Toast.makeText(this, "Invalid level. Default to Level 1.",Toast.LENGTH_SHORT).show();
            quizManager.level01A();
        }

        /**
         * Level title. Must update.
         */
        title.setText(MathHelper.getLevelTitle(level));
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
            int nextLevel = level + 1;
            Intent intent = new Intent(MainActivity.this, MainActivity.class);
            intent.putExtra("LEVEL",nextLevel);
            startActivity(intent);
            finish();
            //Toast.makeText(this,"Next level not ready yet!",Toast.LENGTH_SHORT).show();
        });
    }

    /**
     * This method clears up the Your answer field
     * when user answered incorrectly
     */
    private void showTryAgainState(){

        //feedbackText.setText("Opps!"+quizManager.getExplanation());
        feedbackText.setText("Opps! Watch an Ad video for explanation");
        answerInput.setText(""); //Clear the answer
        answerInput.setHint("New Question"); //Change the hint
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
           feedbackText.setText("Correct✅ \uD83C\uDF89! Press Next to continue.");
           submitBtn.setText("\uD83C\uDFB2 Try Another");
           submitBtn.setEnabled(true);
           nextLevelBtn.setVisibility(View.VISIBLE);
           explainBtn.setVisibility(View.GONE);

           int currentLevel = quizManager.getCurrentLevel();
           getSharedPreferences("MathLevelUpPrefs", MODE_PRIVATE)
                   .edit()
                   .putInt("LAST_LEVEL",Math.max(currentLevel+1,
                                   getSharedPreferences("MathLevelUpPrefs",MODE_PRIVATE)
                                           .getInt("LAST_LEVEL",1)))
                   .apply();

           //Change submit to try again
           submitBtn.setOnClickListener(v -> {
               if(currentLevel == 1){
                   quizManager.level01A();
               } else if (currentLevel == 2) {
                   quizManager.level01B();
               } else if (currentLevel == 3) {
                   quizManager.level01C();
               } else if (currentLevel == 4) {
                   quizManager.level01D();
               } else if (currentLevel == 5) {
                   quizManager.level01E();
               } else if (currentLevel == 6) {
                   quizManager.level01F();
               } else if (currentLevel == 7) {
                   quizManager.level02();
               }

               questionText.setText(quizManager.getCurrentQuestion().getText());
               feedbackText.setText("");
               answerInput.setText("");
               answerInput.setHint("Your answer");
               submitBtn.setText("Submit");
               submitBtn.setOnClickListener(v2 -> checkAnswer());
           });

        }else {
            showTryAgainState();
        }




    }




}
