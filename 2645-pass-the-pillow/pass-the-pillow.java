class Solution {
    public int passThePillow(int n, int time) {
        int sum =0;
        int d =0;
        for(int i =0;i<time;i++){
            if(sum==0){
                d =1;
            }else if(sum==n-1){
                d =-1;
            }
            sum += d;
        }
        return sum+1;
    }
}