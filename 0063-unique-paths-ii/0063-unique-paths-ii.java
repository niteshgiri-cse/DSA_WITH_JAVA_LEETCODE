class Solution {
    public int helper(int row,int col,int m,int n,int[][]grid,int[][]dp){
        if(row>=m || col>=n) return 0;
        if(grid[row][col]==1) return 0;
         if(row==m-1 && col==n-1) return 1;
        if(dp[row][col]!=-1) return dp[row][col];
        int down=helper(row+1,col,m,n,grid,dp);
        int right=helper(row,col+1,m,n,grid,dp);
        return dp[row][col]=down+right;
    }
    public int uniquePathsWithObstacles(int[][] grid) {
         int m=grid.length;
         int n=grid[0].length;
         if(grid[0][0]==1) return 0;
         int[][] dp=new int[m][n];
         for(int[] d: dp) Arrays.fill(d,-1);
        return helper(0,0,m,n,grid,dp);
    }
}