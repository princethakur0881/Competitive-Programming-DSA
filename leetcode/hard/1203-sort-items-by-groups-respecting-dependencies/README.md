# Sort Items by Groups Respecting Dependencies

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-red)

## Problem

There are `n` items each belonging to zero or one of `m` groups where `group[i]` is the group that the `i`-th item belongs to and it's equal to `-1` if the `i`-th item belongs to no group. The items and the groups are zero indexed. A group can have no item belonging to it.

Return a sorted list of the items such that:

- The items that belong to the same group are next to each other in the sorted list.
- There are some relations between these items where beforeItems[i] is a list containing all the items that should come before the i-th item in the sorted array (to the left of the i-th item).

Return any solution if there is more than one solution and return an  **empty list**  if there is no solution.

 

Original
Java
 **Example 1:** 

```
Input: n = 8, m = 2, group = [-1,-1,1,0,0,1,0,-1], beforeItems = [[],[6],[5],[6],[3,6],[],[],[]]
Output: [6,3,4,1,5,2,0,7]

```

 **Example 2:** 

```
Input: n = 8, m = 2, group = [-1,-1,1,0,0,1,0,-1], beforeItems = [[],[6],[5],[6],[3],[],[4],[]]
Output: []
Explanation: This is the same as example 1 except that 4 needs to be before 6 in the sorted list.

```

 

 **Constraints:** 

- 1 <= m <= n <= 3 * 104
- group.length == beforeItems.length == n
- -1 <= group[i] <= m - 1
- 0 <= beforeItems[i].length <= n - 1
- 0 <= beforeItems[i][j] <= n - 1
- i != beforeItems[i][j]
- beforeItems[i] does not contain duplicates elements.

## Solution

**Language:** Java  
**Runtime:** 35 ms (beats 45.38%)  
**Memory:** 73.7 MB (beats 33.55%)  
**Submitted:** 2026-12-03T09:46:23.008Z  

```java
class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) group[i] = m++;
        }

        List<Integer>[] itemGraph = new ArrayList[n];
        List<Integer>[] groupGraph = new ArrayList[m];

        for (int i = 0; i < n; i++) itemGraph[i] = new ArrayList<>();
        for (int i = 0; i < m; i++) groupGraph[i] = new ArrayList<>();

        int[] itemIndegree = new int[n];
        int[] groupIndegree = new int[m];

        for (int v = 0; v < n; v++) {
            for (int u : beforeItems.get(v)) {
                itemGraph[u].add(v);
                itemIndegree[v]++;

                if (group[u] != group[v]) {
                    groupGraph[group[u]].add(group[v]);
                    groupIndegree[group[v]]++;
                }
            }
        }

        List<Integer> itemOrder = topoSort(itemGraph, itemIndegree, n);
        List<Integer> groupOrder = topoSort(groupGraph, groupIndegree, m);

        if (itemOrder.isEmpty() || groupOrder.isEmpty()) return new int[0];

        Map<Integer, List<Integer>> map = new HashMap<>();
        for (int item : itemOrder) {
            map.computeIfAbsent(group[item], k -> new ArrayList<>()).add(item);
        }

        List<Integer> ans = new ArrayList<>();
        for (int g : groupOrder) {
            ans.addAll(map.getOrDefault(g, new ArrayList<>()));
        }

        return ans.stream().mapToInt(i -> i).toArray();
    }

    private List<Integer> topoSort(List<Integer>[] graph, int[] indegree, int n) {
        Queue<Integer> q = new LinkedList<>();
        List<Integer> order = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            if (indegree[i] == 0) q.offer(i);
        }

        while (!q.isEmpty()) {
            int u = q.poll();
            order.add(u);

            for (int v : graph[u]) {
                if (--indegree[v] == 0) q.offer(v);
            }
        }

        return order.size() == n ? order : new ArrayList<>();  
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/sort-items-by-groups-respecting-dependencies/)