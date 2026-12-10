class Solution {
    public int makeConnected(int n, int[][] connections) {
        if(connections.length < n - 1){
            return -1;
        }

        List<List<Integer>> adj = new ArrayList<>();

        for(int i=0;i<n;i++){
            adj.add(new ArrayList<>());
        }

        // create a adjacency list
        for(int[]con : connections){
            int u = con[0];
            int v = con[1];

            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        boolean [] visited = new boolean[n];

        int connected = 0;

        for(int i=0;i<n;i++){
            if(!visited[i]){
                connected++;
                dfs(i,visited,adj);
            }
        }


        return connected - 1;
    }

    public void dfs(int i,boolean [] visited, List<List<Integer>> adj){
        Queue<Integer> queue = new LinkedList<>();
        queue.offer(i);

        visited[i] = true;

        while(!queue.isEmpty()){
            int top = queue.poll();

            for(int adjNode : adj.get(top)){
                if(!visited[adjNode]){

                    visited[adjNode] = true;
                    queue.offer(adjNode);
                }
            }
        }
    }
}