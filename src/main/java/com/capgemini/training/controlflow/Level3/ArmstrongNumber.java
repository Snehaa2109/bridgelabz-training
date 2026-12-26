package com.capgemini.training.ControlFlow3;


import java.util.Scanner;

public class ArmstrongNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = sc.nextInt();

        int originalNumber = number;
        int sum = 0;

        // Extract each digit
        while (originalNumber != 0) {
            int digit = originalNumber % 10;

            // Add cube of digit
            sum = sum + digit * digit * digit;

            // Remove last digit
            originalNumber = originalNumber / 10;
        }

        if (number >= 0 && number == sum) {
            System.out.println("Armstrong Number");
        } else {
            System.out.println("Not an Armstrong Number");
        }

        sc.close();
    }
}