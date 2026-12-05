class Solution {
           private int timer = 0;
         private int res = 0;
         private int top = 0;



         private void dfs(int u, ArrayList<ArrayList<Integer>> adj, int[] tin,
                          int[] low, int[] st, boolean[] inSt) {
             tin[u] = low[u] = timer++;
             st[top++] = u;
             inSt[u] = true;

             for (int v : adj.get(u)) {
                 if (tin[v] == -1) {
                     dfs(v, adj, tin, low, st, inSt);
                     if (low[v] < low[u]) low[u] = low[v];
                 } else if (inSt[v]) {
                     if (tin[v] < low[u]) low[u] = tin[v];
                 }
             }

             if (low[u] == tin[u]) {
                 res++;
                 while (true) {
                     int v = st[--top];
                     inSt[v] = false;
                     if (v == u) break;
                 }
             }
         }

         public int countSCC(ArrayList<ArrayList<Integer>> adj) {
             int n = adj.size();
             int[] tin = new int[n];
             Arrays.fill(tin, -1);
             int[] low = new int[n];
             int[] st = new int[n];
             boolean[] inSt = new boolean[n];

             timer = 0;
             res = 0;
             top = 0;

             for (int i = 0; i < n; i++) {
                 if (tin[i] == -1) {
                     dfs(i, adj, tin, low, st, inSt);
                 }
             }

             return res;
    }
}