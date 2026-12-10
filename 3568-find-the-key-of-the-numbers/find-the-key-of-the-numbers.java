class Solution {
    public int generateKey(int num1, int num2, int num3) {
        
        int sum =0;
    //     for(int i=0;i<4;i++){
    //     int pow = (int)Math.pow(10,3-i);
    //     int val1 = digit(num1,pow);
    //     int val2 = digit(num2,pow);
    //     int val3 = digit(num3,pow);
    //     min = Math.min(val1,val2,val3);
    //     sum += min*pow;
    //     }
    // }
    // public int digit(int n,int id){
    //     int c= 0;
    //     int temp = n;
    //     int ans =0;
        
        

    //     return c;
    // }
    for(int i=0;i<4;i++){
        int min = Math.min(num1%10,num2%10);
        min = Math.min(num3%10,min);
        int pow = (int) Math.pow(10,i);
        num1 /= 10;
        num2 /= 10;
        num3 /= 10;
        sum += pow*min;
    }
    return sum;
    }
}