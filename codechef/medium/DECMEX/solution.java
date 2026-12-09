import java.util.*;

class Codechef {
    static final long MOD = 998244353;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) return;
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            int[] a = new int[n + 2];
            for (int i = 1; i <= n; i++) {
                a[i] = sc.nextInt();
            }
            // Dummy barrier at n + 1 with value larger than any element
            a[n + 1] = n + 1;
            // inner[l][j] = ways to fill a[l+1 ... j-1] with all values <= a[j]
            long[][] inner = new long[n + 2][n + 2];
            for (int j = 1; j <= n + 1; j++) {
                long[] dp = new long[j + 1];
                dp[j] = 1;
                for (int l = j - 1; l >= 1; l--) {
                    long ways = 0;
                    // Case 1: B[l] stays A[l] (must be <= A[j])
                    if (a[l] <= a[j]) {
                        ways = (ways + dp[l + 1]) % MOD;
                    }
                    // Case 2: B[l] takes A[k] from some rightmost witness k in (l, j)
                    for (int k = l + 1; k < j; k++) {
                        if (a[l] < a[k] && a[k] <= a[j]) {
                            ways = (ways + inner[l][k] * dp[k + 1]) % MOD;
                        }
                    }
                    // Case 3: B[l] takes A[j] directly (only if j is a real index <= n)
                    if (j <= n && a[l] < a[j]) {
                        ways = (ways + dp[l + 1]) % MOD;
                    }
                    dp[l] = ways;
                    inner[l - 1][j] = ways;
                }
                if (j == n + 1) {
                    System.out.println(dp[1]);
                }
            }
        }
    }
}
