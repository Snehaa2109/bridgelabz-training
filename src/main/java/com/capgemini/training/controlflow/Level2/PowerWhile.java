package com.capgemini.training.ControlFlow2;

import java.util.Scanner;

public class PowerWhile {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int number = sc.nextInt();
        int power = sc.nextInt();

        long result = 1;
        int counter = 0;

        if (number > 0 && power >= 0) {
            while (counter < power) {
                result = result * number;
                counter++;
            }

            System.out.println("Result is: " + result);
        } else {
            System.out.println("Invalid input");
        }
    }
}
