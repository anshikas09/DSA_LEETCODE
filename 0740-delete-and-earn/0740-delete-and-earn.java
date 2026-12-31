class Solution {
    public int deleteAndEarn(int[] nums) {
        int n=nums.length;
        int max=0;
        for(int i=0;i<n;i++){
            max=Math.max(nums[i],max);
        }
        int[]points=new int[max+1];
        for(int i=0;i<n;i++){
            points[nums[i]]+=nums[i];
        }
        int dp[]=new int[max+1];
        dp[0]=0;
        dp[1]=points[1];
        for(int i=2;i<=max;i++){
            int take=points[i]+dp[i-2];
            int nottake=dp[i-1];
            dp[i]=Math.max(take,nottake);
        }
        return dp[max];
    }

}