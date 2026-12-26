package com.capgemini.training.programmingelements;

import java.util.Scanner;

public class AreaOfTriangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double base = sc.nextDouble();
        double height = sc.nextDouble();

        double areaInCm = 0.5 * base * height;
        double areaInInches = areaInCm / (2.54 * 2.54);

        System.out.println("Area in square centimeters: " + areaInCm);
        System.out.println("Area in square inches: " + areaInInches);
    }
}