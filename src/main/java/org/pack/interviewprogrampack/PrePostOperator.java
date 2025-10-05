package org.pack.interviewprogrampack;

public class PrePostOperator {
    public static void main(String[] args) {
        int i=5;
        int j=++i;//i gets increament first

        System.out.println(i);//6
        System.out.println(j);//6


        System.out.println("***************************");
        int x=5;
        int y=x++;

        System.out.println(x);//6
        System.out.println(y);//5
    }
}
