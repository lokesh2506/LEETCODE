class Solution {
    int rSize;
    int cSize;

    public int countSubIslands(int[][] grid1, int[][] grid2) {
        rSize = grid1.length;
        cSize = grid1[0].length;


        int count = 0;

        for(int i=0;i<rSize;i++){
            for(int j =0;j<cSize;j++){
                if(grid2[i][j] ==   1){
                    boolean valid  = dfs(i,j,grid1,grid2);

                    if(valid){
                        count++;
                    }
                }
            }
        }
        return count;
    }

    public boolean dfs(int i,int j, int[][]grid1,int [][] grid2){
        if(i<0 || i>= rSize || j<0 || j>=cSize || grid2[i][j] == 0){
            return true;
        }

        grid2[i][j] = 0;

        boolean valid = (grid1[i][j] == 1);

        // Explore al the 4 path

        boolean up = dfs(i-1,j,grid1,grid2);
        boolean down = dfs(i+1,j,grid1,grid2);

        boolean left = dfs(i,j-1,grid1,grid2);
        boolean right = dfs(i,j+1,grid1,grid2);

        return valid && up && down && left && right;
    }
}