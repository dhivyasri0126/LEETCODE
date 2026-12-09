class Solution {
    public String convert(String s, int numRows) {
        int idx =0;
        int d = 1;
        if (numRows == 1 || numRows >= s.length()) {
    return s;
}
        List<List<Character>> list = new ArrayList<>();
        for(int i =0;i<numRows;i++){
            list.add(new ArrayList<>());
        }
        for(char c:s.toCharArray()){
            list.get(idx).add(c);
            if(idx==0){
                d=1;
            }else if(idx == numRows - 1) {
                d=-1;
            }
            idx+=d;
        }
        StringBuilder str =new StringBuilder();
        for (List<Character> row : list) {
            for (char c : row) {
                str.append(c);
            }
        }

    return str.toString();
    }
}