class Solution {
    public List<String> findAllRecipes(String[] recipes, List<List<String>> ingredients, String[] supplies) {
        HashMap<String, List<String>> adj = new HashMap<>();
        HashMap<String,Integer> indeg = new HashMap<>();
        int n= recipes.length;
        for(int i=0;i<n;i++){
            String v = recipes[i];
            for(int j=0;j<ingredients.get(i).size();j++){
                String u = ingredients.get(i).get(j);
                if(!adj.containsKey(u)){
                    adj.put(u,new ArrayList<>());
                }
                adj.get(u).add(v);
            }
        }
        for(int i=0;i<n;i++){
            indeg.put(recipes[i],ingredients.get(i).size());
        }
        Queue<String> q = new LinkedList<>();
        for(String supply : supplies){
            q.add(supply);
        }
        List<String> ans = new LinkedList<>();
        while(!q.isEmpty()){
            String node = q.poll();
            if(!adj.containsKey(node)) continue;
            for(String neigh : adj.get(node)){
                indeg.put(neigh,indeg.get(neigh)-1);
                if(indeg.get(neigh)==0){
                    ans.add(neigh);
                    q.add(neigh);
                }
            }
        }
        return ans;
    }
}