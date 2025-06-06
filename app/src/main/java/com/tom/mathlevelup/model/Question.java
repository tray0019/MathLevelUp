package com.tom.mathlevelup.model;

public class Question {
    private String text;
    private int correctAnswer;

    public Question(String text, int correctAnswer){
        this.setText(text);
        this.setCorrectAnswer(correctAnswer);
    }


    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public int getCorrectAnswer() {
        return correctAnswer;
    }

    public void setCorrectAnswer(int correctAnswer) {
        this.correctAnswer = correctAnswer;
    }
}
