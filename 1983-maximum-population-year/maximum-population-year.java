class Solution {
    public int maximumPopulation(int[][] logs) {
        int m = logs.length;
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i =0;i<m;i++){
            for(int j =0;j<2;j++){
                for(int k =logs[i][0];k<logs[i][1];k++){
                    map.put(k,map.getOrDefault(k,0)+1);
                }
            }
        }
        int maxV = Collections.max(map.values());
        Map<Integer,Integer> tmap = new TreeMap<>(map);
            
            for(Map.Entry<Integer,Integer> entry : tmap.entrySet()){
                if(entry.getValue()==maxV){
                    return entry.getKey();
                }
            }
        
        return logs[0][0];
    }
}

