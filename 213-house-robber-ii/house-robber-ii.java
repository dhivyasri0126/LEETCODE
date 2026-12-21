class Solution {

    public int rob(int[] nums) {

        int n = nums.length;

        if(n == 1) return nums[0];

        int case1 = robLinear(nums, 0, n-2);

        int case2 = robLinear(nums, 1, n-1);

        return Math.max(case1, case2);
    }

    public int robLinear(int[] nums, int start, int end) {

        // Implement your DP logic here
        int n = nums.length;
        int len = end - start + 1;
        int dp[] = new int[len];
        if(start == end){
            return nums[start];
        }
        dp[0] = nums[start];
       dp[1] = Math.max(nums[start], nums[start + 1]);
        for(int i =2;i<len;i++){
            int t = nums[start+i] +dp[i-2];
            int nt = dp[i-1];
            dp[i]= Math.max(t,nt);
        }
        return dp[len-1];
    }
}