class Solution {
    int rSize;
    int cSize;

    int [][] directions = {
        {-1,0},
        {1,0},
        {0,-1},
        {0,1},
    };

    public int largestIsland(int[][] grid) {
        rSize = grid.length;
        cSize = grid[0].length;

        int color  = 2;

        HashMap<Integer,Integer> sizeMap = new HashMap<>();

        // Color the Island in the diffrent color
        for(int i=0;i<rSize;i++){
            for(int j = 0 ;j<cSize;j++){
                if(grid[i][j] == 1){
                    int area = dfs(i,j,grid,color);

                    sizeMap.put(color,area);
                    color++;
                }
            }
        }

        int maxArea = 0;

        for(int key : sizeMap.keySet()){
            maxArea = Math.max(maxArea,sizeMap.get(key));
        }


        for(int i = 0;i<rSize;i++){
            for(int j = 0;j<cSize;j++){
                if(grid[i][j] == 0){
                    Set<Integer> set = new HashSet<>();

                    int total = 1; // calculating the current area an othe 4 directions


                    for (int[] dir : directions){
                        int nr = i + dir[0];
                        int nc = j + dir[1];

                        if(nr >= 0 && nr < rSize && nc >=0 && nc < cSize && grid[nr][nc] > 1){
                            set.add(grid[nr][nc]);
                            // add the all 4 side land
                        }
                    }

                    for(int id : set){
                        total += sizeMap.get(id);
                    }

                    maxArea = Math.max(total,maxArea);
                }
            }
        }

        return maxArea;
    }

    public int dfs(int r,int c,int[][] grid,int color){
        if(r< 0 || r >= rSize || c < 0 || c >= cSize || grid[r][c]!= 1){
            return 0;
        }

        int area = 1; // calculating the current area an othe 4 directions

        grid[r][c] = color;

        for (int[] dir : directions){
            int nr = r + dir[0];
            int nc = c + dir[1];

            area += dfs(nr,nc,grid,color);
        }

        return area;
    }
}