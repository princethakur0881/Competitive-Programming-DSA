import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
	 Scanner scanner = new Scanner(System.in); // Create a scanner for input
        int t = scanner.nextInt(); // Read the number of test cases

        while (t-- > 0) {
            int x = scanner.nextInt(); // Read the input value

            // Round the value according to the rules
            if ((x % 10) >= 5) {
                x += (10 - (x % 10)); // Round up
            } else {
                x -= (x % 10); // Round down
            }

            // Output the result
            System.out.println(100 - x);
        }

        scanner.close();

	}
}
