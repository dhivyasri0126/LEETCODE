class NumArray {
    private int[] prefixes;
    public NumArray(int[] nums) {
        int prefix[] = new int[nums.length];
        prefix[0] = nums[0];
        for(int i =1;i<nums.length;i++){
            prefix[i]=prefix[i-1]+nums[i];
        }
        prefixes = prefix;

    }
    
    public int sumRange(int left, int right) {
            if(left==0){
                return prefixes[right];
            }
            return prefixes[right]-prefixes[left-1];
    }
}

/**
 * Your NumArray object will be instantiated and called as such:
 * NumArray obj = new NumArray(nums);
 * int param_1 = obj.sumRange(left,right);
 */