package org.pack.interviewprogrampack;

public class PrintStringWithoutWhiteSpace {
    public static void main(String[] args) {
        String str="Chh atra pati";
        String r="";
        for(int i=0;i<str.length();i++)
        {
         char c=str.charAt(i);
         r=r.trim();
         //if(!Character.isWhitespace(c))
             r=r+c;
        }
        System.out.print(r);
    }
}
