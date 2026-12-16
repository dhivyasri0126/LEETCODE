class Solution {
    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals,(a,b)->Integer.compare(a[0],b[0]));
        List<int[]> list = new ArrayList<>();
        for(int i =0;i<intervals.length;i++){
           if (list.isEmpty()) {
                list.add(intervals[i]);
                continue;
            }

            int[] last = list.get(list.size() - 1);

            if (last[1] >= intervals[i][0]) {
                last[1] = Math.max(last[1], intervals[i][1]);
            } else {
                list.add(intervals[i]);
            }
        }

        return list.toArray(new int[0][]);
    }
}