class Solution {
    public int minimumOperations(int[] nums, int start, int goal) {
        Queue<int[]>q=new LinkedList<>();
        boolean vis[]=new boolean[1001];
        int n=nums.length;
        int min=0;
        q.add(new int[]{start,0});
        if (start >= 0 && start <= 1000) {
            vis[start] = true;
        }
        while(!q.isEmpty()){
            int []curr=q.poll();
            int x = curr[0];
            int ops=curr[1];
            
            for(int num : nums){
                int[]next={x+num,x-num,x^num};
                for(int node : next){
                    if(node==goal) return ops+1;
                    if(node>=0 && node <=1000 && !vis[node]){
                        q.add(new int[]{node,ops+1});
                        vis[node]=true;
                    }
                }
            }
            
        }
        return -1;
    }
}