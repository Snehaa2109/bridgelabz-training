package com.capgemini.training.ControlFlow3;


import java.util.Scanner;

public class LeapYearLogical {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter year: ");
        int year = sc.nextInt();

        // Check all conditions together
        if (year >= 1582 &&
                (year % 400 == 0 ||
                        (year % 4 == 0 && year % 100 != 0))) {

            System.out.println("Leap Year");
        } else {
            System.out.println(year < 1582 ?
                    "Invalid Year" : "Not a Leap Year");
        }

        sc.close();
    }
}