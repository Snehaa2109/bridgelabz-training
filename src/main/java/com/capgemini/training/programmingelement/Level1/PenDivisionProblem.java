package com.capgemini.training.programmingelements;

//Suppose you have to divide 14 pens among 3 students equally. Write a program to find how
//many pens each student will get if the pens must be divided equally. Also, find the remaining
//non-distributed pens.
public class PenDivisionProblem {
    public static void main(String[] args)
    {
        int pens = 14/3;
        int N_D_pens = 14 % 3;
        System.out.println("The Pen Per Student is "+ pens + " and the remaining pen not distributed is "+ N_D_pens);
    }
}
