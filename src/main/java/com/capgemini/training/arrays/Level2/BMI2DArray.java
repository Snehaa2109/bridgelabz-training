package com.capgemini.training.arrays.Level2;

import java.util.Scanner;

public class BMI2DArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of persons: ");
        int number = sc.nextInt();

        if (number <= 0) {
            System.out.println("Invalid number of persons");
            sc.close();
            return;
        }

        double[][] personData = new double[number][3];
        String[] weightStatus = new String[number];

        // Take input
        for (int i = 0; i < number; i++) {
            System.out.println("Person " + (i + 1));

            System.out.print("Enter weight in kg: ");
            personData[i][0] = sc.nextDouble();

            System.out.print("Enter height in cm: ");
            personData[i][1] = sc.nextDouble();

            if (personData[i][0] <= 0 || personData[i][1] <= 0) {
                System.out.println("Invalid input. Enter again.");
                i--;
            }
        }

        // Calculate BMI
        for (int i = 0; i < number; i++) {
            double heightInMeters = personData[i][1] / 100;

            personData[i][2] = personData[i][0] /
                    (heightInMeters * heightInMeters);

            weightStatus[i] = "Requires age-appropriate assessment";
        }

        // Display results
        for (int i = 0; i < number; i++) {
            System.out.println("\nPerson " + (i + 1));
            System.out.println("Weight: " + personData[i][0] + " kg");
            System.out.println("Height: " + personData[i][1] + " cm");
            System.out.printf("BMI: %.2f%n", personData[i][2]);
            System.out.println("Status: " + weightStatus[i]);
        }

        sc.close();
    }
}