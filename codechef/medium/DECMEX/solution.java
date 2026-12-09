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
            a[n + 1] = n + 1; // Virtual ceiling element at n + 1

            // dp[l][r] = ways to form B[l..r-1] given B[r] = A[r] and all B[l..r-1] <= A[r]
            long[][] dp = new long[n + 2][n + 2];

            for (int r = 1; r <= n + 1; r++) {
                dp[r][r] = 1;
                for (int l = r - 1; l >= 1; l--) {
                    long total = 0;

                    // Option 1: B[l] stays A[l] (allowed only if A[l] <= A[r])
                    if (a[l] <= a[r]) {
                        total = (total + dp[l + 1][r]) % MOD;
                    }

                    // Option 2: B[l] copies A[k] from the leftmost unchanged witness k in (l, r]
                    for (int k = l + 1; k <= r; k++) {
                        if (a[l] < a[k] && a[k] <= a[r]) {
                            // B[l+1..k-1] must all be <= A[k], and B[k..r-1] is independent
                            total = (total + dp[l + 1][k] * dp[k][r]) % MOD;
                        }
                    }

                    dp[l][r] = total;
                }
            }

            System.out.println(dp[1][n + 1]);
        }
    }
}
