class Solution {
    public int[][] highestPeak(int[][] isWater) {
        int rSize = isWater.length;
        int cSize = isWater[0].length;

        int [] dr = {-1,1,0,0};
        int [] dc = {0,0,-1,1};

        Queue<int[]> queue = new LinkedList<>();

        for(int i=0;i<rSize;i++){
            for(int j=0;j<cSize;j++){
                if(isWater[i][j] == 1){
                    isWater[i][j] = 0;
                    queue.offer(new int[]{i,j});
                }else{
                    isWater[i][j] = -1;
                }
            }
        }


        while(!queue.isEmpty()){
            int size = queue.size();

            for(int i=0;i<size;i++){
                int [] top = queue.poll();

                int r = top[0];
                int c = top[1];

                for(int k=0;k<4;k++){
                    int nr = r + dr[k];
                    int nc = c + dc[k];

                    if(nr >=0 && nr <rSize && nc >=0 && nc < cSize && isWater[nr][nc] == -1){
                        isWater[nr][nc] = isWater[r][c] + 1;

                        queue.offer(new int[]{nr,nc});
                    }
                }
            }
        }

        return isWater;
    }
}