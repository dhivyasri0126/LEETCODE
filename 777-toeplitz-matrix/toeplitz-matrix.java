class Solution {
    public boolean isToeplitzMatrix(int[][] matrix) {
        int m =matrix.length;
        int n = matrix[0].length;
        for(int i =0;i<m;i++){
            for(int j =0;j<n;j++){
                int l =i+1;
                int r = j+1;
                while(l<m && r<n){
                    if(matrix[l][r]!=matrix[i][j]){
                        return false;
                    }
                    l++;
                    r++;
                }

            }
        }
        return true;
    }
}