package org.pack.interviewprogrampack;

public class ProgramWhichMovesEachLetterBy2 {
    //such as A becomes C,B becomes D,Y becomes A
    public static void main(String[] args) {
        String s="SIMPLY";
        String res="";
        for(int i=0;i<s.length();i++)
        {
            char c=s.charAt(i);
            if(c=='Y'||c=='y'||c=='Z'||c=='z')
            c-=26;
            c+=2;
            res=res+c;
        }
        System.out.println(res);
    }
}
