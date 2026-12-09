# DECMEX

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Decreasing Max (Easy)

 **This is the easy version of the problem. Here, $N \le 500$.** 

You are given an array $A$ of $N$ integers.

For each $i = N, N - 1, \ldots, 1$,  **in this order**, you perform the following operation:

- Choose an integer $K$ such that $1 \leq K \leq N - i + 1$.
- Replace $A_i$ with $\max(A_i, A_{i+1}, \ldots, A_{i+K-1})$.

Find the number of different arrays $A$ that can be obtained at the end. Since the answer can be large, output it modulo $998244353$.

### Input Format
- The first line of input will contain a single integer $T$, denoting the number of test cases.
- Each test case consists of two lines of input. The first line of each test case contains a single integer $N$ — the length of the array. The second line contains $N$ space-separated integers $A_1, A_2, \ldots, A_N$.
### Output Format

For each test case, output on a new line the number of different arrays that can be obtained at the end, modulo $998244353$.

### Constraints
- $1 \leq T \leq 250$
- $2 \leq N \leq 500$
- $1 \leq A_i \leq N$
- The sum of $N$ over all test cases does not exceed $500$.
### Sample 1:
Input
Output

```
3
3
1 2 3
3
3 1 2
4
2 2 3 1

```

```
5
2
4

```

### Explanation:

 **Test case $1$:**  $A_3$ stays $3$, and $A_2$ becomes $2$ or $3$. When $A_1$ is processed, $A_2$ already holds its new value:

- if $A_2 = 2$, then $A_1$ can become $1$, $2$ or $3$;
- if $A_2 = 3$, then $A_1$ can become $1$ or $3$.

So the possible arrays are $[1, 2, 3]$, $[2, 2, 3]$, $[3, 2, 3]$, $[1, 3, 3]$ and $[3, 3, 3]$.

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-09T16:10:58.904Z  

```java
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

```

---

[View on CodeChef](https://www.codechef.com/problems/DECMEX)