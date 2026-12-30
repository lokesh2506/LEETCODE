class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {
        List<List<int[]>> adj = new ArrayList<>();

        for(int i=0;i<=n;i++){
            adj.add(new ArrayList<>());
        }

        // Build the Adjacency List
        for(int time[] : times){
            int u = time[0];
            int v = time[1];

            int cost = time[2];

            adj.get(u).add(new int[]{v,cost});
        }

        int[] dist = new int[n+1];
        Arrays.fill(dist,Integer.MAX_VALUE);

        PriorityQueue<int[]> pq = new PriorityQueue<>((a,b)-> Integer.compare(a[1],b[1]));

        dist[k] = 0;
        pq.offer(new int[]{k,0});


        while(!pq.isEmpty()){
            int curr[] = pq.poll();
            
            int node = curr[0];
            int weight = curr[1];

            if(weight > dist[node]){
                continue;
            }

            for(int neighbor[] : adj.get(node)){
                int next = neighbor[0];
                int nxtWeight = neighbor[1];

                int totalWeight = nxtWeight + weight;

                if(totalWeight < dist[next]){
                    dist[next] = totalWeight;
                    pq.offer(new int[]{next,totalWeight});
                }
            } 
            
        }

        // find maximum weight

        int maxTime  = 0;

        for(int i=1;i<=n;i++){
            if(dist[i] == Integer.MAX_VALUE){
                return -1;
            }

            maxTime = Math.max(maxTime, dist[i]);
        }

        return maxTime;

    }
}