# Minimum Weight Cycle

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-red)

## Problem

Given an undirected and weighted graph represented by an adjacency list  **adj[][][]**, where adj[u] contains pairs [v, w] representing an edge between vertices  **u**  and  **v**  with weight  **w**.

Find the minimum weight cycle in the graph and return its total weight.

 **Note:** The graph is guaranteed to contain at least one cycle.

 **Examples:** 

```
Input: adj[][][] = [[[1, 2], [4, 3]], [[0, 2], [2, 2], [3, 1], [4, 1]], [[1, 2], [3, 4]], [[1, 1], [2, 4]], [[1, 1], [0, 3]]]

Output: 6
Explanation: 

Minimum-weighted cycle is  0 -> 1 -> 4 -> 0 with a total weight of 6(2 + 1 + 3).
```

```
Input: adj[][][] = [[[1, 3], [4, 1]], [[0, 3], [2, 2], [4, 2], [3, 1]], [[1, 2], [3, 3]], [[1, 1], [4, 2], [2, 3]], [[0, 1], [1, 2], [3, 2]]]

Output: 5
Explanation: 

Minimum-weighted cycle is  1 -> 3 -> 4 -> 1 with a total weight of 5(1 + 2 + 2).

```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-09T11:59:47.318Z  

```java
import java.util.*;
import java.io.*;

class Solution {
    public int findMinCycle(ArrayList<ArrayList<ArrayList<Integer>>> adj) {
        int n = adj.size();
        int ans = Integer.MAX_VALUE;

        for (int src = 0; src < n; src++) {
            int[] dist = new int[n];
            int[] parent = new int[n];
            Arrays.fill(dist, Integer.MAX_VALUE / 2);
            Arrays.fill(parent, -1);
            dist[src] = 0;

            PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[0] - b[0]);
            pq.offer(new int[]{0, src});

            while (!pq.isEmpty()) {
                int[] top = pq.poll();
                int d = top[0];
                int u = top[1];

                for (ArrayList<Integer> edge : adj.get(u)) {
                    int v = edge.get(0);
                    int w = edge.get(1);

                    if (dist[u] + w < dist[v]) {
                        dist[v] = dist[u] + w;
                        parent[v] = u;
                        pq.offer(new int[]{dist[v], v});
                    } else if (parent[u] != v && parent[v] != u && parent[v] != -1) {
                        ans = Math.min(ans, dist[u] + dist[v] + w);
                    }
                }
            }
        }

        return ans == Integer.MAX_VALUE ? -1 : ans;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/minimum-weight-cycle/1)