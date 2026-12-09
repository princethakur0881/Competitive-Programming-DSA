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