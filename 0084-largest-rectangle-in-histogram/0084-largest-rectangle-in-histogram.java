class Solution {
    public int largestRectangleArea(int[] ht) {
        Stack<Integer> st  =new Stack<>();
        int ans=0;
        for(int i=0;i<=ht.length;i++){
            int h = i==ht.length ? 0 : ht[i];
            while(!st.isEmpty() && h < ht[st.peek()]){
                int top =ht[st.pop()];
                int width= st.isEmpty() ? i : i-st.peek()-1;
                ans=Math.max(ans,top*width);
            }
            st.push(i);
        }
        return ans;
    }
}