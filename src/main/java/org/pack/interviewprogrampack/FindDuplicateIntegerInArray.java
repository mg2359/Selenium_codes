package org.pack.interviewprogrampack;

public class FindDuplicateIntegerInArray {
    public static void main(String[] args) {
        int[] arr = {30, 20, 50, 60, 40, 20, 10};
       for(int i=0;i<arr.length-1;i++)
       {
        for(int j=i+1;j< arr.length;j++)
        {
           if(arr[i]==arr[j])
               System.out.println("duplicate found"+arr[i]);
        }
       }
    }
}

