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

    /**
     * Subtraction - Grade 1
     */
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

    /**
     * Multiplication
     */
    public void level03(){
        currentLevel = 3;
        x = random.nextInt(10)+1;
        y = random.nextInt(10)+1;

        currentQuestion = new Question(x+" x "+y+" = ?", x*y);
    }

    /**
     * Division
     */
    public void level04(){
        currentLevel = 4;
        x = random.nextInt(10)+1;
        y = random.nextInt(9)+1;

        int result = x*y;

        currentQuestion = new Question(+result+" ÷ "+x+" = ?", y);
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
        return ExplanationBuilder.getExplanation(currentLevel,x,y);

    }


}
