# Euler Circuit and Path

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

An Eulerian Path is a path in a graph that visits every edge exactly once. An Eulerian Circuit is an Eulerian Path that starts and ends at the same vertex.

Given an undirected graph represented by an adjacency list  **adj[][]**, where adj[i] contains all vertices connected to vertex i by an edge, determine whether the graph contains an Eulerian Path or an Eulerian Circuit.

- Return 2 if the graph contains an Eulerian Circuit.
- Return 1 if the graph contains an Eulerian Path but not an Eulerian Circuit.
- Return 0 if the graph contains neither.

 **Examples** 

```
Input: adj[][] = [[1, 2], [0, 2], [0, 1]]

Output: 2
Explanation: Following is an eulerian circuit in the mentioned graph: 1 -> 2 -> 0 -> 1
```

```
Input: adj[][] = [[1, 2], [0], [0]]

Output: 1
Explanation: Following is an eulerian path in the mentioned graph: 1 -> 0 -> 2
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-16T18:10:44.127Z  

```java
class Solution {
    public int isEulerCircuit(ArrayList<ArrayList<Integer>> adj) {
int V = adj.size();
       boolean[] visited = new boolean[V];

       int start = -1;
       int oddCount = 0;

       // Find a vertex with at least one edge
       for (int i = 0; i < V; i++) {
           if (adj.get(i).size() > 0) {
               start = i;
           }

           if (adj.get(i).size() % 2 != 0) {
               oddCount++;
           }
       }

       // No edges: Euler Circuit
       if (start == -1) {
           return 2;
       }

       // Check connectivity using DFS
       dfs(start, adj, visited);

       for (int i = 0; i < V; i++) {
           if (adj.get(i).size() > 0 && !visited[i]) {
               return 0;
           }
       }

       // Determine Euler Path or Circuit
       if (oddCount == 0) {
           return 2;
       }

       if (oddCount == 2) {
           return 1;
       }

       return 0;
   }

   private void dfs(int node,
                    ArrayList<ArrayList<Integer>> adj,
                    boolean[] visited) {

       visited[node] = true;

       for (int neighbor : adj.get(node)) {
           if (!visited[neighbor]) {
               dfs(neighbor, adj, visited);
           }
       }
        
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/euler-circuit-and-path/1)