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
**Submitted:** 2026-12-09T15:54:35.618Z  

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

```

---

[View on CodeChef](https://www.codechef.com/problems/DECMEX)