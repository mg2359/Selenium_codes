package org.pack.interviewprogrampack;

public class CountVowelsAndPrintFactorialForIT {
    public static void main(String[] args) {
        String s="AAEIIIOU"; int count=0; long factorial=1;
        for(int i=0;i<s.length();i++) {
            char c = s.charAt(i);
            char u = Character.toUpperCase(c);

            if (u == 'A')
              count++;
            if(u == 'E')
                count++;
            if( u == 'I')
                count++;
            if(u == 'O')
                count++;
            if(u == 'U')
                count++;

        }
        System.out.println("vowels present  "+count +" are");
        for(int i=1;i<=count;i++)
        {
            factorial*=i;
        }
        System.out.println("factorials of num "+count+" are "+factorial);

    }
}
