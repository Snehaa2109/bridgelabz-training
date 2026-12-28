package com.capgemini.training.arrays.Level2;

import java.util.Scanner;

public class DigitFrequency {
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
        int[] frequency = new int[10];

        temp = number;

        // Extract and store digits
        for (int i = 0; i < count; i++) {
            digits[i] = (int) Math.abs(temp % 10);
            temp = temp / 10;
        }

        // Calculate frequency
        for (int i = 0; i < digits.length; i++) {
            frequency[digits[i]]++;
        }

        // Display frequency
        System.out.println("Digit\tFrequency");

        for (int i = 0; i < frequency.length; i++) {
            System.out.println(i + "\t" + frequency[i]);
        }

        sc.close();
    }
}
