package org.pack.interviewprogrampack;

public class LargestOfThreeNumber {
    public static void main(String[] args) {
        int num1=11,num2=12,num3=13;
        if(num1<num2){
            if(num2<num3){
                System.out.print("largest is"+num3);
            }
        }
        if(num2>num1){
            if(num2>num3){
                System.out.print("largest is"+num2);
            }
        }
        if(num1>num2){
            if(num1>num3){
                System.out.print("largest is"+num1);
            }

        }


    }
}
