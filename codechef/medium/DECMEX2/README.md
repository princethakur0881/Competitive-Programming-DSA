# DECMEX2

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Decreasing Max (Hard)

 **This is the hard version of the problem. Here, $N \le 5000$.** 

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
- $1 \leq T \leq 1000$
- $2 \leq N \leq 5000$
- $1 \leq A_i \leq N$
- The sum of $N$ over all test cases does not exceed $5000$.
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

**Language:** Python  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-09T16:12:39.364Z  

```py
import sys
import numpy as np
MOD = 998244353

def mul(a, b):
    if len(a) < len(b):
        a, b = b, a
    la = len(a)
    res = np.zeros(la + len(b) - 1, dtype=np.int64)
    for i in range(len(b)):
        bv = int(b[i])
        if bv:
            res[i:i+la] = (res[i:i+la] + a * bv) % MOD
    return res

def main():
    data = sys.stdin.read().split()
    t = int(data[0]); p = 1
    out = []
    for _ in range(t):
        n = int(data[p]); p += 1
        A = [int(x) for x in data[p:p+n]]; p += n
        ng = [-1] * n
        st = []
        for i in range(n - 1, -1, -1):
            while st and A[st[-1]] <= A[i]:
                st.pop()
            ng[i] = st[-1] if st else -1
            st.append(i)
        children = [[] for _ in range(n)]
        for i in range(n):
            if ng[i] != -1:
                children[ng[i]].append(i)
        F = [None] * n
        ans = 1
        for i in range(n):
            Q = np.array([1], dtype=np.int64)
            for c in children[i]:
                Q = mul(Q, F[c])
                F[c] = None
            q0 = int(Q.sum() % MOD)
            if ng[i] == -1:
                ans = ans * q0 % MOD
                continue
            tt = np.empty(len(Q) + 1, dtype=np.int64)
            tt[0] = (-q0) % MOD
            tt[1:] = Q
            b = np.cumsum(tt[:0:-1])[::-1] % MOD
            f = np.empty(len(b) + 1, dtype=np.int64)
            f[0] = q0
            f[1:] = b
            F[i] = f
        out.append(ans % MOD)
    print("\n".join(map(str, out)))

main()
```

---

[View on CodeChef](https://www.codechef.com/problems/DECMEX2)