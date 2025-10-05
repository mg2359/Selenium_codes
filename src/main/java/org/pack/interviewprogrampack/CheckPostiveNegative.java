package org.pack.interviewprogrampack;

import java.util.Scanner;

public class CheckPostiveNegative {
    public static void main(String[] args) {
        System.out.print("enter any integer number");
        Scanner sc1=new Scanner(System.in);
        int num=sc1.nextInt();
        if(num>0 ){
            System.out.print("positive number");
        }
        else{
            System.out.print("Negative number");
        }

    }
}
