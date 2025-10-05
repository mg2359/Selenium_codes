package org.pack.interviewprogrampack;

import org.testng.annotations.Test;

public class ReverseEachWordOfString {


        @Test
        public static void CheckReverse() {
            String input = "Hello World from Java";
            String reversed = reverseWords(input);
            System.out.println("Reversed: " + reversed);
        }

        public static String reverseWords(String sentence) {
            String[] words = sentence.split(" ");
            String result = "";

            for (String word : words) {
                char[] chars = word.toCharArray();
                String reversedWord = "";

                for (int i = chars.length - 1; i >= 0; i--) {
                    reversedWord += chars[i]; // Concatenate characters in reverse
                }

                result += reversedWord + " ";
            }

            return result.trim();
        }
}



