class Solution {
    public char findTheDifference(String s, String t) {
        StringBuilder str = new StringBuilder();
        HashMap<Character,Integer> map = new HashMap<>();
        for(char c :t.toCharArray()){
            map.put(c,map.getOrDefault(c,0)+1);
        }
        for(char ch :s.toCharArray()){
            if(map.containsKey(ch)){
                map.put(ch,map.getOrDefault(ch,0)-1);
                if(map.get(ch)==0){
                    map.remove(ch);
                }
            }
        }
           return map.keySet().iterator().next();

    }
}