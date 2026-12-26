package com.capgemini.training.ControlFlow1;

import java.util.Scanner;

public class FactorialFor {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int number = sc.nextInt();

        if (number >= 0 && number <= 20) {
            long factorial = 1;

            for (int i = 1; i <= number; i++) {
                factorial = factorial * i;
            }

            System.out.println("Factorial is: " + factorial);
        } else {
            System.out.println("Enter a number between 0 and 20");
        }
    }
}
