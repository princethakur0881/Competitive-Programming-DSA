# Ancestor Nodes in DAG

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given a Directed Acyclic Graph (DAG) with  **V**  vertices numbered from  **0**  to  **V - 1**, represented as an adjacency list  **adj[][]**, where adj[u] contains all vertices directly reachable from vertex u.

Return a 2D array containing all ancestors of each vertex, sorted in ascending order.

A vertex u is considered an ancestor of vertex v if there exists a directed path from u to v in the graph.

 **Examples:** 

```
Input: adj[][] = [[4], [2], [], [], [1, 3]]

Output: [[], [0, 4], [0, 1, 4], [0, 4], [0]]
Explanation: 
There is no ancestor of 0.
Ancestors of 1 are 0, 4.
Ancestors of 2 are 0, 1, 4.
Ancestors of 3 are 0, 4.
Ancestors of 4 is 0.

```

```
Input: adj[][] = [[1, 2], [2], [3], []]

Output: [[], [0], [0, 1], [0, 1, 2]]
Explanation:
There is no ancestor of 0.
Ancestors of 1 is 0.
Ancestors of 2 are 0, 1.
Ancestors of 3 are 0, 1, 2.
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-06T11:19:20.353Z  

```java
class Solution {
   ArrayList<ArrayList<Integer>> ans;
      private void dfs(int u,int x,boolean[] visited,ArrayList<ArrayList<Integer>> adj)
      {
          for(int v:adj.get(u))
          {
              if(!visited[v])
              {
                  visited[v]=true;
                  ans.get(v).add(x);
                  dfs(v,x,visited,adj);
              }
          }
      }
      public ArrayList<ArrayList<Integer>> findAncestors(
          ArrayList<ArrayList<Integer>> adj) {
          // Code here
          ans=new ArrayList<>();
          int V=adj.size();

          for(int i=0;i<V;i++)ans.add(new ArrayList<>());

          for(int i=0;i<V;i++)
          {
              boolean[] visited=new boolean[V];
              visited[i]=true;
              dfs(i,i,visited,adj);
          }
          return ans;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/ancestor-nodes-in-dag/1)