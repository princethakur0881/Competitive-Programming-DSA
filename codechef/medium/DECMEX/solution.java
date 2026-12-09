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
