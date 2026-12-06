class Solution {
    public String longestPalindrome(String s) {
        int n=s.length();
        int st=0;
        int max=1;
        for(int i=1;i<n;i++){
            int r=i-1;
            int l=i+1;
            while(r>=0 && l<n && s.charAt(r)==s.charAt(l)){
                if(l-r+1>max){
                    max=l-r+1;
                    st=r;
                }
                l++;
                r--;
            }

            r=i-1;
            l=i;
            while(r>=0 && l<n && s.charAt(r)==s.charAt(l)){
                if(l-r+1>max){
                    max=l-r+1;
                    st=r;
                }
                l++;
                r--;
            }
        }
        return s.substring(st,st+max);
    }
}