package com.capgemini.training.basics;

//Calculate Simple Interest
//Write a program to calculate simple interest using the formula:
//Simple Interest = (Principal * Rate * Time) / 100.
//Take Principal, Rate, and Time as inputs from the user
import java.util.Scanner;
public class CalculateSimpleInterest {

    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        float P = sc.nextFloat();
        float R = sc.nextFloat();
        int T = sc.nextInt();

        double SI = (P * R * T)/100;
        System.out.println("SI is:"+ SI);
    }
}
