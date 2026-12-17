# Graph is Tree or Not

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given an undirected graph with **V**  vertices numbered from  **0**  to  **V - 1**  and an edge list  **edges[][]**, where each edge is represented as [u, v], indicating an edge between vertices u and v, check whether the graph is a tree.

Return true if the graph is a tree; otherwise, return false.

 **Note:**  The input graph can have self-loops and multiple edges.

 **Examples:** 

```
Input: V = 4, edges = [[0, 1], [0, 2], [1, 2], [2, 3]]
 
Output: false
Explanation: The graph contains a cycle, therefore it is not a tree.

```

```
Input: V = 4, edges = [[0, 1], [1, 2], [2, 3]]
 
Output: true
Explanation: Every node is connected and the graph has no cycles, so it is a tree.

```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-17T16:54:43.670Z  

```java
class Solution {
    public boolean isTree(int V, int[][] edges) {
       if (edges.length != V - 1)
                  return false;


              int[] parent = new int[V];
              int[] rank = new int[V];

              for (int i = 0; i < V; i++)
                  parent[i] = i;


              for (var edge : edges)
              {
                  int u = edge[0];
                  int v = edge[1];

                  if (!unionSets(u, v, parent, rank))
                      return false;
              }

              return true;
          }

          boolean unionSets(int u, int v, int[] parent, int[] rank)
        {
            int pu = findParent(u, parent);
            int pv = findParent(v, parent);


            if (pu == pv)
                return false;


            if (rank[pu] < rank[pv])
                parent[pu] = pv;
            else if (rank[pu] > rank[pv])
                parent[pv] = pu;
            else
            {
                parent[pv] = pu;
                rank[pu]++;
            }

            return true;
        }

        int findParent(int node, int[] parent)
        {
            if (parent[node] == node)
                return node;

            return parent[node] = findParent(parent[node], parent);
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/is-it-a-tree/1)