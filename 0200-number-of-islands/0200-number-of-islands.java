class Solution {
    int rowSize;
    int colSize;

    boolean visited[][];

    int [] dr = {-1,1,0,0};
    int [] dc = {0,0,-1,1};

    public int numIslands(char[][] grid) {
        rowSize = grid.length;
        colSize = grid[0].length;

        visited = new boolean[rowSize][colSize];

        int count = 0;

        for(int i=0;i<rowSize;i++){
            for(int j=0;j<colSize;j++){
                if(grid[i][j] == '1' && !visited[i][j]){
                    count++;
                    dfs(grid,i,j);
                }
            }
        }
        return count;
    }

    public void dfs(char[][] grid,int i,int j){

        if(i<0 || i>=rowSize || j <0 || j>=colSize || grid[i][j] == '0' ||visited[i][j]){
            return;
        }

        visited[i][j] = true;

        for(int k=0;k<4;k++){
            int nr = i + dr[k];
            int nc = j + dc[k];

            dfs(grid,nr,nc);
        }
    } 
}