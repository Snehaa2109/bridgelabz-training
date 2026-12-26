package com.capgemini.training.basics;

//Perimeter of a Rectangle
//Write a program to calculate the perimeter of a rectangle. Take the length
//and width as inputs and use the formula:
//Perimeter = 2 * (length + width).

import java.util.Scanner;
public class PerimeterOfRectangle {

    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        float L = sc.nextFloat();
        float W = sc.nextFloat();
        System.out.println("Perimeter is:" + (2 *(L+W)));
    }
}
