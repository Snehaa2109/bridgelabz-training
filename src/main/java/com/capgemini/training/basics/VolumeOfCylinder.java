package com.capgemini.training.basics;

//Volume of a Cylinder
//Write a program to calculate the volume of a cylinder. Take the radius and
//height as inputs and use the formula:
//Volume = π * radius^2 * height.

import java.util.Scanner;
public class VolumeOfCylinder {

    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int R = sc.nextInt();
        int H = sc.nextInt();
        System.out.println("Volume is:"+ (Math.PI* R *R *H) );
    }
}