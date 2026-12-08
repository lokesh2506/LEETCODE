class Solution {
    int rSize;
    int cSize;

    int [] dr = {-1,1,0,0};
    int [] dc = {0,0,-1,1};

    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        // instead of finding a high -> low 
        // we need to do low -> high
        // add the border and if both visited add that index
        // (2,0) -> (2,1) -> (2,2)
        // (2,4) -> (2,3) -> (2,2)  now add (2,2)

        rSize = heights.length;
        cSize = heights[0].length;

        boolean[][] pacific = new boolean [rSize][cSize];
        boolean[][] atlantic = new boolean [rSize][cSize];

        // Pacific: Left and Top

        // Left column
        for (int i = 0; i < rSize; i++) {
            dfs(i, 0, heights, pacific);
        }

        // Top row
        for (int j = 0; j < cSize; j++) {
            dfs(0, j, heights, pacific);
        }

        // Atlantic: Right and Bottom

        // Right column
        for (int i = 0; i < rSize; i++) {
            dfs(i, cSize - 1, heights, atlantic);
        }

        // Bottom row
        for (int j = 0; j < cSize; j++) {
            dfs(rSize - 1, j, heights, atlantic);
        }



        //  check both pacific and atlantic if both true means add the index
        List<List<Integer>> ans = new ArrayList<>();
        for(int i=0;i<rSize;i++){
            for(int j=0;j<cSize;j++){
                if(pacific[i][j] && atlantic[i][j]){
                    ans.add(Arrays.asList(i,j));
                }
            }
        }

        return ans;
    }


    public void dfs(int i,int j,int [][]heights,boolean [][] visited){
        if(visited[i][j]) return;

        visited[i][j] = true;

        for(int k = 0;k<4;k++){
            int nr = i + dr[k];
            int nc = j + dc[k];

            if(nr < 0 || nr >= rSize || nc < 0 || nc >= cSize){
                continue;
            }

            if(heights[i][j] > heights[nr][nc]){ 
                // we need to check low to high
                continue;
            }

            dfs(nr,nc,heights,visited);
        }
    }
}