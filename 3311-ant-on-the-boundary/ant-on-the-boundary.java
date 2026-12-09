class Solution {
    public int returnToBoundaryCount(int[] nums) {
        int n = nums.length;
        int[] prefix = new int[n];
        int c =0;
        prefix[0] = nums[0];
        for(int i =1;i<n;i++){
            prefix[i] = prefix[i-1]+nums[i];
            if(prefix[i]==0){
                c++;
            }
        }
       
        return c;
    }
}