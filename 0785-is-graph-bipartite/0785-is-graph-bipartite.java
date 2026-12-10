class Solution {
    public boolean isBipartite(int[][] graph) {
        int n = graph.length;

        int color[] = new int[n];
        boolean [] visited = new boolean[n];


        // intially store the index 0 and now check with 0-[1,2,3]
        for(int i=0;i<n;i++){
            if(!visited[i]){
                visited[i] = true;
                color[i] = 0;

                Queue<Integer> queue = new LinkedList<>();
                // add the first index 0
                queue.offer(i);

                while(!queue.isEmpty()){
                    int top = queue.poll();

                    for(int adj : graph[top]){
                        if(!visited[adj]){
                            visited[adj] = true;
                            color[adj] = 1 - color[top];

                            queue.offer(adj);
                        }else if(color[top] == color[adj]){
                            return false;
                        }
                    }
                }
            }

        }

        return true;
    }
}