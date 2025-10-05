package org.pack.interviewprogrampack;

public class SwapTwoNumbers  {
    public static void main(String[] args) {
        int num1=12,num2=13;
        System.out.print("before swapping numbers are" +num1+" and" +num2);
        int temp;
        temp=num1;
        num1=num2;
        num2=temp;
        System.out.print("After   swapping numbers are" +num1+" and" +num2);

    }
}
