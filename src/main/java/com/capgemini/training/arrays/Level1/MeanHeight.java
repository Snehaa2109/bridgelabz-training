package com.capgemini.training.arrays.Level1;

import java.util.Scanner;

public class MeanHeight {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double[] heights = new double[11];
        double sum = 0.0;

        // Take input for 11 players
        for (int i = 0; i < heights.length; i++) {
            System.out.print("Enter height of player " + (i + 1) + ": ");
            heights[i] = sc.nextDouble();
        }

        // Calculate sum
        for (int i = 0; i < heights.length; i++) {
            sum += heights[i];
        }

        // Calculate mean
        double mean = sum / heights.length;

        System.out.println("Mean height: " + mean);

        sc.close();
    }
}