package org.pack.interviewprogrampack;

public class ArrayUpperCaseToLowerCase {
    public static void main(String[] args) {
        String s="MANGO";
        char arr[]=new char[5];

        for(int i=0;i<arr.length;i++)
        {
            if(Character.isUpperCase(arr[i]))
                s+=Character.toLowerCase(arr[i]);

            System.out.println(s);

        }
    }
}
