# Reachable Rooms

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-red)

## Problem

Given a directed graph with  **n**  rooms and unidirectional gates represented by a 2D array  **gates[][]**, where each gate connects one room to another, find the number of rooms that are reachable from all other rooms.

A room is considered  **reachable**  from another room if there exists a direct gate or a path consisting of one or more gates connecting them.

Return the total number of rooms that can be reached from every other room.

 **Examples:** 

```
Input: n = 5, gates[][] = [[1, 2], [2, 3], [3, 4], [4, 3], [5, 4]]
Output: 2
Explanation: Vertices 3 and 4 are reachable from all rooms.
 
Rooms 3 and 4 form a cycle, so each of them is reachable from the other. Also, rooms 1, 2, and 5 can reach this group of rooms. 
```

```
Input: n = 2, gates[][] = [[1, 2]]
Output: 1
Explanation: There is a directed gate from room 1 to room 2. Therefore, room 2 is reachable from every other room, whereas room 1 is not reachable from room 2. Hence, the answer is 1.
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-14T10:05:10.413Z  

```java
class Solution {
   private void dfs(int node, int[] vis, List<Integer>[] adj) {
              Deque<Integer> stack = new ArrayDeque<>();
              stack.push(node);
              vis[node] = 1;

              while (!stack.isEmpty()) {
                  int currNode = stack.pop();

                  for (int neighbor : adj[currNode]) {
                      if (vis[neighbor] == 0) {
                          stack.push(neighbor);
                          vis[neighbor] = 1;
                      }
                  }
              }
          }

          private int dfsCount(int node, int[] vis, List<Integer>[] adj) {
              Deque<Integer> stack = new ArrayDeque<>();
              stack.push(node);
              vis[node] = 1;
              int count = 0;

              while (!stack.isEmpty()) {
                  int currNode = stack.pop();
                  count++;

                  for (int neighbor : adj[currNode]) {
                      if (vis[neighbor] == 0) {
                          stack.push(neighbor);
                          vis[neighbor] = 1;
                      }
                  }
              }

              return count;
          }

          private int findMotherVertex(int V, List<Integer>[] adj) {
              int[] vis = new int[V + 1];
              int motherVertex = 0;

              for (int i = 1; i <= V; i++) {
                  if (vis[i] == 0) {
                      dfs(i, vis, adj);
                      motherVertex = i;
                  }
              }

              Arrays.fill(vis, 0);
              dfs(motherVertex, vis, adj);

              for (int i = 1; i <= V; i++) {
                  if (vis[i] == 0) return -1;
              }

              return motherVertex;
          }

          public int reachableRooms(int n, int[][] gates) {
   
              @SuppressWarnings("unchecked")
              List<Integer>[] adj = new ArrayList[n + 1];
              @SuppressWarnings("unchecked")
              List<Integer>[] adjT = new ArrayList[n + 1];

              for (int i = 1; i <= n; i++) {
                  adj[i] = new ArrayList<>();
                  adjT[i] = new ArrayList<>();
              }

              for (int[] gate : gates) {
                  int u = gate[0];
                  int v = gate[1];
                  adj[u].add(v);
                  adjT[v].add(u);
              }

              int motherVertex = findMotherVertex(n, adjT);
              if (motherVertex == -1) return 0;

              int[] vis = new int[n + 1];
              return dfsCount(motherVertex, vis, adj);
      
        
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/kill-captain-america0228/1)