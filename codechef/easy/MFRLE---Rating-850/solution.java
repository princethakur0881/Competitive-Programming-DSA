import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
	    Scanner sc = new Scanner(System.in);
	    String s = sc.nextLine();
	 if (s == null) return;

        int[] freq = new int[26];

        // Count frequencies of alphabetic characters (case-insensitive)
        for (int i = 0; i < s.length(); i++) {
            char ch = Character.toLowerCase(s.charAt(i));
            if (ch >= 'a' && ch <= 'z') {
                freq[ch - 'a']++;
            }
        }

        int maxFreq = 0;
        char result = ' ';

        // Iterate from 'a' to 'z' so ties naturally favor the alphabetically first letter
        for (int i = 0; i < 26; i++) {
            if (freq[i] > maxFreq) {
                maxFreq = freq[i];
                result = (char) ('a' + i);
            }
        }

        if (maxFreq > 0) {
            System.out.println(result);
        }
    
	}
}
