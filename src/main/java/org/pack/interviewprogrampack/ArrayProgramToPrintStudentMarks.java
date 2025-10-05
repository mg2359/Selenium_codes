package org.pack.interviewprogrampack;

public class ArrayProgramToPrintStudentMarks {
    public static void main(String[] args) {
        int flag=0;
        String[] names = {"Amit", "Priya", "Rahul", "Sneha", "Karan"};
        int[] marks = {85, 92, 78, 88, 90};
        for(int i=0;i< names.length;i++)
        {
            if(marks[i]>90)
            {
                System.out.println(names[i]+" "+marks[i]);
                flag=1;
            }

        }
        if (flag==0)
            System.out.println("not found");
    }
}