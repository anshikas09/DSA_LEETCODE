class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        Arrays.sort(candidates);
        int n = candidates.length;
        solve(candidates,n,0,target,ans,new ArrayList<>());
        return ans;
    }
    public void solve(int[]arr, int n, int idx, int t, List<List<Integer>> ans, ArrayList<Integer>temp){
        if(t<0) return;
        if(t==0){
            ans.add(new ArrayList<>(temp));
            return;
        }
        for(int i=idx; i<n; i++){
            temp.add(arr[i]);
            solve(arr,n,i,t-arr[i],ans,temp);
            temp.remove(temp.size()-1);
        }
    }
}