# Shortest Cycle

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-red)

## Problem

Given an undirected graph with  **V**  vertices numbered from 0 to V-1, represented by a 2D adjacency list  **adj[][]**, where adj[i] contains all vertices adjacent to vertex i.

Find the length of the shortest cycle in the graph. If the graph does not contain any cycle, return -1.

 **Note:** A cycle is a path that starts and ends at the same vertex without repeating any edge or vertex (except the start/end vertex). The shortest cycle is the one with the minimum number of edges.

 **Examples:** 

```
Input: adj[][] = [[5, 6], [5, 6, 4], [6, 3], [2, 4], [3, 1], [0, 1], [0, 1, 2]]

Output: 4
Explanation: Possible cycles are: 
0 -> 5 -> 1 -> 6 -> 0 (length = 4)
1 -> 4 -> 3 -> 2 -> 6 -> 1 (length = 5)
The smallest one is 0 -> 5 -> 1 -> 6 -> 0, with length 4. 
```

```
Input: adj[][] = [[5, 6], [2, 4, 5, 6], [1, 6, 3], [2, 4], [1, 3], [0, 1], [0, 1, 2]]

Output: 3
Explanation: Possible cycles include:
1 -> 2 -> 6 -> 1 (length = 3)
1 -> 2 -> 3 -> 4 -> 1 (length = 4)
0 -> 5 -> 1 -> 6 -> 0 (length = 4)
The smallest one is 1 -> 2 -> 6 -> 1, with length 3.
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-10T15:54:33.334Z  

```java
class Solution {
    public int shortCycle(ArrayList<ArrayList<Integer>> adj) {
      int V = adj.size();
          int minCycle = Integer.MAX_VALUE;

          // Run BFS starting from every vertex
          for (int start = 0; start < V; start++) {
              int[] dist = new int[V];
              int[] parent = new int[V];
              Arrays.fill(dist, -1);
              Arrays.fill(parent, -1);

              Queue<Integer> q = new LinkedList<>();
              dist[start] = 0;
              q.offer(start);

              while (!q.isEmpty()) {
                  int u = q.poll();

                  for (int v : adj.get(u)) {
                      if (dist[v] == -1) {
                          dist[v] = dist[u] + 1;
                          parent[v] = u;
                          q.offer(v);
                      } else if (parent[u] != v) {
                          // Found a cycle back to an already visited node
                          minCycle = Math.min(minCycle, dist[u] + dist[v] + 1);
                      }
                  }
              }
          }

          return (minCycle == Integer.MAX_VALUE) ? -1 : minCycle;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/shortest-cycle/1)