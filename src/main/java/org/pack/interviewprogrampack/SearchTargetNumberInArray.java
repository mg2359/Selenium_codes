package org.pack.interviewprogrampack;

public class SearchTargetNumberInArray {
    public static void main(String[] args) {
        int[] arr={2,6,7,8,9,18};
        int target=17;
        boolean flag=false;
        for(int i=0;i< arr.length;i++) {

            if(arr[i]==target) {
                flag = true;
                System.out.println("target found");
                break;
            }
        }

            if(flag!=true)
            {
                System.out.println("target NOT found");
            }
    }
}
