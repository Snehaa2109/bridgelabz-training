package com.capgemini.training.ControlFlow3;

public class DayOfWeek {
    public static void main(String[] args) {

        // Check number of command-line arguments
        if (args.length != 3) {
            System.out.println("Enter month, day and year");
            return;
        }

        // Convert String arguments into integers
        int m = Integer.parseInt(args[0]);
        int d = Integer.parseInt(args[1]);
        int y = Integer.parseInt(args[2]);

        // Apply Gregorian calendar formulas
        int y0 = y - (14 - m) / 12;
        int x = y0 + y0 / 4 - y0 / 100 + y0 / 400;
        int m0 = m + 12 * ((14 - m) / 12) - 2;
        int d0 = (d + x + (31 * m0) / 12) % 7;

        System.out.println(d0);
    }
}
