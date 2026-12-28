package com.capgemini.training.arrays.Level2;


import java.util.Scanner;

public class StudentGrades2D {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int number = sc.nextInt();

        if (number <= 0) {
            System.out.println("Invalid number of students");
            sc.close();
            return;
        }

        double[][] marks = new double[number][3];
        double[] percentage = new double[number];

        String[] grade = new String[number];
        String[] remarks = new String[number];

        String[] subjects = {"Physics", "Chemistry", "Maths"};

        // Take input
        for (int i = 0; i < number; i++) {
            System.out.println("Student " + (i + 1));

            for (int j = 0; j < subjects.length; j++) {
                System.out.print("Enter " + subjects[j] + " marks: ");
                marks[i][j] = sc.nextDouble();

                if (marks[i][j] < 0 || marks[i][j] > 100) {
                    System.out.println("Invalid marks. Enter again.");
                    j--;
                }
            }
        }

        // Calculate percentage, grade and remarks
        for (int i = 0; i < number; i++) {
            double total = 0;

            for (int j = 0; j < subjects.length; j++) {
                total += marks[i][j];
            }

            percentage[i] = total / subjects.length;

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

            for (int j = 0; j < subjects.length; j++) {
                System.out.println(subjects[j] + ": " + marks[i][j]);
            }

            System.out.printf("Percentage: %.2f%%%n", percentage[i]);
            System.out.println("Grade: " + grade[i]);
            System.out.println("Remarks: " + remarks[i]);
        }

        sc.close();
    }
}
