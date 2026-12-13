class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        List<Integer> ans = new ArrayList<>();
        int n= s.length();
        int m= p.length();
        char[] pp = p.toCharArray();
        Arrays.sort(pp);
        String s1= new String(pp);
        for(int i=0;i<=n-m;i++){
            String str = s.substring(i,i+m);
            char strs[]=str.toCharArray();
            Arrays.sort(strs);
            String s2= new String(strs);
            if(s1.equals(s2)) ans.add(i);
        }
        return ans;
    }
}