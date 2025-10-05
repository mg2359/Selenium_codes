package org.pack.interviewprogrampack;

import java.util.Scanner;

public class CheckEvenOddNumber {
    public static void main(String[] args) {
      System.out.print("enter any integer number");
      Scanner sc1=new Scanner(System.in);
      int num=sc1.nextInt();
      if(num%2==0){
          System.out.print("Given number is even");
      }
      else {
          System.out.print("number is odd");
      }




    }

}
