package com.tom.mathlevelup.controller;
public class ExplanationBuilder {

    public static String getExplanation(int level, int x, int y, int result){

        String level1A = "<b>Addition</b> is a basic math operation where you combine two or more numbers to find their <b>total</b> or <b>sum</b>.<br><br>"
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


            String level1B = "<b>Subtraction</b> means taking one number away from another to find the <b>difference</b>.<br><br>"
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

            String level1C = "<b>Multiplication</b> is repeated addition. It’s like adding a number to itself many times.<br><br>"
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

            String level1D = "<b>Division</b> means splitting a number into <b>equal parts</b>.<br><br>"
                    + "Example:<br><br>"
                    + "<b>" + result + " ÷ " + x + " = ?</b><br><br>"
                    + "Let’s break it down:<br>"
                    + "1. You have <b>" + result + "</b> total items<br>"
                    + "2. You want to divide them into groups of <b>" + x + "</b><br>"
                    + "3. Ask: How many full groups can you make?<br><br>"
                    + "✅ So, <b>" + result + " ÷ " + x + " = " + y + "</b><br><br>"
                    + "Imagine you have <b>" + result + " cookies</b>, and you put <b>" + x + " cookies</b> on each plate.<br>"
                    + "You will fill <b>" + y + " plates</b>.<br><br>"
                    + "Nice work! Keep it up!";


            int whole = x + y;
            String level1E = "<b>Number Bonds</b> show how a number can be split into two parts.<br><br>"
                    + "Example:<br><br>"
                    + "If the whole is <b>" + whole + "</b> and one part is <b>" + x + "</b>,<br>"
                    + "then the other part is <b>" + y + "</b> because:<br><br>"
                    + "<b>" + x + " + " + y + " = " + whole + "</b><br><br>"
                    + "💡 Think of it like puzzle pieces!<br>"
                    + "Number bonds help you:<br>"
                    + "- Understand addition and subtraction<br>"
                    + "- Do mental math faster<br>"
                    + "- Build strong number sense<br><br>"
                    + "Great job working with number bonds! 🔍";

            String level1F = "<b>Number Bonds</b> also help you understand <b>subtraction</b>!<br><br>"
                    + "Example:<br><br>"
                    + "If the whole is <b>" + whole + "</b> and one part is <b>" + y + "</b>,<br>"
                    + "you can find the missing part by subtracting:<br><br>"
                    + "<b>" + whole + " - " + y + " = " + x + "</b><br><br>"
                    + "💭 Think of it like this:<br>"
                    + "You had <b>" + whole + " candies</b>, and you gave away <b>" + y + "</b>.<br>"
                    + "Now you have <b>" + x + " candies</b> left — that’s the missing part! 🍬<br><br>"
                    + "Number bonds help you:<br>"
                    + "- Solve subtraction problems<br>"
                    + "- Think in parts and wholes<br>"
                    + "- Boost your mental math skills<br><br>"
                    + "Great job working with number bonds! 🔍";



        switch (level) {
                case 1:
                    return level1A;
                case 2:
                    return level1B;
                case 3:
                    return level1C;
                case 4:
                    return level1D;

                case 5: return level1E;
                case 6: return level1F;


                default:
                    return "Explanation coming soon for this level!";
            }
        }
    }
