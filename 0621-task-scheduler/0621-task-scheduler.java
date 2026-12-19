class Solution {
    public int leastInterval(char[] tasks, int n) {
        HashMap<Character,Integer> mp = new HashMap<>();
        for(int i=0;i<tasks.length;i++) mp.put(tasks[i],mp.getOrDefault(tasks[i],0)+1);
        int max=0;
        int cnt=0;
        for(int x : mp.values()){
            if(x>max){
                max=x;
                cnt=1;
            }else if(x==max) cnt++;
        }
        int interval=(max-1)*(n+1)+cnt;
        return Math.max(tasks.length,interval);
        
    }
}