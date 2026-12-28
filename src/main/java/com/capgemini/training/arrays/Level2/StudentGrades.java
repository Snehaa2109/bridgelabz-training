package com.capgemini.training.arrays.Level2;

import java.util.Scanner;

public class StudentGrades {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int number = sc.nextInt();

        if (number <= 0) {
            System.out.println("Invalid number of students");
            sc.close();
            return;
        }

        double[] physics = new double[number];
        double[] chemistry = new double[number];
        double[] maths = new double[number];
        double[] percentage = new double[number];

        String[] grade = new String[number];
        String[] remarks = new String[number];

        // Take input
        for (int i = 0; i < number; i++) {
            System.out.println("Student " + (i + 1));

            System.out.print("Enter Physics marks: ");
            physics[i] = sc.nextDouble();

            System.out.print("Enter Chemistry marks: ");
            chemistry[i] = sc.nextDouble();

            System.out.print("Enter Maths marks: ");
            maths[i] = sc.nextDouble();

            if (physics[i] < 0 || physics[i] > 100
                    || chemistry[i] < 0 || chemistry[i] > 100
                    || maths[i] < 0 || maths[i] > 100) {
                System.out.println("Invalid marks. Enter again.");
                i--;
            }
        }

        // Calculate percentage, grade and remarks
        for (int i = 0; i < number; i++) {
            percentage[i] =
                    (physics[i] + chemistry[i] + maths[i]) / 3;

            if (percentage[i] >= 80) {
                grade[i] = "A";
                remarks[i] = "Level 4, above agency-normalized standards";
            } else if (percentage[i] >= 70) {
                grade[i] = "B";
                remarks[i] = "Level 3, at agency-normalized standards";
            } else if (percentage[i] >= 60) {
                grade[i] = "C";
                remarks[i] = "Level 2, below, but approaching agency-normalized standards";
            } else if (percentage[i] >= 50) {
                grade[i] = "D";
                remarks[i] = "Level 1, well below agency-normalized standards";
            } else if (percentage[i] >= 40) {
                grade[i] = "E";
                remarks[i] = "Level 1-, too below agency-normalized standards";
            } else {
                grade[i] = "R";
                remarks[i] = "Remedial standards";
            }
        }

        // Display results
        for (int i = 0; i < number; i++) {
            System.out.println("\nStudent " + (i + 1));
            System.out.println("Physics: " + physics[i]);
            System.out.println("Chemistry: " + chemistry[i]);
            System.out.println("Maths: " + maths[i]);
            System.out.printf("Percentage: %.2f%%%n", percentage[i]);
            System.out.println("Grade: " + grade[i]);
            System.out.println("Remarks: " + remarks[i]);
        }

        sc.close();
    }
}
