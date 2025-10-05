package org.pack.interviewprogrampack;

public class StringUpperCaseToLowerCase {
    public static void main(String[] args) {
        String s="InterViewer";
        String r=" ";               //should iNTERvIWER
        char c;
        for(int i=0;i<s.length();i++)
        {
            c =s.charAt(i);
            if(Character.isUpperCase(c))
                r=r+Character.toLowerCase(c);
            else
                r=r+Character.toUpperCase(c);
        }
        System.out.println(r);
    }
}
