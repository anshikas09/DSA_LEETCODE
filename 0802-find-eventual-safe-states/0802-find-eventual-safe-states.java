class Solution {
    public List<Integer> eventualSafeNodes(int[][] graph) {
        List<List<Integer>> adj= new ArrayList<>();
        int n = graph.length;
        for(int i=0;i<n;i++) adj.add(new ArrayList<>());
        for(int i=0;i<n;i++){
            for(int j=0;j<graph[i].length;j++){
                int u=i;
                int v=graph[i][j];
                adj.get(v).add(u);
            }
        }
        Queue<Integer> q = new LinkedList<>();
        int indeg[]=new int[n];
        for(int i=0;i<graph.length;i++){
            for(int neigh : adj.get(i)) indeg[neigh]++;
        }

        List<Integer> ans = new ArrayList<>();
        for(int i=0;i<n;i++){
            if(indeg[i]==0) q.add(i);
        }
        while(!q.isEmpty()){
            int node = q.poll();
            ans.add(node);
            for(int neigh : adj.get(node)){
                indeg[neigh]--;
                if(indeg[neigh]==0) q.add(neigh);
            }
        }
        Collections.sort(ans);
        return ans;
    }
}