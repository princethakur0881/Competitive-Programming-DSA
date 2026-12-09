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
**Submitted:** 2026-12-09T16:19:55.484Z  

```java
import java.util.Scanner;
import java.util.*;
import java.lang.*;

public class Main {
    static final long MOD = 998244353L;
   public static void main(String[] args) throws java.lang.Exception {
        Scanner sc = new Scanner(System.in);
      int t = sc.nextInt();
        StringBuilder sb = new StringBuilder();
        while (t-- > 0) {
            int n = sc.nextInt();
            int[] a = new int[n];
            for (int i = 0; i < n; i++) {
               
                a[i] = sc.nextInt();
            }
       
            int[] ng = new int[n];
            int[] stack = new int[n];
            int sp = 0;
            for (int i = n - 1; i >= 0; i--) {
                while (sp > 0 && a[stack[sp - 1]] <= a[i]) sp--;
                ng[i] = sp > 0 ? stack[sp - 1] : -1;
                stack[sp++] = i;
            }
            List<List<Integer>> children = new ArrayList<>();
            for (int i = 0; i < n; i++) children.add(new ArrayList<>());
            for (int i = 0; i < n; i++) {
                if (ng[i] != -1) children.get(ng[i]).add(i);
            }

            int L = n + 2;
            long[][] m = new long[n][];
            long ans = 1;
            for (int i = 0; i < n; i++) {
                long[] q = new long[L];
                q[0] = 1;
                for (int c : children.get(i)) {
                    q = mul(q, m[c], L);
                    m[c] = null;
                }
                if (ng[i] == -1) {
                    ans = ans * q[0] % MOD;
                    continue;
                }
                long[] res = new long[L];
                long[] S = new long[L];
                long run = 0;
                for (int d = 0; d < L; d++) {
                    run = (run + q[d]) % MOD;
                    S[d] = run;
                }
                res[0] = (2 * q[0] + q[1]) % MOD;
                for (int e = 1; e < L; e++) {
                    res[e] = S[Math.min(e + 1, L - 1)];
                }
                m[i] = res;
            }
            sb.append(ans % MOD).append("\n");
        }
        System.out.print(sb);
    }
    static long[] mul(long[] x, long[] y, int L) {
        long[] r = new long[L];
        for (int i = 0; i < L; i++) {
            if (x[i] == 0) continue;
            long xv = x[i];
            for (int j = 0; i + j < L; j++) {
                if (y[j] == 0) continue;
                r[i + j] = (r[i + j] + xv * y[j]) % MOD;
            }
        }
        return r;
    }
}

```

---

[View on CodeChef](https://www.codechef.com/problems/DECMEX)