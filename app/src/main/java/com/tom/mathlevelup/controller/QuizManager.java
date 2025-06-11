package com.tom.mathlevelup.controller;


import com.tom.mathlevelup.model.Question;
import java.util.Random;

public class QuizManager {
    private Question currentQuestion;
    private Random random;
    int x; int y;

    public QuizManager(){
        random = new Random();
    }


    /**
     * Addition Question - Grade 1
     */
    public void level01(){
        x = random.nextInt(10)+1;
        y = random.nextInt(10)+1;
        currentQuestion = new Question(x+" + "+y+" = ?", x+y);
    }

    public Question getCurrentQuestion(){
        return currentQuestion;
    }

    public boolean checkAnswer(int userAnswer){
        return userAnswer == currentQuestion.getCorrectAnswer();
    }

    public String getExplanation(){

        //String[] parts = currentQuestion.getText().split(" ");

        return x +" plus "+y+" means adding "+x+ " and "+y+" together. The total is "+(x+y)+".";
    }


}
