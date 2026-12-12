class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        List<Integer> ans = new ArrayList<>();

        int n = s.length();
        int m = p.length();

        char[] arr = p.toCharArray();
        Arrays.sort(arr);
        String str = new String(arr);

        for(int i = 0; i <= n-m; i++) {

            String sub = s.substring(i, i+m);

            char[] temp = sub.toCharArray();
            Arrays.sort(temp);

            String check = new String(temp);

            if(check.equals(str)) {
                ans.add(i);
            }
        }

        return ans;
    }
}