class Solution {
    Map<String,List<String>> adj = new HashMap<>();
    List<String> ans = new ArrayList<>();

    // Here we dont need a indegree and outdegree because i know starting point
    public List<String> findItinerary(List<List<String>> tickets) {

        // Create a adj 
        for(int i=0;i<tickets.size();i++){
            String u = tickets.get(i).get(0);
            String v = tickets.get(i).get(1);

            adj.computeIfAbsent(u, k -> new ArrayList<>()).add(v);
        }

        //smallest lexical order
        for(String node : adj.keySet()){
            Collections.sort(adj.get(node),Collections.reverseOrder());
            // we need to sort based on the reverse alphabhetic order of the string
            
        }

        dfs("JFK");

        Collections.reverse(ans);

        return ans;
    }

    public void dfs(String node){

        while(adj.containsKey(node) && !adj.get(node).isEmpty()){
            String next = adj.get(node).remove(adj.get(node).size() - 1);

            dfs(next);
        }

        ans.add(node);
    }
}