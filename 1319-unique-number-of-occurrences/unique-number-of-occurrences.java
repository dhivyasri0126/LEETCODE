class Solution {
    public boolean uniqueOccurrences(int[] arr) {
        int n = arr.length;
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i =0;i<n;i++){
            map.put(arr[i],map.getOrDefault(arr[i],0)+1);
        }
        Set<Integer> set = new HashSet<>();
        for(int value:map.values()){
                if(set.contains(value)){
                    return false;
                }
                set.add(value);
        }
        return true;
    }
}