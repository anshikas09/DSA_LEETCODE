class Solution {
    public int numPairsDivisibleBy60(int[] time) {
        HashMap<Integer,Integer> mp = new HashMap<>();
        int cnt=0;
        for(int i=0;i<time.length;i++){
            int rem=time[i]%60;
            int req=(60-rem)%60;
            cnt+=mp.getOrDefault(req,0);
            mp.put(rem,mp.getOrDefault(rem,0)+1);
        }
        return cnt;
    }
}