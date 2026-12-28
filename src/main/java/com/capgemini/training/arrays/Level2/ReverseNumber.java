package com.capgemini.training.arrays.Level2;

import java.util.Scanner;

public class ReverseNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        long number = sc.nextLong();

        long temp = number;
        int count = 0;

        // Count digits
        do {
            count++;
            temp = temp / 10;
        } while (temp != 0);

        int[] digits = new int[count];
        int[] reverse = new int[count];

        temp = number;

        // Store digits in original order
        for (int i = count - 1; i >= 0; i--) {
            digits[i] = (int) Math.abs(temp % 10);
            temp = temp / 10;
        }

        // Reverse the array
        for (int i = 0; i < count; i++) {
            reverse[i] = digits[count - 1 - i];
        }

        System.out.print("Reversed Number: ");

        if (number < 0) {
            System.out.print("-");
        }

        for (int i = 0; i < count; i++) {
            System.out.print(reverse[i]);
        }

        sc.close();
    }
}
