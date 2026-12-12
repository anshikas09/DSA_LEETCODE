class Solution {
    public int maxAreaOfIsland(int[][] grid) {
        int m=grid.length;
        int n=grid[0].length;
        int max=0;
        boolean[][]vis=new boolean[m][n];
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(grid[i][j]==1 && !vis[i][j]){
                    int area = dfs(i,j,grid,vis);
                    max=Math.max(max,area);
                }
            }
        }
        return max;
    }
    public int dfs(int r, int c, int[][]grid, boolean[][]vis){
        int m = grid.length;
        int n = grid[0].length;
        if(r<0 || r>=m || c<0 || c>=n) return 0;
        if(grid[r][c]==0 || vis[r][c]) return 0;
        vis[r][c]=true;
        int area=1;
        area+=dfs(r-1,c,grid,vis);
        area+=dfs(r+1,c,grid,vis);
        area+=dfs(r,c-1,grid,vis);
        area+=dfs(r,c+1,grid,vis);
        return area;
    }
}