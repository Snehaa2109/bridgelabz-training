package com.capgemini.training.ControlFlow3;

import java.util.Scanner;

public class GradeCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Physics marks: ");
        double physics = sc.nextDouble();

        System.out.print("Enter Chemistry marks: ");
        double chemistry = sc.nextDouble();

        System.out.print("Enter Maths marks: ");
        double maths = sc.nextDouble();

        // Calculate average percentage
        double percentage = (physics + chemistry + maths) / 3;

        String grade;
        String remarks;

        if (percentage >= 80) {
            grade = "A";
            remarks = "Level 4";
        } else if (percentage >= 70) {
            grade = "B";
            remarks = "Level 3";
        } else if (percentage >= 60) {
            grade = "C";
            remarks = "Level 2";
        } else if (percentage >= 50) {
            grade = "D";
            remarks = "Level 1";
        } else if (percentage >= 40) {
            grade = "E";
            remarks = "Below Level 1";
        } else {
            grade = "R";
            remarks = "Remedial Standards";
        }

        System.out.println("Average Marks: " + percentage);
        System.out.println("Grade: " + grade);
        System.out.println("Remarks: " + remarks);

        sc.close();
    }
}
