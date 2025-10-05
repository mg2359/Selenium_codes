package org.pack.interviewprogrampack;

public class CountNumberOfWordsInaString {
    public static void main(String[] args) {

            String s = "MOM OR DAD";
            s += " ";
            String w = "";
            int count = 0;
            for (int i = 0; i < s.length(); i++) {
                char c = s.charAt(i);
                if (c != ' ')
                    w+= c;
                else {

                    count++;
                    w = "";
                }
            }
            System.out.println("no of words=" + count);
        }
    }

