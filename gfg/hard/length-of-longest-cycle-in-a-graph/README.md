# Longest Cycle in Special Graph

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-red)

## Problem

Given a directed special graph where each vertex has at most one outgoing edge, find the length of the longest cycle in the graph.  The graph is given as adjacency list  **adj[][]**.

Return -1 if the graph contains no cycle.

 **Examples:** 

```
Input: adj[][] = [[5], [0], [4], [1], [6], [6], [3]]

Output: 5
Explanation: The longest cycle in the graph is: 0 -> 5 -> 6 -> 3 -> 1 -> 0.The cycle contains 5 distinct vertices, so its length is 5.
```

```
Input: adj[][] = [[1], [2], [3], [0], [1], [4], [2], [6]]

Output: 4
Explanation: The longest cycle in the graph is: 0 -> 1 -> 2 -> 3 -> 0. Therefore, the longest cycle has length 4.
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-13T16:17:47.107Z  

```java
class Solution {
    public int longestCycle(ArrayList<ArrayList<Integer>> adj) {
  int n = adj.size();

       boolean[] visited = new boolean[n];
       int[] visitId = new int[n];
       int[] depth = new int[n];

       int ans = -1;

       for (int i = 0; i < n; i++) {

           if (visited[i]) {
               continue;
           }

           int node = i;
           int steps = 0;

           // Traverse the current path
           while (node != -1 && !visited[node]) {

               visited[node] = true;
               visitId[node] = i + 1;
               depth[node] = steps;

               steps++;

               // Get the next node
               if (adj.get(node).isEmpty()) {
                   node = -1;
               } else {
                   node = adj.get(node).get(0);
               }
           }

           // Check whether a cycle exists in this traversal
           if (node != -1 && visitId[node] == i + 1) {

               int cycleLength = steps - depth[node];

               ans = Math.max(ans, cycleLength);
           }
       }

       return ans;
        
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/length-of-longest-cycle-in-a-graph/1)