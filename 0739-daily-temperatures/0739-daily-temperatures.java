class Solution {
    public int[] dailyTemperatures(int[] temp) {
        Stack<Integer> st= new Stack<>();
        int n=temp.length;
        int ans[]=new int[n];
        for(int i=0;i<n;i++){
            while(!st.isEmpty() && temp[i]>temp[st.peek()]){
                int idx=st.pop();
                ans[idx]=i-idx;
            }
            st.push(i);
        }
        return ans;
    }
}