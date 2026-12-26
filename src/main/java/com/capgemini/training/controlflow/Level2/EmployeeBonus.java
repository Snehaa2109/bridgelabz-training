package com.capgemini.training.ControlFlow2;

import java.util.Scanner;

public class EmployeeBonus {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double salary = sc.nextDouble();
        int yearsOfService = sc.nextInt();

        double bonus = 0;

        if (yearsOfService > 5) {
            bonus = salary * 5 / 100;
        }

        System.out.println("Bonus amount is INR " + bonus);
    }
}
