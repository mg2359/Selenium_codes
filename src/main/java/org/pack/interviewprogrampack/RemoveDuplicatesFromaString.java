package org.pack.interviewprogrampack;

import java.util.Scanner;

public class RemoveDuplicatesFromaString {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the String :");
        String str=sc.nextLine();
        char[] chars= str.toCharArray();
        String newCh ="";

        for (int i=0;i<chars.length;i++) {
            boolean dup=false;


            for (int j = 0; j < newCh.length(); j++) {
                if (chars[i] == newCh.charAt(j)) {
                    dup = true;
                    break;
                }
            }

            if(!dup) {
                newCh=newCh+chars[i];
            }
        }
        System.out.println("Original String :"+str);

        System.out.println("String without duplicate :"+newCh);

    }
}

