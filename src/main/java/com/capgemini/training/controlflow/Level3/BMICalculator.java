package com.capgemini.training.ControlFlow3;

import java.util.Scanner;

public class BMICalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter weight in kg: ");
        double weight = sc.nextDouble();

        System.out.print("Enter height in cm: ");
        double height = sc.nextDouble();

        if (height <= 0 || weight <= 0) {
            System.out.println("Invalid Input");
        } else {
            // Convert centimetres into metres
            height = height / 100;

            // Calculate BMI
            double bmi = weight / (height * height);

            System.out.printf("BMI: %.2f%n", bmi);
        }

        sc.close();
    }
}
