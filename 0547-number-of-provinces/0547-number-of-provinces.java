class Solution {
    public int findCircleNum(int[][] isConnected) {
        int size = isConnected.length;

        boolean visited [] = new boolean[size];

        int count =0;
        for(int i=0;i<size;i++){
            if(!visited[i]){
                count++;
                dfs(i,visited,isConnected);
            }
        }

        return count;
    }

    public void dfs(int i,boolean [] visited, int[][]isConnected){
        visited[i] = true;

        for(int j=0;j<isConnected[i].length;j++){
            if(!visited[j] && isConnected[i][j] == 1){
                dfs(j,visited,isConnected);
            }
        }
    }
}