package org.pack.interviewprogrampack;

import java.util.Arrays;

public class anagramMethod {
    public static void main(String[] args) {
        String s1 = "SILENT";
        String s2 = "LISTEN";
        System.out.println("anagram using arrays " + anagramMethod.AnagramUingAarrays(s1, s2));
    }

    public static boolean AnagramUingAarrays(String str1, String str2) {
        char[] arr1 = str1.toCharArray();
        char[] arr2 = str2.toCharArray();
        Arrays.sort(arr1);
        Arrays.sort(arr2);
        return Arrays.equals(arr1, arr2);
    }



}
