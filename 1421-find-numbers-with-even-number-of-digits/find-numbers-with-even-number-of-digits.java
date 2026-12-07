class Solution {
    public int findNumbers(int[] nums) {
        int n = nums.length;
        int c =0 ;
        for(int i =0;i<n;i++){
            if(evenOf(nums[i])){
                c++;
            }
        }
        return c;
    }
    public boolean evenOf(int n){
        int d = 0;
        while(n>0){
             n = n/10;
             d++;
        }
        
        if(d%2==0){
            return true;
        }
        return false;
    }
}