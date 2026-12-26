package com.capgemini.training.ControlFlow1;

import java.util.Scanner;

public class NaturalSumWhile {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int number = sc.nextInt();

        if (number > 0) {
            long formulaSum = (long) number * (number + 1L) / 2;

            long loopSum = 0;
            long i = 1;

            while (i <= number) {
                loopSum = loopSum + i;
                i++;
            }

            System.out.println("Sum using formula: " + formulaSum);
            System.out.println("Sum using while loop: " + loopSum);
            System.out.println("Both results are equal: "
                    + (formulaSum == loopSum));
        } else {
            System.out.println("Not a natural number");
        }
    }
}
