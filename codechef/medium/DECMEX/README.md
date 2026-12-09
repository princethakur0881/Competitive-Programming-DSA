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
**Submitted:** 2026-12-09T15:56:35.435Z  

```java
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

```

---

[View on CodeChef](https://www.codechef.com/problems/DECMEX)