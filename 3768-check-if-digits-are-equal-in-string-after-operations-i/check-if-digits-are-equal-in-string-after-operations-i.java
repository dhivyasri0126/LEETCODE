class Solution {
    public boolean hasSameDigits(String s) {
        int n = s.length();
       if(n < 2){
            return false;
        }

        while(s.length() > 2){
            s = modulo(s);
        }

        return s.charAt(0) == s.charAt(1);
        
    }
    public String modulo(String s){
        int n = s.length();
        StringBuilder sb = new StringBuilder();
        for(int i =0;i<n-1;i++){
            int v1=s.charAt(i)- '0';
            int v2 = s.charAt(i+1)- '0';
            int mod = (v1+v2)%10;
            sb.append(String.valueOf(mod));
        }
        return sb.toString();
    }
}