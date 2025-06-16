package com.tom.mathlevelup.controller;


import com.tom.mathlevelup.model.Question;
import java.util.Random;

public class QuizManager {
    private Question currentQuestion;
    private Random random;
    private int x; int y;
    private int currentLevel;

    public QuizManager(){
        random = new Random();
    }


    /**
     * Addition Question - Grade 1
     */
    public void level01(){
        currentLevel = 1;
        x = random.nextInt(10)+1;
        y = random.nextInt(10)+1;
        currentQuestion = new Question(x+" + "+y+" = ?", x+y);
    }

    public void level02(){
        currentLevel = 2;
        x = random.nextInt(10)+1;
        y = random.nextInt(10)+1;

        if(y>x){
            int temp = x;
            x = y;
            y = temp;
        }
        currentQuestion = new Question(x+" - "+y+" = ?", x-y);
    }

    public Question getCurrentQuestion(){
        return currentQuestion;
    }

    public boolean checkAnswer(int userAnswer){
        return userAnswer == currentQuestion.getCorrectAnswer();
    }

    public int getCurrentLevel(){
        return currentLevel;
    }

    public String getExplanation(){

        //String[] parts = currentQuestion.getText().split(" ");
        switch(currentLevel){
            case 1:
                return x +" plus "+y+" means adding "+x+ " and "+y+" together. The total is "+(x+y)+".";

            case 2:
                return x +" minus "+y+" means subtracting "+x+ " and "+y+" together. The total is "+(x-y)+".";

            default:
                return "More Explanation coming soon";
        }

    }


}
