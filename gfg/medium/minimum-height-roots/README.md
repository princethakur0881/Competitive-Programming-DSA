# Minimum Height Roots

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given an undirected graph with tree characteristics, consisting of  **V**  vertices numbered from  **0**  to **V-1**, represented by an adjacency list  **adj[][]**, where adj[u] contains all vertices connected to vertex u.

Any vertex can be chosen as the root of the tree. Find all the vertices that, when chosen as the root, result in the minimum possible height of the tree.

 **Note:**  The height of a rooted tree is defined as the maximum number of edges on the path from the root to any leaf node. Return the resulting vertices in any order.

 **Examples:** 

```
Input: adj[][] = [[2], [2], [0, 1, 3], [2, 4], [3]]
   
Output: [2, 3]
Explanation: If we choose vertices 2 or 3 as the root, the resulting tree has the minimum possible height, which is 2.
  

```

```
Input: adj[][] = [[1, 2, 3], [0], [0], [0]]
   
Output: [0]
Explanation: Only vertex 0 as root gives the minimum possible height, which is 1.
  
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-12T17:35:17.923Z  

```java
class Solution {
    public ArrayList<Integer> minHeightRoot(ArrayList<ArrayList<Integer>> adj) {
       int v = adj.size();

              ArrayList<Integer> result = new ArrayList<>();

              if (v == 1) {
                  result.add(0);
                  return result;
              }

              int[] degree = new int[v];
              Queue<Integer> queue = new LinkedList<>();

              for (int i = 0; i < v; i++) {
                  degree[i] = adj.get(i).size();

                  if (degree[i] == 1) {
                      queue.offer(i);
                  }
              }

              int remaining = v;

              while (remaining > 2) {
                  int size = queue.size();
                  remaining -= size;

                  for (int i = 0; i < size; i++) {
                      int node = queue.poll();

                      for (int neighbour : adj.get(node)) {
                          degree[neighbour]--;

                          if (degree[neighbour] == 1) {
                              queue.offer(neighbour);
                          }
                      }
                  }
              }

              while (!queue.isEmpty()) {
                  result.add(queue.poll());
              }

              return result;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/minimum-height-roots/1)