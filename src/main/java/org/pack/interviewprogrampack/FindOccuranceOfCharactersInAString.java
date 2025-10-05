package org.pack.interviewprogrampack;

public class FindOccuranceOfCharactersInAString {
    public static void main(String[] args) {
        String str="funnny"; int count=0;
        char[] ch=str.toCharArray();
        for(int i=0;i<ch.length;i++){
           for(int j=i+1;j< ch.length;j++)
               if(ch[i]==ch[j]) {
                   count++;
               }
        }
        System.out.println("duplicate character are "+count);

    }
}
