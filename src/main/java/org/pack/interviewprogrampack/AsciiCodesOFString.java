package org.pack.interviewprogrampack;

import org.testng.annotations.Test;

public class AsciiCodesOFString {
    @Test
    public void CheckAscii()
    {
        String s="CHHatrapti";
        for(int i=0;i<s.length();i++)
        {
            char c = s.charAt(i);
            System.out.println(c + "  " + (int) c);
        }
    }

}
