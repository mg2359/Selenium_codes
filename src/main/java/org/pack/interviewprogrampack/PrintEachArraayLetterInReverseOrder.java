package org.pack.interviewprogrampack;

public class PrintEachArraayLetterInReverseOrder {
    public static void main(String[] args) {
        String [] arr = {"mom26 sound"};
        String rev="";

        for(int i=0;i<arr.length;i++)
        {
            String s=arr[i];

          for(int j=0;j<arr.length;j++) {
               char  c=s.charAt(j);
                rev=c+rev;
          }

       }
        System.out.println(rev);


    }
}
