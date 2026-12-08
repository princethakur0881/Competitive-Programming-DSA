# Minimum Spanning Tree

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given an undirected, weighted, and connected graph represented by an adjacency list  **adj[][][]**, where adj[u] contains pairs [v, w] representing an edge between vertices  **u**  and  **v**  with weight  **w**.

A Minimum Spanning Tree (MST) is a subset of edges that connects all vertices of the graph without forming any cycle and has the minimum possible total edge weight.

Find the total weight of the Minimum Spanning Tree (MST) using Prim's Algorithm.

 **Examples:** 

```
Input: adj[][][] = [[[1, 5], [2, 1]], [[0, 5], [2, 3]], [[0, 1], [1, 3]]]
 
Output: 4
Explanation:

The MST contains edges (0, 2) with weight 1 and (1, 2) with weight 3. The total weight is 1 + 3 = 4.
```

```
Input: adj[][][] = [[[1, 5]], [[0, 5]]]

 

Output: 5 
Explanation: Only one Spanning Tree is possible which has a weight of 5.
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-08T16:20:39.443Z  

```java
class Solution {
    public int primMST(ArrayList<ArrayList<ArrayList<Integer>>> adj) {
       int V = adj.size();

               boolean[] visited = new boolean[V];

               // Min Heap: {weight, vertex}
               PriorityQueue<int[]> pq = new PriorityQueue<>(
                   (a, b) -> Integer.compare(a[0], b[0])
               );

               // Start from vertex 0
               pq.offer(new int[]{0, 0});

               int mstWeight = 0;

               while (!pq.isEmpty()) {

                   int[] current = pq.poll();

                   int weight = current[0];
                   int node = current[1];

                   // Skip already visited vertices
                   if (visited[node]) {
                       continue;
                   }

                   // Include vertex in MST
                   visited[node] = true;
                   mstWeight += weight;

                   // Explore adjacent vertices
                   for (ArrayList<Integer> edge : adj.get(node)) {

                       int adjNode = edge.get(0);
                       int edgeWeight = edge.get(1);

                       if (!visited[adjNode]) {
                           pq.offer(new int[]{edgeWeight, adjNode});
                       }
                   }
               }

               return mstWeight;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/minimum-spanning-tree/1)