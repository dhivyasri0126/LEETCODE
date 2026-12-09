class Solution {
    public int minimumSumSubarray(List<Integer> nums, int l, int r) {
        int n = nums.size();
        int min=Integer.MAX_VALUE;
        for(int i =0;i<n;i++){
            for(int j =l;j<=r;j++){
                 if (i + j <= n) {
                List<Integer> sub = new ArrayList<>(nums.subList(i,i+j));
                int sum = minimum(sub);
                if(sum>0){
                min = Math.min(sum,min);
                }
                }
               }
        }
        
            return min==Integer.MAX_VALUE?-1:min;
        }
    
    public int minimum(List<Integer> nums){
        int n =nums.size();
        int sum =0;
        for(int i =0;i<n;i++){
            sum += nums.get(i);
        }
        return sum;
    }
}