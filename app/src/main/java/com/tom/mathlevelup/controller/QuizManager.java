package com.tom.mathlevelup.controller;

import com.tom.mathlevelup.model.Question;
import java.util.Random;

public class QuizManager {
    private Question currentQuestion;
    private Random random;
    private int x; int y; int result;
    private int currentLevel;

    public QuizManager(){
        random = new Random();
    }

    /**
     * Addition Question - Grade 1
     */
    public void level01A(){
        currentLevel = 1;
        x = random.nextInt(10)+1;
        y = random.nextInt(10)+1;
        currentQuestion = new Question(x+" + "+y+" = ?", x+y);
    }

    /**
     * Subtraction - Grade 1
     */
    public void level01B(){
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
    public void level01C(){
        currentLevel = 3;
        x = random.nextInt(10)+1;
        y = random.nextInt(10)+1;

        currentQuestion = new Question(x+" x "+y+" = ?", x*y);
    }

    /**
     * Division
     */
    public void level01D(){
        currentLevel = 4;
        x = random.nextInt(10)+1;
        y = random.nextInt(9)+1;

        result = x*y;

        currentQuestion = new Question(+result+" ÷ "+x+" = ?", y);
    }

    /**
     * Number Bond
     */
    /*****
     * CONTINUE HERE
     */
    public void level01E(){
        currentLevel = 5;
        int whole = random.nextInt(16)+5;
        x = random.nextInt(whole + 1);
        y = whole - x;

        currentQuestion = new Question("Fill in the missing part:\n"+x+" + ? = " + whole ,y);

    }

    public void level01F(){
        currentLevel = 6;
        int whole = random.nextInt(16)+5;
        x = random.nextInt(whole + 1);
        y = whole - x;

        currentQuestion = new Question("What is the missing number?\n" + whole + " - ? = " + x,y);
    }

    public void level02(){
        currentLevel = 7;
        int denominator = random.nextInt(5)+2;
        int numerator = random.nextInt(denominator);

        currentQuestion = new Question("What fraction is shown: "+numerator+" / "+denominator+" ?",numerator/denominator);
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
        return ExplanationBuilder.getExplanation(currentLevel,x,y,result);

    }


}
