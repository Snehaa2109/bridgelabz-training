package com.capgemini.training.basics;
//3. Celsius to Fahrenheit Conversion
//Write a program that takes the temperature in Celsius as input and converts
//it to Fahrenheit using the formula:
//Fahrenheit = (Celsius * 9/5) + 32.

import java.util.Scanner;

public class CelsiusToFahrenheit {
public static void main(String[] args)
{
    Scanner sc = new Scanner(System.in);
    float temp = sc.nextFloat();
    Float Fah = (temp * 9/5) + 32;
    System.out.println("Temperature in Fahrenheit is:" + Fah);
}
}
