# Distance of Nearest 1 in Grid

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given a binary  **grid[][],**  where each cell contains either 0 or 1, find the distance of the nearest  **1**  for every cell in the grid.
The distance between two cells (i1, j1)  and (i2, j2) is calculated as  **|i1 - i2| + |j1 - j2|.**  
You need to return a matrix of the same size, where each cell (i, j) contains the minimum distance from grid[i][j] to the nearest cell having value 1.

 **Note:** It is guaranteed that there is at least one cell with value 1 in the grid.

 **Examples** 

```
Input: grid[][] = [[0, 1, 1, 0], [1, 1, 0, 0], [0, 0, 1, 1]]
Output: [[1, 0, 0, 1], [0, 0, 1, 1], [1, 1, 0, 0]]
Explanation: The grid is -

- 0's at (0,0), (0,3), (1,2), (1,3), (2,0) and (2,1) are at a distance of 1 from 1's at (0,1), (0,2), (0,2), (2,3), (1,0) and (1,1) respectively.

```

```
Input: grid[][] = [[1, 0, 1], [1, 1, 0], [1, 0, 0]]
Output: [[0, 1, 0], [0, 0, 1], [0, 1, 2]]
Explanation: The grid is -

- 0's at (0,1), (1,2), (2,1) and (2,2) are at a  distance of 1, 1, 1 and 2 from 1's at (0,0), (0,2), (2,0) and (1,1) respectively.

```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-05T12:45:43.260Z  

```java
class Solution {
    public ArrayList<ArrayList<Integer>> nearest(int[][] grid) {
         int[][] result = bfs(grid);

                     ArrayList<ArrayList<Integer>> answer = new ArrayList<>();

                     for (int i = 0; i < result.length; i++) {
                         ArrayList<Integer> list = new ArrayList<>();

                         for (int j = 0; j < result[0].length; j++) {
                             list.add(result[i][j]);
                         }

                         answer.add(list);
                     }

                     return answer;

          }
       static boolean isValid(int row,int col,int rows,int cols){
              return row>=0&&row<rows&&col>=0&&col<cols;
          }
          static record Pair(int row,int col,int dis){}

      static int[][] bfs(int [][] grid){
              Queue<Pair> q = new LinkedList<>();
              int row1 = grid.length;
              int col1 = grid[0].length;
              int[][] ans = new int[row1][col1];
              boolean[][] visited = new boolean[row1][col1];
              for(int i=0;i<row1;i++){
                  for(int j=0;j<col1;j++){
                      if(grid[i][j]==1){
                          visited[i][j] = true;
                          q.add(new Pair(i,j,0));
                          ans[i][j] = 0;

                      }
                  }
              }
      int[] dr = {-1,1,0,0};
              int[] dc = {0,0,-1,1};
              while(!q.isEmpty()){
                  Pair curr = q.poll();
                  int row = curr.row();
                  int col = curr.col();
                  int dis = curr.dis();
                  for(int i=0;i<4;i++){
                      int newRow = row + dr[i];
                      int newCol = col + dc[i];
       if(isValid(newRow,newCol,row1,col1)&&!visited[newRow][newCol]){
                          visited[newRow][newCol] = true;
                          int newDis = dis + 1;
                          ans[newRow][newCol] = newDis;
                          q.add(new Pair(newRow,newCol,newDis));
                      }
                  }
              }
              return ans;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/distance-of-nearest-cell-having-1-1587115620/1)