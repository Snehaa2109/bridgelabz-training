package com.capgemini.training.programmingelement.Level2;

import java.util.Scanner;

public class TravelDetails {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String name = sc.nextLine();
        String fromCity = sc.nextLine();
        String viaCity = sc.nextLine();
        String toCity = sc.nextLine();

        double fromToVia = sc.nextDouble();
        double viaToFinalCity = sc.nextDouble();

        double timeFromToVia = sc.nextDouble();
        double timeViaToFinal = sc.nextDouble();

        double totalDistance = fromToVia + viaToFinalCity;
        double totalTime = timeFromToVia + timeViaToFinal;

        System.out.println(name + " travelled from " + fromCity
                + " to " + toCity + " via " + viaCity
                + ". Total distance is " + totalDistance
                + " miles and total time is " + totalTime + " hours");
    }
}
