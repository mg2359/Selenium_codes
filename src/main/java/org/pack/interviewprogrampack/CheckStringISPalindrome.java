package org.pack.interviewprogrampack;

public class CheckStringISPalindrome {
    public static void main(String[] args) {
        String s="malyalam";
        String r="";
        for(int i=s.length()-1;i>=0;i--)
        {
            char c =s.charAt(i);
            r=c+r;
        }
        if(s.equalsIgnoreCase(r))
            System.out.println("string is palindrome");
        else
        System.out.println("string is not a palindrome");

    }
}
