class Solution {
    int rSize,cSize;

    int [] dr = {-1,1,0,0};
    int [] dc = {0,0,-1,1};

    public int numEnclaves(int[][] grid) {
        rSize = grid.length;
        cSize = grid[0].length;

        // left and right boundaries
        for(int i=0;i<rSize;i++){
            if(grid[i][0] == 1){
                dfs(i,0,grid);
            }

            if(grid[i][cSize-1] == 1){
                dfs(i,cSize-1,grid);
            }
        }

        // top and bottom boundaries
        for(int j =0;j<cSize;j++){
            if(grid[0][j] == 1){
                dfs(0,j,grid);
            }

            if(grid[rSize-1][j] == 1){
                dfs(rSize-1,j,grid);
            }
        }

        int remaining = 0;
        for(int i = 0;i<rSize;i++){
            for(int j = 0;j<cSize;j++){
                if(grid[i][j] == 1){
                    remaining++;
                }
            }
        }

        return remaining;
    }

    public void dfs(int i,int j, int[][]grid){
        if(i<0 || i>=rSize || j<0 || j>=cSize || grid[i][j] != 1){
            return;
        }

        grid[i][j] = 2;

        for(int k=0;k<4;k++){
            int nr = i + dr[k];
            int nc = j + dc[k];

            dfs(nr,nc,grid);
        }
    }
}