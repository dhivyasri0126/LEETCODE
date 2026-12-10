class Solution {
    public String trafficSignal(int timer) {
        String s = new String();
        if(timer==0){
            s="Green";
        }else if(timer>30 && timer<=90){
            s = "Red";
        }else if(timer==30){
            s = "Orange";
        }else{
            return "Invalid";
        }
        return s;
    }
}