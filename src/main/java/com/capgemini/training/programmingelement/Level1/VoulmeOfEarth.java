package com.capgemini.training.programmingelements;

//Write a Program to compute the volume of Earth in km^3 and miles^3
//Hint => Volume of a Sphere is (4/3) * pi * r^3 and radius of earth is 6378 km

public class VoulmeOfEarth {
    public static void main(String[] args)
    {
        int radius = 6378;
        double volume_km = (4/3) * Math.PI * radius *radius *radius;
        double volume_miles = volume_km * 1.6;
        System.out.println("The volume of earth in cubic kilometers is "+volume_km+ " and cubic miles is "+ volume_miles);
    }
}
