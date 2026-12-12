class Solution {
    public List<Boolean> checkIfPrerequisite(int num, int[][] prereq, int[][] queries) {
        List<List<Integer>> adj = new ArrayList<>();
        for(int i=0;i<num;i++) adj.add(new ArrayList<>());
        for(int i=0;i<prereq.length;i++){
            int u = prereq[i][0];
            int v = prereq[i][1];
            adj.get(u).add(v);
        }
        int n=prereq.length;
        Queue<Integer> q= new LinkedList<>();
        int []indeg=new int[num];
        for(int i=0;i<num;i++){
            for(int neigh : adj.get(i)){
                indeg[neigh]++;
            }
        }
        for(int i=0;i<num;i++){
            if(indeg[i]==0) q.add(i);
        }
        boolean [][]pre= new boolean[num][num];
        while(!q.isEmpty()){
            int node = q.poll();
            for(int neigh : adj.get(node)){
                pre[node][neigh]=true;
                for(int i=0;i<num;i++){
                    if(pre[i][node]){
                        pre[i][neigh]=true;
                    }
                }
                indeg[neigh]--;
                if(indeg[neigh]==0) q.add(neigh);
            }
        }

        List<Boolean> ans = new ArrayList<>();
        for(int i=0;i<queries.length;i++){
            int u = queries[i][0];
            int v = queries[i][1];
            ans.add(pre[u][v]);
        }
        return ans;
    }
}