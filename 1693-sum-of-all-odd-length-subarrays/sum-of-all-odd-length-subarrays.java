class Solution {
    public int sumOddLengthSubarrays(int[] arr) {
        int sum =0;
        int n = arr.length;
        int prefix[] = new int[n];
        prefix[0] = arr[0];
        for(int i =1;i<n;i++){
            prefix[i] = arr[i]+prefix[i-1];
        }
        sum += prefix[n-1];
        int l =0;
        for(int i =0;i<n;i++){
            
            for(int j=i+1;j<n;j++){
                int len = j-i+1;
                if(len%2==0){
                    continue;
                }else{
                    sum += prefix[j];
                    if(i>0){
                        sum -= prefix[i-1];
                        
                    }
                }
            }
        }
        return sum;
    }
}