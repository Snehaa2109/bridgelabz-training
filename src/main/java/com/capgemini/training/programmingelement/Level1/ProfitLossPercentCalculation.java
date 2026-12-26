package com.capgemini.training.programmingelements;

//Create a program to calculate the profit and loss in number and percentage based on the
//cost price of INR 129 and the selling price of INR 191.
//Hint =>
//a. Use a single print statement to display multiline text and variables.
//b. Profit = selling price - cost price
//c. Profit Percentage = profit / cost price * 100
//public class ProfitLossPercentCalculation {
//    public static void main(String[] args){
//        int loss = 0;
//        int profit = 0;
//        int CP = 129;
//        int SP = 191;
//        double loss_percent = 0;
//        double profit_percent = 0;
//        if(CP>SP)
//        {
//            loss = CP-SP;
//            loss_percent= (loss/SP)*100;
//            System.out.println("The Cost Price is INR " + CP +" and Selling Price is INR "+ SP);
//            System.out.println("The Loss is INR "+ loss +" and the Loss Percentage is "+ loss_percent);
//        }
//        else {
//            profit = SP - CP;
//            profit_percent = (profit/CP) * 100;
//            System.out.println("The Cost Price is INR " + CP +" and Selling Price is INR "+ SP);
//            System.out.println("The Profit is INR "+ profit +" and the Profit Percentage is "+ profit_percent);
//        }
//    }
//}


public class ProfitLossPercentCalculation {
    public static void main(String[] args) {

        double costPrice = 129;
        double sellingPrice = 191;

        double profit = sellingPrice - costPrice;
        double profitPercentage = (profit / costPrice) * 100;

        System.out.printf("The Cost Price is INR %.2f and Selling Price is INR %.2f\n"
                        + "The Profit is INR %.2f and the Profit Percentage is %.2f%%",
                costPrice, sellingPrice, profit, profitPercentage);
    }
}
