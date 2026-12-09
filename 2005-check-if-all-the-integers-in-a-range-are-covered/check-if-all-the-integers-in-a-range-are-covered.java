class Solution {
    public boolean isCovered(int[][] ranges, int left, int right) {

        int[] freq = new int[52];

        for(int[] range : ranges) {
            int start = range[0];
            int end = range[1];

            for(int i = start; i <= end; i++) {
                freq[i]++;
            }
        }

        for(int i = left; i <= right; i++) {
            if(freq[i] == 0) {
                return false;
            }
        }

        return true;
    }
}