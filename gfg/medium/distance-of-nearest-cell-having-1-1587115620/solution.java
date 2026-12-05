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