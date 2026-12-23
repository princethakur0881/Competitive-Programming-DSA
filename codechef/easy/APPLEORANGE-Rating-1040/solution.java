import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
	Scanner scanner = new Scanner(System.in);
        int t = scanner.nextInt(); // Read the number of test cases
        while (t-- > 0) {
            int n = scanner.nextInt(); // Read the first integer
            int m = scanner.nextInt(); // Read the second integer
            System.out.println(gcd(n, m)); // Output the GCD of n and m
        }
        scanner.close();
    }

    // Method to calculate GCD
    public static int gcd(int a, int b) {
        return b == 0 ? a : gcd(b, a % b);

	}
}
