package org.pack.objectorientedprogrms;

public class CountCharactersInString {
    static int countChar(String str,char ch){
        int count=0;
        for (char c:str.toCharArray()){
            if (c==ch)
             count++;
        }
        return count;
    }

    public static void main(String[] args) {
      // int count= new  countChar("OH MY GOD","");
       // System.out.println(count);

    }

}
