# Undirected Graph Cycle

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given an undirected graph with   V   vertices numbered from   0   to   V - 1 , represented by an adjacency list   adj[][] , where adj[u] contains all vertices adjacent to vertex u, find if the graph contains a cycle.

Return true if the graph contains a cycle; otherwise, return false.

  Note:   The graph may consist of multiple connected components.

 **Examples:** 

```
Input: adj[][] = [[1, 2], [0, 2], [0, 1, 3], [2]]
Output: true
Explanation: 

1 -> 2 -> 0 -> 1 is a cycle.

```

```
Input: adj[][] = [[1], [0, 2], [1, 3], [2]]
Output: false
Explanation: 

No cycle in the graph.

```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-01T17:24:14.538Z  

```java
class Solution {
  boolean dfs(int node,int par,ArrayList<ArrayList<Integer>>adj,boolean[]vis){

       vis[node]=true;

       for(int it:adj.get(node)){

           if(!vis[it]){

         if(dfs(it,node,adj,vis))

         return true;

           }else if(it!=par){

               return true;

           }

       }

       return false;

   }

   public boolean isCycle(ArrayList<ArrayList<Integer>>adj) {

   int V=adj.size();

    boolean[]vis=new boolean[V];

    for(int i=0;i<V;i++){

        if(!vis[i]){

            if(dfs(i,-1,adj,vis)) return true;

        }

    }

    return false; 


    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/detect-cycle-in-an-undirected-graph/1)