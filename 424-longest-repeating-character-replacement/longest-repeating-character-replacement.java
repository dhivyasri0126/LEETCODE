class Solution {
    public int characterReplacement(String s, int k) {
        int n = s.length();
        int freq[] = new int[26];
        int maxfreq = 0;
        int maxLen =0;
        int l =0;
        for(int i =0;i<n;i++){
            int idx =  s.charAt(i)-'A';
            freq[idx]++;
            maxfreq = Math.max(maxfreq,freq[idx]);
            if((i-l+1)-maxfreq>k){
                freq[s.charAt(l)-'A']--;
                l++;
            }
            maxLen = Math.max(maxLen,(i-l+1));
        }
        return maxLen;
    }
}