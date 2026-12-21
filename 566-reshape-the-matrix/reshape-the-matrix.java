class Solution {
    public int[][] matrixReshape(int[][] mat, int r, int c) {
        int m = mat.length;
        int n = mat[0].length;
        int res[][] = new int[r][c];
        int l =0;
        int r1 = 0;
        if(m*n<r*c || m*n>r*c){
            return mat;
        }

        for(int i =0;i<m;i++){
            for(int j =0;j<n;j++){
                 if(l<r && r1==c){
                    l++;
                    r1 = 0;
                }
                res[l][r1] = mat[i][j];
                r1++;
            }
        }
        return res;
    }
}