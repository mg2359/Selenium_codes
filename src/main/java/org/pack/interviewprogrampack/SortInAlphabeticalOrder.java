package org.pack.interviewprogrampack;

import java.util.Arrays;

public class SortInAlphabeticalOrder {
    public static void main(String[] args) {
        String str = "SCFDAK";

        // Convert the string to a char array
        char[] chars = str.toCharArray();

        // Sort the char array alphabetically
        Arrays.sort(chars);

        // Convert back to string
        String sortedStr = new String(chars);

        System.out.println("Original string: " + str);
        System.out.println("Alphabetically sorted string: " + sortedStr);
    }
}

