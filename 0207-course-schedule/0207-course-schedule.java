class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        // adjacency
        Map<Integer,List<Integer>> adj = new HashMap<>();

        // Indegree
        Map<Integer,Integer> indegree = new HashMap<>();

        for(int [] preq : prerequisites){
            int course = preq[0];
            int prerequisite = preq[1];

            if(!adj.containsKey(prerequisite)){
                adj.put(prerequisite, new ArrayList<>());
            }

            adj.get(prerequisite).add(course);


            if(!indegree.containsKey(course)){
                indegree.put(course,0);
            }

            if(!indegree.containsKey(prerequisite)){
                indegree.put(prerequisite,0);
            }

            indegree.put(course,indegree.get(course)+1);

        }  
        // for missing 
        for (int i = 0; i < numCourses; i++) {
            adj.putIfAbsent(i, new ArrayList<>());
            indegree.putIfAbsent(i, 0);
        }


        Queue<Integer> queue = new LinkedList<>();

        for(int key : indegree.keySet()){
            if(indegree.get(key) == 0){
                queue.offer(key);
            }
        } 


        int count = 0;
        while(!queue.isEmpty()){
            int top = queue.poll();
            count++;

            // we need to -1 for thr nighbours
            for(int neighbour : adj.get(top)){

                indegree.put(neighbour,indegree.get(neighbour)-1);

                if(indegree.get(neighbour) == 0){
                    queue.offer(neighbour);
                }
            }
        }

        return count == numCourses;
    }
}