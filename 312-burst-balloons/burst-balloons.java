class Solution {
    public int maxCoins(int[] nums) {
        int n = nums.length;
        int[] a = new int[n+2];
        a[0]=a[n+1]=1;
        System.arraycopy(nums,0,a,1,n);
        int[][] dp = new int[n+2][n+2];
        for(int i = n;i>=1;i--){
            for(int j = i;j<=n;j++){
                for(int k = i;k<=j;k++){
                    int coins = dp[i][k-1]+dp[k+1][j]+(a[k]*a[i-1]*a[j+1]);
                    dp[i][j] = Math.max(coins,dp[i][j]);
                }
            }
        }
        return dp[1][n];

    }
}