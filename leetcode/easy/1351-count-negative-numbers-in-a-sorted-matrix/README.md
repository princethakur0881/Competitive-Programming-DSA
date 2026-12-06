# Count Negative Numbers in a Sorted Matrix

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a `m x n` matrix `grid` which is sorted in non-increasing order both row-wise and column-wise, return  *the number of  **negative**  numbers in*  `grid`.

 

Original
Java
 **Example 1:** 

```
Input:int[][] grid = new int[][]{{4, 3, 2, -1}, {3, 2, 1, -1}, {1, 1, -1, -2}, {-1, -1, -2, -3}};Output: 8
Explanation: There are 8 negatives number in the matrix.

```

 **Example 2:** 

```
Input:int[][] grid = new int[][]{{3, 2}, {1, 0}};Output: 0

```

 

 **Constraints:** 

- m == grid.length
- n == grid[i].length
- 1 <= m, n <= 100
- -100 <= grid[i][j] <= 100

 

 **Follow up:**  Could you find an `O(n + m)` solution?

## Solution

**Language:** Java  
**Runtime:** 0 ms (beats 100.00%)  
**Memory:** 46.7 MB (beats 30.34%)  
**Submitted:** 2026-12-06T11:00:56.697Z  

```java
class Solution {
    public int countNegatives(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
int row =0;
int col =m-1;
int count=0;
while(row<n && col>=0){
    if(grid[row][col]<0){
        count+=(n-row);col--;
    }
    else{
        row++;
    }
}
return count;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/count-negative-numbers-in-a-sorted-matrix/)