class Solution {
    public int countSubIslands(int[][] grid1, int[][] grid2) {
        int m = grid2.length;
        int n = grid2[0].length;
        boolean[][]vis = new boolean[m][n];
        int cnt=0;
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(grid2[i][j]==1 && !vis[i][j]){
                    if(dfs(i,j,grid1,grid2,vis)) {
                        cnt++;
                    }
                }
            }
        }
        return cnt;
    }
    public boolean dfs(int r, int c, int[][]g1, int [][]g2, boolean[][]vis){
        int m=g2.length;
        int n=g2[0].length;
        if(r<0 || r>=m || c<0 || c>=n) return true;
        if(g2[r][c]==0 || vis[r][c]) return true;
        vis[r][c]=true;
        boolean valid =(g1[r][c]==1);
        boolean up = dfs(r-1,c,g1,g2,vis);
        boolean down = dfs(r+1,c,g1,g2,vis);
        boolean left = dfs(r,c-1,g1,g2,vis);
        boolean right = dfs(r,c+1,g1,g2,vis);
        return valid && up && down && left && right;
    }
}