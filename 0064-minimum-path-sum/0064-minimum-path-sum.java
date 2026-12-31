class Solution {
    public int minPathSum(int[][] grid) {
        int n=grid.length;
        int m=grid[0].length;
        int dp[][]=new int[n][m];
        for(int []r : dp) Arrays.fill(r,-1);
        return solve(grid,0,0,n,m,dp);
    }
    public int solve(int[][]grid, int i, int j, int n, int m, int[][]dp){
        if(i<0 || i>=n || j<0 || j>=m) return Integer.MAX_VALUE;
        if(dp[i][j]!=-1) return dp[i][j];
        if(i==n-1 && j==m-1) return grid[i][j];
        int right = solve(grid,i+1,j,n,m,dp);
        int down=solve(grid,i,j+1,n,m,dp);
        return dp[i][j]=grid[i][j]+Math.min(right,down);
    }
}