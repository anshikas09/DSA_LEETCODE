class Solution {
    public boolean possibleBipartition(int n, int[][] dislikes) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for(int i=0;i<=n;i++){
            adj.add(new ArrayList<>());
        }
        for(int i=0;i<dislikes.length;i++){
            int u = dislikes[i][0];
            int v = dislikes[i][1];
            adj.get(u).add(v);
            adj.get(v).add(u);
        }
        int color[] = new int[n+1];
        Arrays.fill(color,-1);
        for(int i=1;i<=n;i++){
            if(color[i]==-1){
                if(!dfs(i,0,adj,color)) return false;
            }
        }
        return true;
    }
    public boolean dfs(int i,int color, ArrayList<ArrayList<Integer>> adj, int []col){
        col[i]=color;
        for(int neigh: adj.get(i)){
            if(col[neigh]==-1){
                if(!dfs(neigh,1-color,adj,col)) return false;
            }else if(col[neigh]==color) return false;
        }
        return true;
    }
}