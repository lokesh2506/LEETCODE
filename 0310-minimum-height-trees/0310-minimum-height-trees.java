class Solution {
    public List<Integer> findMinHeightTrees(int n, int[][] edges) {
        List<Integer> ans = new ArrayList<>();

        // edge case
        if(n == 1){
            ans.add(0);
            return ans;
        }

        List<List<Integer>> adj = new ArrayList<>();
        int [] degree = new int[n];

        for(int i=0;i<n;i++){
            adj.add(new ArrayList<>());
        }

        // Adjacency List
        for(int edge[] : edges){
            int u = edge[0];
            int v = edge[1];

            adj.get(u).add(v);
            adj.get(v).add(u);

            degree[u]++;
            degree[v]++;
        }

        Queue<Integer> queue = new LinkedList<>();

        // add the leaf nodes 0,2,3
        for(int i=0;i<n;i++){
            if(degree[i] == 1){
                queue.offer(i);
            }
        }


        int remaining = n;

        // A tree can have either:
            // - One centre node.
            // - Two centre nodes.
        while(remaining > 2){
            int size = queue.size();

            // negelation/ deleting the  leaf node utill reach 2 nodes
            remaining -= size;

            for(int i=0;i<size;i++){
                int top = queue.poll();

                for(int neighbor : adj.get(top)){
                    degree[neighbor]--;

                    if(degree[neighbor] == 1){
                        queue.offer(neighbor);
                    }
                }
            }
        }

        while(!queue.isEmpty()){
            ans.add(queue.poll());
        }


        return ans;
    }
}