class Solution {
    public int[] answerQueries(int[] nums, int[] queries) {
        int[] ans = new int[queries.length];
        Arrays.sort(nums);
        for(int i =0;i<queries.length;i++){
            int val = queries[i];
            int res = valueOf(val,nums);
            ans[i] = res;
        }
        return ans;
    }
    public int valueOf(int val,int[] nums){
        int sum = 0;
        List<Integer> list = new ArrayList<>();
        for(int i =0;i<nums.length;i++){
            if(nums[i]<=val){
                sum += nums[i];
                if(sum <= val){
                    list.add(nums[i]);
                }else{
                    sum -= nums[i];
                }
            }
        }
        return list.size();
    }
}