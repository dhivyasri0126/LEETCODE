class Solution {
    public boolean isAnagram(String s, String t) {
       int freq[] = new int[26];
       if (s.length() != t.length()) {
            return false;
        }
       for(char c:s.toCharArray()){
        int v = (int) c -'a';
        freq[v]++;
       }
        for(char c:t.toCharArray()){
        int v = (int) c -'a';
              freq[v]--;
       }
       for(int i =0;i<26;i++){
        if(freq[i]>=1){
            return false;
        }
       }
       return true;

    }
}