class Solution {
    public int firstMissingPositive(int[] nums) {
//         Arrays.sort(nums);
//         int n = nums.length;
//         if(n==1){
//             if(nums[0]==0){
//             return nums[0]+1;
//             }else if(nums[0]==1){
//                 return 1else{
//                 return 1;
//             }
//         }
//         int ans =0;
//         for(int i =0;i<n;i++){
//             if(i==0){
//                 continue;
//             }else if(nums[i] != nums[i-1]+1){
//                     ans = nums[i-1]+1;
//                     if(ans>9){
//                         ans =1;
//                         break;
//                     }else  if(ans>0){
//                         break;
//                     }
                    
//             }else{
//                 ans = nums[i]+1;
//             }
//         }
//         return ans;

//     }
// }
Arrays.sort(nums);

        int ans = 1;

        for(int i = 0; i < nums.length; i++) {

            if(nums[i] == ans) {
                ans++;
            }
        }

        return ans;
    }
}