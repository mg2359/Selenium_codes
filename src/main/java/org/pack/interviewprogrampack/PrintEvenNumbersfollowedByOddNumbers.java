package org.pack.interviewprogrampack;

public class PrintEvenNumbersfollowedByOddNumbers {
    public static void main(String[] args) {
 int arr[]={2,3,5,6,7,9};
 for(int i=0;i<arr.length;i++)
    {
     if(arr[i]%2==0)
       System.out.print(arr[i]);
    }
 for(int i=0;i<arr.length;i++)
    {
        if(arr[i]%2!=0)
            System.out.print(arr[i]);
    }




    }
}
