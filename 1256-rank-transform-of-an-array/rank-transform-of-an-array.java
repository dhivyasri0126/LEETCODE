class Solution {
    public int[] arrayRankTransform(int[] arr) {
        int n = arr.length;
        int[] rank = arr.clone();
        int cr=1;
        Arrays.sort(rank);
        Map<Integer,Integer> map = new HashMap<>();
        for(int num :rank){
            if(!map.containsKey(num)){
                map.put(num,cr++);
            }
        }
        for(int i =0;i<n;i++){
            arr[i] = map.get(arr[i]);
        }
        return arr;
    }
}