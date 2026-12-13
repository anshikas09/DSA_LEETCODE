class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        Arrays.sort(candidates);
        int n = candidates.length;
        solve(0,candidates,target,ans,new ArrayList<>());
        return ans;
    }
    public void solve(int idx, int[]arr, int t, List<List<Integer>> ans, List<Integer> temp){
        int n=arr.length;
        if(t<0) return;
        if(t==0){
            ans.add(new ArrayList<>(temp));
            return;
        }
        for(int i=idx;i<n;i++){
            if(i>idx && arr[i]==arr[i-1]) continue;
            if(arr[i]>t) break;
            temp.add(arr[i]);
            solve(i+1,arr,t-arr[i],ans,temp);
            temp.remove(temp.size()-1);
        }
    }
}