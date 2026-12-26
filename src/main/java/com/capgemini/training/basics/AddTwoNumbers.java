package com.capgemini.training.basics;

//2. Add Two Numbers
//Write a program that takes two numbers as input from the user and prints
//their sum.

import java.util.Scanner;
public class AddTwoNumbers {

    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        System.out.println("Sum is:"+ a+b);
    }
}
