import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
	BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        String s = br.readLine();
        String t = br.readLine();

        if (s != null && t != null && s.contains(t)) {
            System.out.println("YES");
        } else {
            System.out.println("NO");
        }

	}
}
