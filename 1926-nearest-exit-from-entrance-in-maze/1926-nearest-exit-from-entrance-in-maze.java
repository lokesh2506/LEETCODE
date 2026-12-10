class Solution {
    public int nearestExit(char[][] maze, int[] entrance) {
        int rSize = maze.length;
        int cSize = maze[0].length;

        int [] dr = {-1,1,0,0};
        int [] dc = {0,0,-1,1};

        Queue<int[]> queue = new LinkedList<>();

        queue.offer(new int[]{entrance[0],entrance[1]});
        maze[entrance[0]][entrance[1]] = '+';

        int steps  = 0;

        while(!queue.isEmpty()){
            int size = queue.size();
            steps++;

            for(int i=0;i<size;i++){
                int top[] = queue.poll();

                int r = top[0];
                int c = top[1];

                for(int k = 0;k < 4;k++){
                    int nr = r + dr[k];
                    int nc = c + dc[k];

                    if(nr >= 0 && nr < rSize && nc >=0 && nc < cSize && maze[nr][nc] == '.'){
                        maze[nr][nc] = '+';

                        // check it is in the border

                        if(nr == 0 || nc == 0 || nr == rSize - 1|| nc == cSize -1){
                            return steps;
                        }

                        queue.offer(new int[]{nr,nc});
                    }
                }
            }
        }

        return -1;
    }
}