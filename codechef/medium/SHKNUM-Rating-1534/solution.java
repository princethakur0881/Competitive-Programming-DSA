import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
 static List<Long> good = new ArrayList<>();

    // Method to initialize the 'good' list with valid numbers
    static void init() {
        for (int i = 0; i <= 30; ++i) {
            for (int j = i + 1; j <= 30; ++j) {
                long x = (1L << i) + (1L << j); // Shift and add bits
                if (x <= 2000000000) {
                    good.add(x);
                }
            }
        }
    }

    // Method to get the absolute value of an integer
    static int absi(int x) {
        return (x < 0 ? -x : x);
    }

    public static void main(String[] args) throws java.lang.Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        init(); // Initialize the 'good' list
        int t = Integer.parseInt(br.readLine()); // Read number of test cases

        while (t-- > 0) {
            int n = Integer.parseInt(br.readLine()); // Read input number
            int ans = Integer.MAX_VALUE;

            for (long value : good) {
                ans = Math.min(ans, absi((int) (value - n)));
            }

            System.out.println(ans);
	}
    }
}
