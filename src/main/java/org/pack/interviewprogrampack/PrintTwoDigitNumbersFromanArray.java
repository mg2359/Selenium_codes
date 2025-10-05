package org.pack.interviewprogrampack;

public class PrintTwoDigitNumbersFromanArray {
    public static void main(String[] args) {
        int arr[]={8,34,7,56,9};
        for(int i=0; i<arr.length;i++)
        {
            if(arr[i]>9&&arr[i]<100)
                System.out.println("double digit numbers are"+arr[i]);
        }
    }
}
