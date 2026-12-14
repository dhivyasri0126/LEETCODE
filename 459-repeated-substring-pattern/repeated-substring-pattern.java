class Solution {
    public boolean repeatedSubstringPattern(String s) {
        StringBuilder sb = new StringBuilder();
        sb.append(s);
        sb.append(s);
        int n = sb.length();
        sb.deleteCharAt(0);
        sb.deleteCharAt(n-2);
        return sb.toString().contains(s);
    }
}