class Solution {
    public int closedIsland(int[][] grid) {
        int m =grid.length;
        int n =grid[0].length;
        boolean vis[][]=new boolean[m][n];
        int cnt=0;
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(i==0 || i==m-1 || j==0 || j==n-1){
                    if(grid[i][j]==0 && !vis[i][j]){
                        dfs(i,j,grid,vis);
                    }
                }
            }
        }
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(grid[i][j]==0 && !vis[i][j]){
                    dfs(i,j,grid,vis);
                    cnt++;
                }
            }
        }
        return cnt;
    }
    public void dfs(int r, int c, int[][]grid, boolean[][]vis){
        int m=grid.length;
        int n=grid[0].length;
        if(r<0 || r>=m || c<0 || c>=n) return;
        if(grid[r][c]==1 || vis[r][c]) return ;
        vis[r][c]=true;
        dfs(r-1,c,grid,vis);
        dfs(r+1,c,grid,vis);
        dfs(r,c-1,grid,vis);
        dfs(r,c+1,grid,vis);
    }
}