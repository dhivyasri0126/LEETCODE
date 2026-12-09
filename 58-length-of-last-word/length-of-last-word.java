class Solution {
    public int lengthOfLastWord(String s) {
        String st = s.trim();
        int len = st.length();
        int l =0;
        String str = new String();
        for(int i =0;i<st.length();i++){
            char c =st.charAt(i);
            if(c!=' '){
                str = s.substring(l,i+1);
            }else if(c==' '){
                l = i+1;
            }
        }
        return str.length();
    }
}