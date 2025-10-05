package org.pack.interviewprogrampack;

public class PrintStringwithLetterE {
    public static void main(String[] args) {
        String s="my namE is mangesh";
        String w=""; s+=' ';
        for(int i=0;i<s.length();i++)
        {
            char c=s.charAt(i);
            if(c!=' ')
                w+=c;
            else{
                if(w.contains("e"))
                    System.out.println(w);
                w="";
            }
        }

    }
}
