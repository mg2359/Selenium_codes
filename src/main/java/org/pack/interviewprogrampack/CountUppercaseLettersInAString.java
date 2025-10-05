package org.pack.interviewprogrampack;

public class CountUppercaseLettersInAString {
    public static void main(String[] args) {
        String s="CHH atra pati";

        int count=0,count1=0;
        for(int i=0;i<s.length();i++)
        {
            char c=s.charAt(i);
            if(Character.isUpperCase(c))
                count++;
            if (Character.isLowerCase(c))

                    count1++;

           // count1=s.length()-count;
        }
        System.out.println("upper"+ +count);
        System.out.println("Lower"+ +count1);
    }
}
