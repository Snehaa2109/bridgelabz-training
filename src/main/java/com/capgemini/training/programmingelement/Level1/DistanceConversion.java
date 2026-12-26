package com.capgemini.training.programmingelements;


import java.util.Scanner;

public class DistanceConversion {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double distanceInFeet = sc.nextDouble();

        double yards = distanceInFeet / 3;
        double miles = yards / 1760;

        System.out.println("Distance in feet: " + distanceInFeet);
        System.out.println("Distance in yards: " + yards);
        System.out.println("Distance in miles: " + miles);
    }
}