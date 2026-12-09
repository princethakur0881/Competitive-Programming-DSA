import java.util.Scanner;

public class Main {
    static final int MOD = 998244353;
    static int N;
    static int[] A;
    static int[][][] memo;

    // Counts valid ways to fill subarray A[l ... r]
    // 'limit' is the active ceiling from an outer promise (N + 1 if none)
    static int countWays(int l, int r, int limit) {
        if (l > r) return 1;
        if (memo[l][r][limit] != -1) return memo[l][r][limit];

        long[] dp = new long[r + 2];
        dp[l] = 1;

        for (int i = l; i <= r; i++) {
            if (dp[i] == 0) continue;

            // Choice 1: Keep original value A[i]
            if (A[i] <= limit) {
                dp[i + 1] = (dp[i + 1] + dp[i]) % MOD;
            }

            // Choice 2: Copy the outer 'limit' value (if active and > A[i])
            if (limit <= N && A[i] < limit) {
                dp[i + 1] = (dp[i + 1] + dp[i]) % MOD;
            }

            // Choice 3: Pick a larger value 'val' from its first occurrence j > i
            boolean[] seen = new boolean[N + 1];
            for (int j = i + 1; j <= r; j++) {
                int val = A[j];
                if (!seen[val]) {
                    seen[val] = true;
                    if (val > A[i] && val < limit) {
                        long insideWays = countWays(i + 1, j - 1, val);
                        dp[j + 1] = (dp[j + 1] + dp[i] * insideWays) % MOD;
                    }
                }
            }
        }

        memo[l][r][limit] = (int) dp[r + 1];
        return memo[l][r][limit];
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) return;

        int T = sc.nextInt();
        while (T-- > 0) {
            N = sc.nextInt();
            A = new int[N];
            for (int i = 0; i < N; i++) {
                A[i] = sc.nextInt();
            }

            memo = new int[N][N][N + 2];
            for (int i = 0; i < N; i++) {
                for (int j = 0; j < N; j++) {
                    for (int k = 0; k <= N + 1; k++) {
                        memo[i][j][k] = -1;
                    }
                }
            }

            System.out.println(countWays(0, N - 1, N + 1));
        }
        sc.close();
    }
}
