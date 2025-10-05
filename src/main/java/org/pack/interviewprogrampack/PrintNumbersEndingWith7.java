package org.pack.interviewprogrampack;

public class PrintNumbersEndingWith7 {
    public static void main(String[] args) {
        int arr[]={3,77,37,82,55};
        for(int i=0;i<arr.length;i++)
        {
            if(arr[i]%10==7)
            System.out.println(arr[i]);


        }


    }
}
