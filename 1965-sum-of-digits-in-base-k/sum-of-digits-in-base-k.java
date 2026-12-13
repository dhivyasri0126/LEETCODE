class Solution {
    public int sumBase(int n, int k) {
        String s =  Integer.toString(n,k);
        int num = Integer.parseInt(s);
        int sum =0;
        while(num>0){
            int r = num%10;
            sum += r;
            num /=10;
        }
        return sum;
    }
}