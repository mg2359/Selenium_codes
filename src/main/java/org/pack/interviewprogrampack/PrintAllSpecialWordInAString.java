package org.pack.interviewprogrampack;

public class PrintAllSpecialWordInAString {
    public static void main(String[] args) {
        String s="MOM OR DAD";s+=" ";
    String w="";

   for(int i=0;i<s.length();i++)
   {
       char c =s.charAt(i);
       if(c!=' ')
           w+=c;
       else{
           char f=w.charAt(0);
           char l=w.charAt(w.length()-1);
          if(l==f)
              System.out.println(w);
           w="";

       }
   }

    }
}
