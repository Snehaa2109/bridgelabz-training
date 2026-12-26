package com.capgemini.training.basics;

//5. Convert Kilometers to Miles
//Write a program that takes the distance in kilometers as input from the user
//and converts it into miles using the formula:
//Miles = Kilometers * 0.621371.

import java.util.Scanner;

public class KilometerToMiles {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            float distance = sc.nextFloat();
            Double miles = distance * 0.621371;
            System.out.println(miles);
        }
}
