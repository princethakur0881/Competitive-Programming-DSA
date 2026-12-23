import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
	 Scanner scanner = new Scanner(System.in);
        
        int t = scanner.nextInt(); // Read number of test cases
        while (t-- > 0) {
            int n = scanner.nextInt(); // Read n
            int k = scanner.nextInt(); // Read k
            
            // Calculate and print the result
            System.out.println((n / k) * (n / k));
        }
        
        scanner.close();

	}
}
