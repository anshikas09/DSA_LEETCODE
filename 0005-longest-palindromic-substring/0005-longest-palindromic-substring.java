class Solution {
    public String longestPalindrome(String s) {
        int n=s.length();
        int st=0;
        int max=1;
        for(int i=1;i<n;i++){
            int l=i-1;
            int r=i+1;
            while(l>=0 && r<n && s.charAt(l)==s.charAt(r)){
                if(r-l+1>max){
                    max=r-l+1;
                    st=l;
                }
                l--;
                r++;
            }
            l=i-1;
            r=i;
            while(l>=0 && r<n && s.charAt(l)==s.charAt(r)){
                if(r-l+1>max){
                    max=r-l+1;
                    st=l;
                }
                l--;
                r++;
            }
        }
        return s.substring(st,st+max);
    
    }
}