# Count Paths Between Two Vertices

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given a Directed Acyclic Graph (DAG) with  **V** vertices numbered from  **0**  to **V - 1**, represented by an adjacency list  **adj[][]**, where adj[i] contains all vertices reachable from vertex i through a directed edge.

You are also given two vertices  **u**  and  **v**, count the total number of distinct paths from vertex u to vertex v. If no path exists between vertex u and vertex v, return 0.

 **Note:**  Since the number of distinct paths can be very large, return modulo 109 + 7.

 **Examples:** 

```
Input: adj[][] = [[1, 2, 4], [3, 4], [4], [2], []], u = 0, v = 4
Output: 4
Explanation: 

There are 4 paths from 0 to 4.
0 -> 4
0 -> 1 -> 4
0 -> 2 -> 4
0 -> 1 -> 3 -> 2 -> 4.

```

```
Input: adj[][] = [[1, 3], [2, 3], [3], []], u = 0, v = 3
Output: 3
Explanation:

There are 3 paths from 0 to 3.
0 -> 3
0 -> 1 -> 3
0 -> 1 -> 2 -> 3.

```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-11-30T14:24:46.439Z  

```java
class Solution {

      private static final int MOD = 1000000007;



      // Function to count paths between two vertices in a directed acyclic graph

      public int countPaths(ArrayList<ArrayList<Integer>> adj, int u, int v) {

          int V = adj.size();

          // dp[i] stores the number of paths from vertex i to destination v

          int[] dp = new int[V];

          Arrays.fill(dp, -1);



          return dfs(u, v, adj, dp);

      }



      private int dfs(int curr, int dest, ArrayList<ArrayList<Integer>> adj, int[] dp) {

          // Base case: reached the destination vertex

          if (curr == dest) {

              return 1;

          }



          // Return the already computed result if visited before

          if (dp[curr] != -1) {

              return dp[curr];

          }



          long totalPaths = 0;



          // Explore all directed neighbors

          for (int neighbor : adj.get(curr)) {

              totalPaths = (totalPaths + dfs(neighbor, dest, adj, dp)) % MOD;

          }



          // Memoize and return the result

          return dp[curr] = (int) totalPaths;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/possible-paths-between-2-vertices-1587115620/1)