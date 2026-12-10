class Solution {
    public int numWaterBottles(int numBottles, int numExchange) {
        int sum = numBottles;
        while(numBottles>=numExchange ){
            sum += 1;
            numBottles -= numExchange;
            numBottles +=1;
        }
        return sum;
    }
}