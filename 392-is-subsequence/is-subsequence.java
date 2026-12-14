class Solution {
    public boolean isSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();
        int l =0;
        int r =0;
        if(m<n)return false;
        while(l<n && r<m){
                if(s.charAt(l)==t.charAt(r)){
                    l++;
                    r++;
                }else if(s.charAt(l)!=t.charAt(r) && r<m-1){
                    r++;
                }else{
                    return false;
                }
            }
        return l==n;
    }
}