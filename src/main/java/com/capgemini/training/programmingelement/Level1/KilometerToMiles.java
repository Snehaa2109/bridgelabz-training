package com.capgemini.training.programmingelements;


import java.util.Scanner;

public class KilometerToMiles {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Double km = sc.nextDouble();
        Double miles = km * 0.621371;
        System.out.println("The total miles is "+miles + " mile for the given "+ km);
    }
}
