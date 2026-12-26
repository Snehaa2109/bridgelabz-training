package com.capgemini.training.programmingelements;

public class DiscountCalculation {
    public static void main (String[] args) {
        int fees = 125000;
        int dispercent = 10;
        double dis_amount = (dispercent * fees) / 100;
        double final_amount = fees - dis_amount;
        System.out.println("The discount amount is INR " + dis_amount + " and final discounted fee is INR " + final_amount);
    }
}
