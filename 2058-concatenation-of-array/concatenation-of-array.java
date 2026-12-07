class Solution {
    public int[] getConcatenation(int[] nums) {
        int n = nums.length;
        int ans[] = new int[2*n];
        int idx =0;
        for(int i =0;i<2*n;i++){
            ans[i]=nums[idx++];
            if(idx==n){
                idx -= n;
            }
        }
        return ans;
    }
}