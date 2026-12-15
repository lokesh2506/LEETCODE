class Solution {
    public List<Integer> eventualSafeNodes(int[][] graph) {
        int n = graph.length;

        List<List<Integer>> adj = new ArrayList<>();
        int [] indegree = new int[n];

        for(int i=0;i<n;i++){
            adj.add(new ArrayList<>());
        } 

        for(int i=0;i<n;i++){
            for(int neighbor : graph[i]){
                // reverse v -> u
                adj.get(neighbor).add(i);
                indegree[i]++;
            }
        }

        Queue<Integer> queue = new LinkedList<>();

        for(int i=0;i<n;i++){
            if(indegree[i] == 0){
                queue.offer(i);
            }
        }

        boolean [] safe = new boolean[n];

        while(!queue.isEmpty()){
            int top = queue.poll();
            safe[top] = true;

            for(int neighbor : adj.get(top)){
                indegree[neighbor]--;

                if(indegree[neighbor] == 0){
                    queue.offer(neighbor);
                }
            }
        }

        // Step 4: Collect safe nodes in sorted order
        List<Integer> ans = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            if (safe[i]) {
                ans.add(i);
            }
        }

        return ans;


    }
}