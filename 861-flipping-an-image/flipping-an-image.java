class Solution {
    public int[][] flipAndInvertImage(int[][] image) {
        int m = image.length;
        int n = image[0].length;
        for(int i =0;i<m;i++){
           int l =0;
           int r = n-1;
            while (l <= r) {
                if (image[i][l] == image[i][r]) {
                    image[i][l] ^= 1;
                    image[i][r] = image[i][l];
                }
                l++;
                r--;
            }
        }
        // for(int i =0;i<m;i++){
        //     for(int j = 0 ; j<n;j++){
        //         if(image[i][j]==0){
        //             image[i][j] = 1;
        //         }else{
        //             image[i][j] = 0;
        //         }
        //     }
        // }
        return image;
    }
}