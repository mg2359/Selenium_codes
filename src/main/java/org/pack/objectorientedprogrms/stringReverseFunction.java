package org.pack.objectorientedprogrms;

public class  stringReverseFunction {
    public static void main (String[] args) throws java.lang.Exception
    {
        String str =reverseFunction("OH MY GOD");
        System.out.println(str);

    }
     static String reverseFunction(String str)
    {

        String reverse="";
        for(int i=0;i<str.length();i++)
        {
            reverse=str.charAt(i)+reverse;
        }
        return reverse;
    }
}
