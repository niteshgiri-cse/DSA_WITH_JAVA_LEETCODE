class Solution {
    public void dfs(char[][] grid,int row,int col,boolean[][] visited){
         int n=grid.length, m=grid[0].length;
        visited[row][col]=true;
        if(row-1>=0 && grid[row-1][col]=='1'&& !visited[row-1][col]) dfs(grid,row-1,col,visited);
        if(row+1<n && grid[row+1][col]=='1' && !visited[row+1][col]) dfs(grid,row+1,col,visited);
        if(col-1>=0 && grid[row][col-1]=='1'&& !visited[row][col-1]) dfs(grid,row,col-1,visited);
        if(col+1<m && grid[row][col+1]=='1' && !visited[row][col+1]) dfs(grid,row,col+1,visited);
    }
    public int numIslands(char[][] grid) {
        int n=grid.length, m=grid[0].length;
        boolean[][] visited=new boolean[n][m];
        int count=0;
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(grid[i][j]=='1' && !visited[i][j]){
                    dfs(grid,i,j,visited);
                    count++;
                }
            }
        }
        return count;
    }
}