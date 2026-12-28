package com.capgemini.training.review;

import java.net.SocketOption;
import java.sql.SQLOutput;

public class FibonacciSeries {
    public static void main(String[] args)
    {
        int n = 10;
        int first = 0;
        int second = 1;
        System.out.print("First 10 terms are: ");
        for(int i= 0; i<=n; i++){
            System.out.print(first + " ");
            int next = first + second;
            first = second;
            second = next;
        }
    }
}
