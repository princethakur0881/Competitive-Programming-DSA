import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{    static final long MOD = 998244353L;

    public static void main(String[] args) throws java.lang.Exception {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) return;
        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            int[] arr = new int[n + 1];
            for (int i = 1; i <= n; i++) arr[i] = sc.nextInt();
            long[] dp = new long[n + 1];
            dp[arr[n]] = 1;
            for (int i = n - 1; i >= 1; i--) {
                long[] nextDp = new long[n + 1];

                for (int v = 1; v <= n; v++) {
                    if (dp[v] == 0) continue;

                    nextDp[arr[i]] = (nextDp[arr[i]] + dp[v]) % MOD;
                    int curMax = Math.max(arr[i], v);
                    if (curMax != arr[i]) {
                        nextDp[curMax] = (nextDp[curMax] + dp[v]) % MOD;
                    }
                    for (int j = i + 2; j <= n; j++) {
                        if (arr[j] > curMax) {
                            curMax = arr[j];
                            nextDp[curMax] = (nextDp[curMax] + dp[v]) % MOD;
                        }
                    }
                }
                dp = nextDp;
            }
            long ans = 0;
            for (int v = 1; v <= n; v++) ans = (ans + dp[v]) % MOD;
            System.out.println(ans);
        }
    }
}
