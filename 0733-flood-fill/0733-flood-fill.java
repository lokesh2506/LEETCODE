class Solution {
    int rSize;
    int cSize;

    int [] dr = {-1,1,0,0};
    int [] dc = {0,0,-1,1};

    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        rSize = image.length;
        cSize = image[0].length;

        // we need to conert ogColor cell to new color

        int ogColor = image[sr][sc];

        if(ogColor == color){
            return image;
        }

        dfs(sr,sc,image,ogColor,color);

        return image;
    }

    public void dfs(int i, int j, int[][] image, int ogColor,int newColor){
        if(i < 0 || i >= rSize || j < 0 || j >= cSize || image[i][j] != ogColor){
            return;
        }

        image[i][j] = newColor;

        for(int k = 0; k < 4;k++){
            int nr = i + dr[k];
            int nc = j + dc[k];

            dfs(nr,nc,image,ogColor,newColor);
        }
    }
}