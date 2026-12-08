class Solution {
    int rSize;
    int cSize;

    int [] dr = {-1,1,0,0};
    int [] dc = {0,0,-1,1};

    public void solve(char[][] board) {
        rSize = board.length;
        cSize = board[0].length;

        // check  from all the edjes

        // check for top and bottom
        for(int i=0;i<cSize;i++){
           if(board[0][i] == 'O'){
                dfs(0,i,board);
           }

           if(board[rSize - 1][i] == 'O'){
                dfs(rSize-1,i,board);
           }
        }

        // check for left and right

        for(int j =0;j<rSize;j++){
            if(board[j][0] == 'O'){
                dfs(j,0,board);
            }

            if(board[j][cSize -1] == 'O'){
                dfs(j,cSize-1,board);
            }
        }


        for(int i=0;i<rSize;i++){
            for(int j =0;j<cSize;j++){
                if(board[i][j] == 'O'){
                    board[i][j] = 'X';
                }else if(board[i][j] == '#'){
                    board[i][j] = 'O';
                }
            }
        }
    }

    public void dfs(int i,int j,char[][] board){
        if(i<0 || i>=rSize || j < 0 ||j >= cSize || board[i][j] != 'O'){
            return;
        }

        board[i][j] = '#';

        for(int k=0;k<4;k++){
            int nr = i + dr[k];
            int nc = j + dc[k];

            dfs(nr,nc,board);
        }
    }
}