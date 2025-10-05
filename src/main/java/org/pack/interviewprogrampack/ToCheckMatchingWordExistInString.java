package org.pack.interviewprogrampack;

public class ToCheckMatchingWordExistInString {
    public static void main(String[] args) {
        String s="MOM OR DAD";s+=" ";
        String w="";
        int count=0;
        for(int i=0;i<s.length();i++)
        {
            char c =s.charAt(i);
            if(c!=' ')
                w+=c;
            else {
                if(w.equalsIgnoreCase("OR"))
                 count++;
                w="";
            }
        }
        if(count==0)
            System.out.println("NOT FOUND OR");
        else System.out.println("OR FOUND");
    }
}
