package com.capgemini.training.basics;

//4. Calculate Average of Three Numbers
//Write a program that takes three numbers as input from the user and prints
//their average.

import java.util.Scanner;

public class AverageThreeNumbers {
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        float a = sc.nextFloat();
        float b = sc.nextFloat();
        float c = sc.nextFloat();
        System.out.println("Average is:"+ ((a+b+c)/3));
    }
}
