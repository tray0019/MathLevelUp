package com.tom.mathlevelup.controller;
public class ExplanationBuilder {

    public static String getExplanation(int level, int x, int y){

        String level1 = "<b>Addition</b> is a basic math operation where you combine two or more numbers to find their <b>total</b> or <b>sum</b>.<br><br>"
                + "Example:<br><br>"
                + "<b>" + x + " + " + y + " = ?</b><br><br>"
                + "Let’s break it down:<br>"
                + "1. Start with <b>" + x + "</b><br>"
                + "2. Add <b>" + y + "</b> more<br>"
                + "3. Count forward: " + MathHelper.generateCountingSequence(x, y, "+") + "<br><br>"
                + "✅ So, <b>" + x + " + " + y + " = " + (x + y) + "</b><br><br>"
                + "Easy way to think about it:<br>"
                + "You have <b>" + x + " apples</b>, and someone gives you <b>" + y + " more apples</b>.<br>"
                + "Now you have <b>" + (x + y) + " apples</b>.<br><br>"
                + "Try again — you got this!";


            String level2 = "<b>Subtraction</b> means taking one number away from another to find the <b>difference</b>.<br><br>"
                    + "Example:<br><br>"
                    + "<b>" + x + " - " + y + " = ?</b><br><br>"
                    + "Let’s break it down:<br>"
                    + "1. Start with <b>" + x + "</b><br>"
                    + "2. Take away <b>" + y + "</b><br>"
                    + "3. Count backward: " + MathHelper.generateCountingSequence(x, y, "-") + "<br><br>"
                    + "✅ So, <b>" + x + " - " + y + " = " + (x - y) + "</b><br><br>"
                    + "Easy way to think about it:<br>"
                    + "You have <b>" + x + " candies</b>, and you give away <b>" + y + "</b>.<br>"
                    + "Now you have <b>" + (x - y) + " candies</b> left.<br><br>"
                    + "You're doing great, keep going!";

            String level3 = "<b>Multiplication</b> is repeated addition. It’s like adding a number to itself many times.<br><br>"
                    + "Example:<br><br>"
                    + "<b>" + x + " × " + y + " = ?</b><br><br>"
                    + "Let’s break it down:<br>"
                    + "1. You have <b>" + y + "</b> groups of <b>" + x + "</b><br>"
                    + "2. That’s like adding <b>" + x + "</b> <b>" + y + "</b> times:<br>"
                    + MathHelper.generateMultiplicationSteps(x, y) + "<br><br>"
                    + "✅ So, <b>" + x + " × " + y + " = " + (x * y) + "</b><br><br>"
                    + "Imagine stacking <b>" + y + "</b> rows of <b>" + x + "</b> blocks each.<br>"
                    + "Altogether, you get <b>" + (x * y) + "</b> blocks.<br><br>"
                    + "Well done! You're multiplying like a champ!";

            String level4 = "<b>Division</b> means splitting a number into <b>equal parts</b>.<br><br>"
                    + "Example:<br><br>"
                    + "<b>" + x + " ÷ " + y + " = ?</b><br><br>"
                    + "Let’s break it down:<br>"
                    + "1. You want to divide <b>" + x + "</b> into <b>" + y + "</b> equal groups<br>"
                    + "2. Ask: How many items will be in each group?<br><br>"
                    + "✅ So, <b>" + x + " ÷ " + y + " = " + (x / y) + "</b><br><br>"
                    + "Imagine you have <b>" + x + " cookies</b>, and you share them with <b>" + y + " friends</b> (including yourself).<br>"
                    + "Each person gets <b>" + (x / y) + " cookies</b>.<br><br>"
                    + "Nice work! Keep it up!";

            switch (level) {
                case 1:
                    return level1;
                case 2:
                    return level2;
                case 3:
                    return level3;
                case 4:
                    return level4;
                default:
                    return "Explanation coming soon for this level!";
            }
        }
    }
