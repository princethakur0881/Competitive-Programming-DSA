import java.util.*;

class Codechef {
    static final int MOD = 998244353;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) return;
        int t = sc.nextInt();

        int[] p2 = new int[200005];
        p2[0] = 1;
        for (int i = 1; i < p2.length; i++) {
            p2[i] = (p2[i - 1] * 2) % MOD;
        }

        while (t-- > 0) {
            int n = sc.nextInt();
            int k = sc.nextInt();
            String m = sc.next();
            String y = sc.next();

            int[] b = new int[n];
            boolean[] dep = new boolean[n];
            boolean[] free = new boolean[k];
            int[] rv = new int[k];
            int cnt = 0;
            boolean ok = true;

            for (int r = 0; r < k && ok; r++) {
                int len = (n - 1 - r) / k + 1;
                if (len == 1) {
                    if (y.charAt(r) != '0') ok = false;
                    dep[r] = true;
                    free[r] = true;
                    cnt++;
                    continue;
                }

                int odd = 0;
                for (int c = 1; c < len; c += 2) {
                    int idx = r + c * k;
                    odd ^= y.charAt(idx - k) - '0';
                    b[idx] = odd;
                }

                int even = 0;
                dep[r] = true;
                for (int c = 2; c < len; c += 2) {
                    int idx = r + c * k;
                    even ^= y.charAt(idx - k) - '0';
                    b[idx] = even;
                    dep[idx] = true;
                }

                int last = y.charAt(r + (len - 1) * k) - '0';
                if (len % 2 == 1) {
                    if (odd != last) ok = false;
                    free[r] = true;
                    cnt++;
                } else {
                    rv[r] = even ^ last;
                }
            }

            if (!ok) {
                System.out.println(0);
                continue;
            }

            long ans = 0;
            boolean eq = true;

            for (int i = 0; i < n; i++) {
                int r = i % k;
                int mb = m.charAt(i) - '0';

                if (!dep[i] || !free[r]) {
                    int bit = b[i] ^ (dep[i] ? rv[r] : 0);
                    if (bit < mb) {
                        ans = (ans + p2[cnt]) % MOD;
                        eq = false;
                        break;
                    } else if (bit > mb) {
                        eq = false;
                        break;
                    }
                } else {
                    free[r] = false;
                    cnt--;
                    if (mb == 1) {
                        ans = (ans + p2[cnt]) % MOD;
                    }
                    rv[r] = b[i] ^ mb;
                }
            }

            if (eq) ans = (ans + 1) % MOD;
            System.out.println(ans);
        }
    }
}
