import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{ static final long MOD = 998244353L;
	public static void main (String[] args) throws java.lang.Exception
	{
	 Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            int[] arr = new int[n + 1];
            for (int i = 1; i <= n; i++) arr[i] = sc.nextInt();

            long[] dp = new long[n + 1];
            dp[arr[n]] = 1; // Base case: last element

            for (int i = n - 1; i >= 1; i--) {
                long[] nextDp = new long[n + 1];

                for (int m = 1; m <= n; m++) {
                    if (dp[m] == 0) continue;

                    if (arr[i] >= m) {
                        
                        nextDp[arr[i]] = (nextDp[arr[i]] + dp[m]) % MOD;
                    } else {
                        // Walk right until we see 'm', counting running max updates
                        int curMax = arr[i];
                        long ways = 1;
                        for (int j = i + 1; j <= n; j++) {
                            if (arr[j] > curMax) {
                                curMax = arr[j];
                                ways++;
                            }
                            if (arr[j] == m) break;
                        }
                        nextDp[m] = (nextDp[m] + dp[m] * ways) % MOD;
                    }
                }
                dp = nextDp;
            }

            long ans = 0;
            for (int m = 1; m <= n; m++) ans = (ans + dp[m]) % MOD;
            System.out.println(ans);
	}

	}
}
