package org.pack.interviewprogrampack;

public class LogicalOperators {
    public static void main(String[] args) {
        boolean a = true;
        boolean b= false;

        boolean c = a | b;
        System.out.println(c);

        boolean d = a & b;
        System.out.println(d);

        boolean e = !a;
        System.out.println(e);

        boolean g = (!a &b) |  (a &!b);
        System.out.println(g);
    }
}
