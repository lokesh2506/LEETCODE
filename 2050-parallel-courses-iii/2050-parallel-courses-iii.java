class Solution {
    public int minimumTime(int n, int[][] relations, int[] time) {
        List<List<Integer>> adj = new ArrayList<>();
        int [] indegree = new int[n+1];

        for(int i=0;i<=n;i++){
            adj.add(new ArrayList<>());
        }

        for(int relation[] : relations){
            int u = relation[0];
            int v = relation[1];

            adj.get(u).add(v);
            indegree[v]++;
        }

        Queue<Integer> queue = new LinkedList<>();

        // Step 3: Store completion time of each course
        int[] dp = new int[n + 1];

        for(int i=1;i<=n;i++){

            // Initially, each course needs its own duration
            dp[i] = time[i - 1];

            if(indegree[i] == 0){
                queue.offer(i);
            }
        }

        int ans = 0;

        while(!queue.isEmpty()){
            int top = queue.poll();

            ans = Math.max(ans,dp[top]);

            for(int neighbor : adj.get(top)){
                // Calculate the earliest completion time
                dp[neighbor] = Math.max(dp[neighbor],dp[top] +  time[neighbor-1]);

                indegree[neighbor]--;

                if(indegree[neighbor] == 0){
                    queue.offer(neighbor);
                }
            }
        }

        return ans;
    }
}