class Solution {
    public int maxProfit(int[] prices) {
        int n=prices.length;
        int pro=0;
        int buy= prices[0];
        for(int i=1;i<n;i++){
            pro=Math.max(pro,prices[i]-buy);
            buy = Math.min(buy, prices[i]);
        }
        return pro;
    }
}