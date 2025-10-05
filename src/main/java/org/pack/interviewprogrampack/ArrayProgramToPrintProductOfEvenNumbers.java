package org.pack.interviewprogrampack;

public class ArrayProgramToPrintProductOfEvenNumbers {
    public static void main(String[] args) {
        int[] arr={3,5,18,4,7};

        double prod=1;
        for(int i=0;i< arr.length;i++)
        {
            if(arr[i]%2==0)
             prod=prod*arr[i];
        }
        System.out.print(prod);

    }
}
