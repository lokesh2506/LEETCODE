class Solution {
    Map<Integer,List<Integer>> adj = new HashMap<>();
    List<Integer> result = new ArrayList<>();

    public int[][] validArrangement(int[][] pairs) {
        Map<Integer,Integer> outdegree = new HashMap<>();
        Map<Integer,Integer> indegree = new HashMap<>();

        // Step 1 : Build a adjaceny map and indegree and outdegree
        for(int pair[] : pairs){
            int u = pair[0];
            int v = pair[1];

            adj.computeIfAbsent(u,k-> new ArrayList<>()).add(v);

            outdegree.put(u,outdegree.getOrDefault(u,0) + 1);      
            indegree.put(v,indegree.getOrDefault(v,0) + 1); 
        }


        // Step 2 : finding the staring point
        int start = pairs[0][0];

        for(int node : outdegree.keySet()){
            int out = outdegree.getOrDefault(node,0);
            int in = indegree.getOrDefault(node,0);

            if(out - in == 1){
                start = node;
                break;
            }
        }

        // Step 3: Apply Hierholzer's Algorithm
        dfs(start);

        //Step 4: Reverse the result
        Collections.reverse(result);

        // Step 5: Convert vertex path into pairs
        int[][] ans = new int[pairs.length][2];
        for(int i =0; i < pairs.length;i++){
            ans[i][0] = result.get(i);
            ans[i][1] = result.get(i+1);
        }

        return ans;
    }

    public void dfs(int node){
        // check that node is available and if available means list need to check should not be empty
        while(adj.containsKey(node) && !adj.get(node).isEmpty()){
            int next = adj.get(node).remove(adj.get(node).size() - 1);

            dfs(next);
        }

        result.add(node);
    }
}