class Solution {
    public int maximum69Number (int num) {
        char[] s = String.valueOf(num).toCharArray();
        for(int i =0;i<s.length;i++){
            if(s[i]=='6'){
                s[i] = '9';
                break;
            }
        }
        return Integer.parseInt(new String(s));
    }
}
        // int temp = num;
        // int max = 0;
        // int arr[] = new int[4];
        // for(int i =4-1;i>=0;i--){
        //     int r = temp%10;
        //     arr[i] = r;
        //     temp /=10;
        // }
        // for(int i =0;i<4;i++){
        //     int val = arr[i];
        //     if(val==9){
        //         arr[i] = 6;
        //     }else if(val==6){
        //         arr[i]=9;
        //     }
        //     int ans = MaximumOf(arr);
        //     max = Math.max(max,ans);
        // }
        // return max;
        // }
        // public int MaximumOf(int[] arr){
        //     int sum =0;
        //     for(int i =0;i<4;i++){
        //         if(i==0){
        //             sum += 1000*arr[i];
        //         }else if(i==1){
        //             sum += 100*arr[i];
        //         }else if(i==2){
        //             sum += 10*arr[i];
        //         }else{
        //             sum += arr[i];
        //         }
        //     }
    //         return sum;
    //     }
    // }

