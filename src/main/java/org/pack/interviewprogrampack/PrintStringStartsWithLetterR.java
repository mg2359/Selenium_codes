package org.pack.interviewprogrampack;

public class PrintStringStartsWithLetterR {
    public static void main(String[] args) {
        String s="RED or BLUE";
        String w="";
        for(int i=0;i<s.length();i++)
        {

            char c=s.charAt(i);
            if(c!=' ')
                w=w+c;
            else {
                if (w.startsWith("R"))
                    System.out.println(w);
                w="";
            }

        }
    }
}
