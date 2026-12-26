package com.capgemini.training.basics;

//3. Power Calculation
//Write a program that takes two numbers as input: a base and an exponent,
//and prints the result of base raised to the exponent (without using loops or
//conditionals).

import java.util.Scanner;
public class PowerCalculation {

    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        float base = sc.nextFloat();
        int exp = sc.nextInt();
        double ans = Math.pow(base,exp);
        System.out.println("Answer is:" + ans);
    }
}
