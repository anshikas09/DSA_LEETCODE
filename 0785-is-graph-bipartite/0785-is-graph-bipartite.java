class Solution {
    public boolean isBipartite(int[][] graph) {
        int n=graph.length;
        int col[]=new int[n];
        Arrays.fill(col,-1);
        for(int i=0;i<n;i++){
            if(col[i]==-1){
                if(!bfs(i,graph,col)) return false;
            }
        }
        return true;
    }
    public boolean bfs(int i, int[][]graph, int[]col){
        Queue<Integer> q = new LinkedList<>();
        q.add(i);
        col[i]=0;
        while(!q.isEmpty()){
            int node=q.poll();
            for(int neigh : graph[node]){
                if(col[neigh]==-1){
                    col[neigh]=1-col[node];
                    q.add(neigh);
                }
                else if(col[neigh]==col[node]) return false;
            }
        }
        return true;
    }
}