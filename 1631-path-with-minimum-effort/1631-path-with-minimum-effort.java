class Solution {
    int dir[][] = {{-1,0},{1,0},{0,-1},{0,1}};

    public int minimumEffortPath(int[][] heights) {
        int rSize = heights.length;
        int cSize = heights[0].length;

        int [][] dist = new int[rSize][cSize];
        for (int r = 0; r < rSize; r++) {
            Arrays.fill(dist[r], Integer.MAX_VALUE);
        }

        // {row, col, effort}
        PriorityQueue<int[]> pq = new PriorityQueue<>((a,b)-> Integer.compare(a[2],b[2]));


        pq.offer(new int[]{0,0,0});
        dist[0][0] = 0;

        while(!pq.isEmpty()){
            int curr[] = pq.poll();

            int r = curr[0];
            int c = curr[1];

            int effort = curr[2];


            if(r == rSize-1 && c == cSize-1){
                return effort;
            }

            for(int d[] : dir){
                int nr = r + d[0];
                int nc = c + d[1];

                if(nr >=0 && nc >= 0 && nr < rSize && nc < cSize){
                    int diff = Math.abs(heights[nr][nc] - heights[r][c]);

                    int newEffort = Math.max(effort, diff);

                    if(newEffort < dist[nr][nc]){
                        dist[nr][nc] = newEffort;

                        pq.offer(new int[]{nr,nc,newEffort});
                    }
                }
            }
        }

        return 0;

    }
    // int dir[][] = {{-1,0},{1,0},{0,-1},{0,1}};

    // public int minimumEffortPath(int[][] heights) {
    //     int rSize = heights.length;
    //     int cSize = heights[0].length;

    //     int low = 0;
    //     int high = 0;

    //     int min = Integer.MAX_VALUE;
    //     int max = Integer.MIN_VALUE;

    //     for(int i=0;i<rSize;i++){
    //         for(int j=0;j<cSize;j++){
    //             min = Math.min(min,heights[i][j]);
    //             max = Math.max(max,heights[i][j]);
    //         }
    //     }

    //     high = max - min;

    //     while(low < high){
    //         int mid = low + (high - low) / 2;

    //         if(bfs(heights,mid)){
    //             high = mid;
    //         }else{
    //             low = mid + 1;
    //         }
    //     }

    //     return low;

    // }

    // public boolean bfs(int [][] heights,int effort){
    //     int rSize = heights.length;
    //     int cSize = heights[0].length;

    //     boolean[][] visited = new boolean[rSize][cSize];

    //     Queue<int[]> queue = new LinkedList<>();

    //     visited[0][0] = true;

    //     queue.offer(new int[]{0,0});

    //     while(!queue.isEmpty()){
    //         int curr[] = queue.poll();

    //         int r = curr[0];
    //         int c = curr[1];

    //         if(r == rSize-1 && c == cSize - 1){
    //             return true;
    //         }

    //         for(int d[] : dir){
    //             int nr = r + d[0];
    //             int nc = c + d[1];

    //             if(nr >=0 && nr < rSize && nc >=0 && nc < cSize && !visited[nr][nc]){

    //                 int diff = Math.abs(heights[nr][nc] - heights[r][c]);

    //                 if(diff <= effort){
    //                     visited[nr][nc] = true;

    //                     queue.offer(new int[]{nr,nc});
    //                 }
    //             }

    //         }
    //     }

    //     return false;
 
    // }
}