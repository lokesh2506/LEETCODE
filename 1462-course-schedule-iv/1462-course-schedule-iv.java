class Solution {
    public List<Boolean> checkIfPrerequisite(int numCourses, int[][] prerequisites, int[][] queries) {
        List<List<Integer>> adj = new ArrayList<>();
        int[] indegree = new int[numCourses];

        // Step 1: Initialize adjacency list
        for(int i=0;i<numCourses;i++){
            adj.add(new ArrayList<>());
        }

         // Step 2: Build graph and indegree
        for(int pre[] : prerequisites){
            int u = pre[0];
            int v = pre[1];

            adj.get(u).add(v);
            indegree[v]++;
        }

        // Step 3: Create prerequisite matrix
        boolean isPrerequisite[][] = new boolean[numCourses][numCourses];

        // Step 4: Initialize queue
        Queue<Integer> queue = new LinkedList<>();

        for(int i=0;i<numCourses;i++){
            if(indegree[i] == 0){
                queue.offer(i);
            }
        } 


        while(!queue.isEmpty()){
            int top = queue.poll();

            for(int neighbor : adj.get(top)){

                // Current course is a prerequisite of neighbor
                isPrerequisite[top][neighbor] = true;

                // Transfer all previous prerequisites
                // 0->1->2
                // which means 0 -> 2 is also correct
                for (int i = 0; i < numCourses; i++) {
                    if (isPrerequisite[i][top]) {
                        isPrerequisite[i][neighbor] = true;
                    }
                }

                indegree[neighbor]--;

                if(indegree[neighbor] == 0){
                    queue.offer(neighbor);
                }
            }
        }

        List<Boolean> result = new ArrayList<>();

        for(int [] query : queries){
            int u = query[0];
            int v = query[1];

            result.add(isPrerequisite[u][v]);
        }

        return result;

    }
}