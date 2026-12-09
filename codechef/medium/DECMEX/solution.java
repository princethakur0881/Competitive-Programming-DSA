import java.util.*;

class Codechef {
    static final long MOD = 998244353;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) return;
        int t = sc.nextInt();
        
        while (t-- > 0) {
            int n = sc.nextInt();
            int[] a = new int[n + 1];
            for (int i = 1; i <= n; i++) {
                a[i] = sc.nextInt();
            }

            long[] dp = new long[n + 1];
            dp[a[n]] = 1; // Base case: last element

            for (int i = n - 1; i >= 1; i--) {
                long[] nextDp = new long[n + 1];
                for (int m = 1; m <= n; m++) {
                    if (dp[m] == 0) continue;

                    if (a[i] >= m) {
                        // A[i] becomes the new suffix maximum
                        nextDp[a[i]] = (nextDp[a[i]] + dp[m]) % MOD;
                    } else {
                        // Walk right until we see 'm', counting running max updates
                        int curMax = a[i];
                        long ways = 1;
                        for (int j = i + 1; j <= n; j++) {
                            if (a[j] > curMax) {
                                curMax = a[j];
                                ways++;
                            }
                            if (a[j] == m) break;
                        }
                        nextDp[m] = (nextDp[m] + dp[m] * ways) % MOD;
                    }
                }
                dp = nextDp;
            }

            long ans = 0;
            for (int m = 1; m <= n; m++) {
                ans = (ans + dp[m]) % MOD;
            }
            System.out.println(ans);
        }
    }
}
