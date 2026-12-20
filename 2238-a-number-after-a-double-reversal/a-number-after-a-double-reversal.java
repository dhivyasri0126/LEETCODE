class Solution {
    public boolean isSameAfterReversals(int num) {
        int temp = reverse(num);
        int rev = reverse(temp);
        if(rev==num){
            return true;
        }
        return false;
    }
    public int reverse(int num){
        int n = num;
        int temp=0;
        while(n>0){
            int r = n%10;
            temp = temp*10 + r;
            n /= 10;
        }
        return temp;
    }
}