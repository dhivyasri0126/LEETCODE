class Solution {
    public List<List<String>> solveNQueens(int n) {
        List<List<String>> res = new ArrayList<>();
        char board[][] = new char[n][n];
        for(int i =0;i<n;i++){
            Arrays.fill(board[i],'.');
        }
        solve(0,board,res,n);
        return res;
    }
    public void solve(int row,char[][] board,List<List<String>> res,int n){
        if(row==n){
            List<String> temp = new ArrayList<>();
            for(int i =0;i<row;i++){
                temp.add(new String(board[i]));
            }
            res.add(temp);
            return;
            
        }

        for(int col =0;col<n;col++){
            if(isSafe(row,col,board,n)){
                board[row][col] ='Q';
                solve(row+1,board,res,n);
                board[row][col] = '.';
            }
        }
    }
    public boolean isSafe(int row,int col,char[][] board,int n){
        for(int i =0;i<n;i++){
            if(board[i][col]=='Q'){
                return false;
            }
        }
        int i = row-1;
        int j = col-1;
        while(i>=0 && j>=0){
            if(board[i][j]=='Q'){
                return false;
            }
            i--;
            j--;
        }
        int l = row-1;
        int r = col+1;
        while(l>=0&& r<n){
            if(board[l][r]=='Q'){
                return false;
            }
            l--;
            r++;
        }
        return true;
    }
}