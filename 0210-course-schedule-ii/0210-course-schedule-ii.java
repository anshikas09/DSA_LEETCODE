class Solution {
    public int[] findOrder(int n, int[][] prereq) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for(int i=0;i<n;i++){
            adj.add(new ArrayList<>());
        }
        for(int i=0;i<prereq.length;i++){
            int u = prereq[i][0];
            int v = prereq[i][1];
            adj.get(v).add(u);
        }
        int indeg[]=new int[n];
        Queue<Integer> q =  new LinkedList<>();
        for(int i=0;i<n;i++){
            for(int neigh: adj.get(i)){
                indeg[neigh]++;
            }
        }
        for(int i=0;i<n;i++){
            if(indeg[i]==0) q.add(i);
        }
        ArrayList<Integer> ans = new ArrayList<>();
        while(!q.isEmpty()){
            int node = q.poll();
            ans.add(node);
            for(int neigh : adj.get(node)){
                indeg[neigh]--;
                if(indeg[neigh]==0) q.add(neigh);
            }
        }
        int []arr= new int [n];
        for(int i=0;i<ans.size();i++){
            arr[i]=ans.get(i);
        }
        return ans.size() != n ? new int[0] :arr;
    }
}