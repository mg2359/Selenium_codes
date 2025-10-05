package org.pack.interviewprogrampack;

public class ArrayProgramToSortPositiveNegativeNumbers {
    public static void main(String[] args) {
        int[] arr = {7, -3, 5, 6, 1};
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > 0)
                System.out.println(arr[i]);
        }
        for (int i = 0; i < arr.length; i++) { 
            if (arr[i] < 0)
                System.out.println(arr[i]);
        }

    }
}