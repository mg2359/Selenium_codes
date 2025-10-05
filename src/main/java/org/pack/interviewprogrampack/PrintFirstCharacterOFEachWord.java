package org.pack.interviewprogrampack;

public class PrintFirstCharacterOFEachWord {
    public static void main(String[] args) {
        String s="my name is mangesh";String w="";s+=" ";
        for(int i=0;i<s.length();i++)
        {
            char c=s.charAt(i);
            if(c!=' ')
                w+=c;
            else{
                System.out.println(w.charAt(0));
                w="";
            }
        }
    }
}
