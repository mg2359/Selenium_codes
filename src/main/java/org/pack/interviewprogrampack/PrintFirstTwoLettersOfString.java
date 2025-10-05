package org.pack.interviewprogrampack;

public class PrintFirstTwoLettersOfString {
    public static void main(String[] args) throws InterruptedException {
        String s="my name is mangesh";
        String w=""; s+=' ';
        for(int i=0;i<s.length();i++)
        {
            char c=s.charAt(i);
            if(c!=' ')
                w+=c;
            else{
                Thread.sleep(2000);
                System.out.println(w.substring(0,2));
                w="";
            }

        }

    }
}
