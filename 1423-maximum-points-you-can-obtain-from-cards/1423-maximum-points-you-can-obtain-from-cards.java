class Solution {
    public int maxScore(int[] cardPoints, int k) {
        int max=0;
        int left=0;
        int n=cardPoints.length;
        for(int i=0;i<k;i++){
            left+=cardPoints[i];
        }
        max=left;
        int right=0;
        int j=n-1;
        for(int i=k-1;i>=0;i--){
            left-=cardPoints[i];
            right+=cardPoints[j];
            j--;
            max=Math.max(max,left+right);
        }
        return max;
    }
}