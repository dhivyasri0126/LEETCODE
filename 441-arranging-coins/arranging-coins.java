class Solution {
    public int arrangeCoins(int n) {
        int c =0;
        int i =0;
        while(n>=i+1){
            n -= i+1;
            i++;
            c++;
        }
        return c;
    }
}