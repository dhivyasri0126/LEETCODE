class Solution {
    public int[] sortEvenOdd(int[] nums) {
        int n = nums.length;
        List<Integer> odd = new ArrayList<>();
        List<Integer> even = new ArrayList<>();  
        for(int i =0;i<n;i++){
            if(i%2==0){
                even.add(nums[i]);
            }else{
                odd.add(nums[i]);
            }
        }  
        int[] ans= new int[n];
        Collections.sort(odd);
        Collections.sort(even);
        Collections.reverse(odd);
        int j =0;
        int k =0;
        for(int i =0;i<n;i++){
            if(i%2==0){
                ans[i] = even.get(j++);
            }else{
                ans[i] = odd.get(k++);
            }
        }
        return ans;
    }
}