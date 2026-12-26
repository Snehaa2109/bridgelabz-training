package com.capgemini.training.basics;

import java.util.Scanner;
//4. Area of a Circle
//Write a program to calculate the area of a circle. Take the radius as input
//and use the formula:
//Area = π * radius^2.
public class AreaOfCircle {
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        Double r = sc.nextDouble();
        Double area = Math.PI * r * r;
        System.out.println("Atra of Circle is:"+area);
    }

}
