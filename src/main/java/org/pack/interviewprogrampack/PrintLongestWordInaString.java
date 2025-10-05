package org.pack.interviewprogrampack;

public class PrintLongestWordInaString {
    public static void main(String[] args) {
        String s="my namE is mangesh";String lw="";
        String w=""; s+=' ';
        for(int i=0;i<s.length();i++)
        {
            char c=s.charAt(i);
            if(c!=' ')
                w+=c;
            else{
                if(w.length()>lw.length())
                    lw=w;

                w="";
            }
        }
        System.out.println(lw+"is longest word");
    }
}
