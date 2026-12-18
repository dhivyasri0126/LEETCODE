class Solution {
    public int repeatedStringMatch(String a, String b) {
        StringBuilder sb = new StringBuilder();
        int c =0;
        
        while(!(sb.toString().contains(b))){
            sb.append(a);
            c++;
            if(sb.toString().contains(b)){
                return c;
            }
            if(sb.toString().length()>b.length()+ a.length()){
                return -1;
            }
        }
        return c;
    }
}