package com.capgemini.training.arrays.Level2;

import java.util.Scanner;

public class LargestDigits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        long number = sc.nextLong();

        int maxDigit = 10;
        int[] digits = new int[maxDigit];
        int index = 0;

        // Extract and store digits
        do {
            digits[index] = (int) Math.abs(number % 10);
            index++;

            number = number / 10;

            if (index == maxDigit) {
                break;
            }
        } while (number != 0);

        int largest = -1;
        int secondLargest = -1;

        // Find largest and second largest distinct digits
        for (int i = 0; i < index; i++) {
            if (digits[i] > largest) {
                secondLargest = largest;
                largest = digits[i];
            } else if (digits[i] > secondLargest
                    && digits[i] != largest) {
                secondLargest = digits[i];
            }
        }

        System.out.println("Largest Digit: " + largest);

        if (secondLargest == -1) {
            System.out.println("No second largest digit");
        } else {
            System.out.println("Second Largest Digit: " + secondLargest);
        }

        sc.close();
    }
}
