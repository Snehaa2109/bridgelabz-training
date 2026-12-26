package com.capgemini.training.ControlFlow2;

import java.util.Scanner;

public class PowerFor {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int number = sc.nextInt();
        int power = sc.nextInt();

        long result = 1;

        if (number > 0 && power >= 0) {
            for (int i = 1; i <= power; i++) {
                result = result * number;
            }

            System.out.println("Result is: " + result);
        } else {
            System.out.println("Invalid input");
        }
    }
}
