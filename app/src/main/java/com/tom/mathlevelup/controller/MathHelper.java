package com.tom.mathlevelup.controller;

public class MathHelper {

    public static String generateCountingSequence(int start, int count, String operation){
        StringBuilder builder = new StringBuilder();
        builder.append(start);
        int value = start;
        for(int i = 1; i <= count; i++){
            value = operation.equals("+") ? value + 1 : value - 1;
            builder.append(" → ").append(value);
        }
        return builder.toString();
    }

    public static String generateMultiplicationSteps(int x, int y){
        StringBuilder builder = new StringBuilder();
        builder.append(x);
        for(int i = 1; i < y; i++){
            builder.append(" + ").append(x);
        }
        builder.append(" = ").append(x * y);
        return builder.toString();

    }

}
