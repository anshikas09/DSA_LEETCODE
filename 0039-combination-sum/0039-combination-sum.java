class Solution {
    public List<List<Integer>> combinationSum(int[] arr, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        Arrays.sort(arr);
        int n = arr.length;
        solve(0,n,ans,target,new ArrayList<>(),arr);
        return ans;
    }
    private void solve(int idx,int n , List<List<Integer>> ans, int t, List<Integer> temp,int[]arr){
        if(t<0) return;
        if(t==0){
            ans.add(new ArrayList<>(temp));
            return;
        }
        for(int i=idx;i<n;i++){
            temp.add(arr[i]);
            solve(i,n,ans,t-arr[i],temp,arr);
            temp.remove(temp.size()-1);
        }
    }
}