class Solution {
    public int shortestPathBinaryMatrix(int[][] grid) {
        int rSize = grid.length;
        int cSize = grid[0].length;

        int [][] directions = {
            {-1,-1}, {-1,0}, {-1,1},
            {0,-1},     {0,1},
            {1,-1}, {1,0}, {1,1},
        };

        if(grid[0][0] != 0 || grid[rSize-1][cSize-1] != 0){
            return -1;
        }

        Queue<int[]> queue = new LinkedList<>();
        queue.offer(new int[]{0,0});

        grid[0][0] = 1;
        int steps = 0;

        while(!queue.isEmpty()){
            int size = queue.size();

            steps++;

            for(int i=0;i<size;i++){
                int [] top = queue.poll();

                int r = top[0];
                int c = top[1];

                if(r == rSize-1 && c == cSize -1){
                    return steps;
                }

                for(int []dir : directions){
                    int nr = r + dir[0];
                    int nc = c + dir[1];

                    if(nr >= 0 && nr < rSize && nc >=0 && nc < cSize && grid[nr][nc] == 0){
                        grid[nr][nc] = 1;

                        queue.offer(new int[]{nr,nc});
                    }
                }
            }
        }

        return -1;
    }
}