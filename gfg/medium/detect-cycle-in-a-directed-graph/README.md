# Directed Graph Cycle

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given a directed graph with  **V**  vertices, numbered from 0 to V - 1, represented by an adjacency list  **adj[][]**, where adj[u] contains all vertices reachable from vertex u through a directed edge, check whether the graph contains a cycle.

Return true if cycle exists, otherwise; return false.

 **Note:** The graph may have multiple connected components. Self-loops are allowed, but repeated edges are not allowed.

 **Examples:** 

```
Input: adj[][] = [[1], [2], [0, 3], []]

Output: true
Explanation: The diagram clearly shows a cycle 0 -> 1 -> 2 -> 0.
```

```
Input: adj[][] = [[1, 2], [2], [3], []]

Output: false
Explanation: The graph does not contain any cycle.
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-04T13:13:52.189Z  

```java
class Solution {
    public boolean isCyclic(ArrayList<ArrayList<Integer>> adj) {
        int n = adj.size();
               int[] indegree = new int[n]; 
               for(int i = 0;i< n ;i++){
                   for(int v : adj.get(i)){
                       indegree[v]++; 
                   }
               }
               Queue<Integer> Q = new LinkedList<>();
               for(int i=0;i<n;i++){
                   if(indegree[i]==0){
                       Q.add(i);
                   }
               }
               int cnt = 0;
               while(Q.size()>0){
                   int f = Q.poll();
                   cnt++;
                   for(int v : adj.get(f)){
                       indegree[v]--;
                       if(indegree[v]==0){
                           Q.add(v);
                       }
                   }
               }
               return (cnt==n) ? false : true;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/detect-cycle-in-a-directed-graph/1)