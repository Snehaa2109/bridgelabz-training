package com.capgemini.training.ControlFlow2;

import java.util.Scanner;

public class FriendsComparison {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int amarAge = sc.nextInt();
        int akbarAge = sc.nextInt();
        int anthonyAge = sc.nextInt();

        double amarHeight = sc.nextDouble();
        double akbarHeight = sc.nextDouble();
        double anthonyHeight = sc.nextDouble();

        int youngest = Math.min(amarAge,
                Math.min(akbarAge, anthonyAge));

        double tallest = Math.max(amarHeight,
                Math.max(akbarHeight, anthonyHeight));

        if (amarAge == youngest)
            System.out.println("Youngest: Amar");

        if (akbarAge == youngest)
            System.out.println("Youngest: Akbar");

        if (anthonyAge == youngest)
            System.out.println("Youngest: Anthony");

        if (amarHeight == tallest)
            System.out.println("Tallest: Amar");

        if (akbarHeight == tallest)
            System.out.println("Tallest: Akbar");

        if (anthonyHeight == tallest)
            System.out.println("Tallest: Anthony");
    }
}
