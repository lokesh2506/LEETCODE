class Solution {

    public int[][] updateMatrix(int[][] mat) {
        int rowSize = mat.length;
        int colSize = mat[0].length;

        int [][] ans = new int[rowSize][colSize];

        Queue<int[]> queue = new LinkedList<>();

        for(int i=0;i<rowSize;i++){
            for(int j =0;j<colSize;j++){
                if (mat[i][j] == 0) {
                    queue.offer(new int[]{i, j});
                    ans[i][j] = 0;
                } else {
                    ans[i][j] = -1;
                }
            }
        }

        int [] dr = {-1,1,0,0};
        int [] dc = {0,0,-1,1};


        while(!queue.isEmpty()){
            int size = queue.size();

            for(int i=0;i<size;i++){
                int [] top = queue.poll();

                int r = top[0];
                int c = top[1];

                for(int k=0;k<4;k++){
                    int nr = r + dr[k];
                    int nc = c + dc[k];

                    if(nr >=0 && nc >=0 && nr <rowSize && nc < colSize &&
                    ans[nr][nc] == -1){

                        ans[nr][nc] = ans[r][c] + 1;

                        queue.offer(new int[]{nr,nc});
                    }
                }
            }
        }

        return ans;

    }
}