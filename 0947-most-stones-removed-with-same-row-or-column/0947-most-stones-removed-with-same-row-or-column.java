class Solution {
    public int removeStones(int[][] stones) {
        int n = stones.length;

        Map<Integer,List<Integer>> rowMap = new HashMap<>();
        Map<Integer,List<Integer>> colMap = new HashMap<>();

        for(int i = 0; i < n; i++){
            rowMap.computeIfAbsent(stones[i][0],k-> new ArrayList<>()).add(i);
            colMap.computeIfAbsent(stones[i][1],k-> new ArrayList<>()).add(i);
        }

        boolean [] visited = new boolean[n];
        int connected = 0;

        for(int i =0;i<n;i++){
            if(!visited[i]){
                connected++;
                dfs(i,rowMap,colMap,stones,visited);
            }
        }

        return n - connected;
    }

    public void dfs(int i, Map<Integer,List<Integer>> rowMap, Map<Integer,List<Integer>> colMap,int[][] stones,boolean [] visited){
        visited[i] = true;

        // now we need to visit the adjacency index
        int row = stones[i][0];
        int col = stones[i][1];

        // Visist all the row in the same index
        List<Integer> sameRow = rowMap.get(row);

        if(sameRow != null){
            for(int adj : sameRow){
                if(!visited[adj]){
                    dfs(adj,rowMap,colMap,stones,visited);
                }
            }
        }


        // Visist all the col in the same index
        List<Integer> sameCol = colMap.get(col);

        if(sameCol != null){
            for(int adj : sameCol){
                if(!visited[adj]){
                    dfs(adj,rowMap,colMap,stones,visited);
                }
            }
        }

    }
}