package org.pack.interviewprogrampack;

import java.util.Arrays;

public class ReverseStringInAlphabeticalOrder {
    public static void main(String[] args) {
        String str="DCFADK";
        String reverse="";
        for(int i=str.length()-1;i>=0;i--)
        {
            reverse=reverse+str.charAt(i);
        }
        System.out.println("reversed string is"+reverse);
        char[] r=reverse.toCharArray();
        //to sort
        Arrays.sort(r);
        //to convert back to string
        String sortedStr = new String(r);
        System.out.println("String after alphabetical reversal  is="+sortedStr);
    }



}
